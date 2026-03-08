package lab.io.rush.service.impl;

import java.sql.Timestamp;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import lab.io.rush.dao.LectureForumDao;
import lab.io.rush.dao.LectureWatchRecordDao;
import lab.io.rush.dao.ReflectionDao;
import lab.io.rush.dto.ActionStatusDto;
import lab.io.rush.dto.ActionStatusEnum;
import lab.io.rush.dto.CreditsDto;
import lab.io.rush.dto.LectureWatchRecordListDto;
import lab.io.rush.dto.PendingReflectionListDto;
import lab.io.rush.dto.ReflectionDetailDto;
import lab.io.rush.dto.ReflectionListDto;
import lab.io.rush.model.LectureForum;
import lab.io.rush.model.LectureWatchRecord;
import lab.io.rush.model.Reflection;
import lab.io.rush.service.LectureService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

/**
 * 讲坛活动服务实现
 * @author cqy
 */
@Transactional
public class LectureServiceImpl implements LectureService {

	@Autowired
	private LectureForumDao lectureForumDao;
	@Autowired
	private LectureWatchRecordDao lectureWatchRecordDao;
	@Autowired
	private ReflectionDao reflectionDao;

	@Override
	public ActionStatusDto checkIn(String studentId, String fid, double studentLat, double studentLng) {
		LectureForum forum = lectureForumDao.selectById(fid);
		if (forum == null)
			return new ActionStatusDto(ActionStatusEnum.FAIL);

		boolean exists = lectureWatchRecordDao.existsByUidAndFid(studentId, fid);
		if (exists)
			return new ActionStatusDto(ActionStatusEnum.SUCCESS);

		// 1. 时间校验：当前时间必须在 [讲坛开始时间, 讲坛开始时间 + durationMinutes] 内
		Timestamp now = new Timestamp(new Date().getTime());
		Timestamp start = forum.getTime();
		if (start == null || now.before(start))
			return new ActionStatusDto(ActionStatusEnum.OUT_OF_TIME);
		long endMs = start.getTime() + forum.getDurationMinutes() * 60 * 1000L;
		if (now.getTime() > endMs)
			return new ActionStatusDto(ActionStatusEnum.OUT_OF_TIME);

		// 已去掉地点定位限制，任意地点均可打卡成功

		LectureWatchRecord r = new LectureWatchRecord();
		r.setUid(studentId);
		r.setFid(fid);
		r.setWatchTime(now);
		return lectureWatchRecordDao.insert(r) ? new ActionStatusDto(ActionStatusEnum.SUCCESS) : new ActionStatusDto(ActionStatusEnum.FAIL);
	}

	@Override
	public ActionStatusDto watch(String studentId, String fid) {
		LectureForum forum = lectureForumDao.selectById(fid);
		if (forum == null)
			return new ActionStatusDto(ActionStatusEnum.FAIL);

		boolean exists = lectureWatchRecordDao.existsByUidAndFid(studentId, fid);
		if (exists)
			return new ActionStatusDto(ActionStatusEnum.SUCCESS);

		LectureWatchRecord r = new LectureWatchRecord();
		r.setUid(studentId);
		r.setFid(fid);
		r.setWatchTime(new Timestamp(new Date().getTime()));
		return lectureWatchRecordDao.insert(r) ? new ActionStatusDto(ActionStatusEnum.SUCCESS) : new ActionStatusDto(ActionStatusEnum.FAIL);
	}

	@Override
	public LectureWatchRecordListDto listWatchRecords(String studentId) {
		return new LectureWatchRecordListDto(lectureWatchRecordDao.listByUid(studentId));
	}

	@Override
	public ActionStatusDto submitReflection(String studentId, String fid, String content) {
		if (!lectureWatchRecordDao.existsByUidAndFid(studentId, fid))
			return new ActionStatusDto(ActionStatusEnum.NOT_WATCHED);

		Reflection exist = reflectionDao.selectByUidAndFid(studentId, fid);
		if (exist != null)
			return new ActionStatusDto(ActionStatusEnum.ALREADY_SUBMITTED);

		Reflection r = new Reflection();
		r.setUid(studentId);
		r.setFid(fid);
		r.setContent(content);
		r.setSubmitTime(new Timestamp(new Date().getTime()));
		r.setScore(-1);
		return reflectionDao.insert(r) ? new ActionStatusDto(ActionStatusEnum.SUCCESS) : new ActionStatusDto(ActionStatusEnum.FAIL);
	}

	@Override
	public ReflectionListDto listMyReflections(String studentId) {
		return new ReflectionListDto(reflectionDao.listByUid(studentId));
	}

	@Override
	public CreditsDto getCredits(String studentId) {
		List<Reflection> list = reflectionDao.listByUid(studentId);
		int credits = 0;
		if (list != null) {
			for (Reflection r : list) {
				if (r.getScore() >= 60)
					credits += 1;
			}
		}
		return new CreditsDto(credits);
	}

	@Override
	public PendingReflectionListDto listPendingReflections() {
		List<Reflection> list = reflectionDao.listPending();
		Map<String, String> forumNames = new HashMap<String, String>();
		if (list != null) {
			for (Reflection r : list) {
				if (r != null && r.getFid() != null && !forumNames.containsKey(r.getFid())) {
					LectureForum f = lectureForumDao.selectById(r.getFid());
					forumNames.put(r.getFid(), f != null && f.getName() != null ? f.getName() : r.getFid());
				}
			}
		}
		return new PendingReflectionListDto(list, forumNames);
	}

	@Override
	public ReflectionDetailDto getReflectionDetail(String reflectionId) {
		Reflection r = reflectionDao.selectById(reflectionId);
		if (r == null) return new ReflectionDetailDto(null, "");
		String forumName = "";
		if (r.getFid() != null) {
			LectureForum f = lectureForumDao.selectById(r.getFid());
			forumName = (f != null && f.getName() != null) ? f.getName() : r.getFid();
		}
		return new ReflectionDetailDto(r, forumName);
	}

	@Override
	public ActionStatusDto scoreReflection(String counselorCid, String reflectionId, int score) {
		if (score < 0 || score > 100)
			return new ActionStatusDto(ActionStatusEnum.INVALID_SCORE);
		Reflection r = reflectionDao.selectById(reflectionId);
		if (r == null)
			return new ActionStatusDto(ActionStatusEnum.FAIL);
		r.setScore(score);
		r.setReviewerCid(counselorCid);
		r.setReviewTime(new Timestamp(new Date().getTime()));
		reflectionDao.update(r);
		return new ActionStatusDto(ActionStatusEnum.SCORE_SUCCESS);
	}
}


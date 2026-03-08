package lab.io.rush.service.impl;

import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import lab.io.rush.dao.LectureForumDao;
import lab.io.rush.dao.PurchaseRecordDao;
import lab.io.rush.service.TicketRedisService;
import lab.io.rush.dto.PurchaseStatusDto;
import lab.io.rush.dto.PurchaseStatusEnum;
import lab.io.rush.dto.UserType;
import lab.io.rush.model.LectureForum;
import lab.io.rush.model.PurchaseRecord;
import lab.io.rush.service.TicketService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

/**
 * 讲坛票务服务实现
 * @author cqy
 */
@Transactional
public class TicketServiceImpl implements TicketService {

	@Autowired
	private LectureForumDao lectureForumDao;
	@Autowired
	private PurchaseRecordDao purchaseRecordDao;
	@Autowired
	private TicketRedisService ticketRedisService;

	@Override
	public int getTicketNum(String fid) {
		if (ticketRedisService.isLoadedInRedis(fid)) {
			int r = ticketRedisService.getRedisRemaining(fid);
			return r >= 0 ? r : lectureForumDao.getTicketNum(fid);
		}
		return lectureForumDao.getTicketNum(fid);
	}

	@Override
	public LectureForum getForumById(String fid) {
		return lectureForumDao.selectById(fid);
	}

	@Override
	public java.util.List<LectureForum> listForums() {
		List<LectureForum> all = lectureForumDao.selectAll();
		if (all == null) return new ArrayList<>();
		Map<String, LectureForum> byFid = new LinkedHashMap<>();
		for (LectureForum f : all) {
			if (f != null && f.getFid() != null && !byFid.containsKey(f.getFid()))
				byFid.put(f.getFid(), f);
		}
		return new ArrayList<>(byFid.values());
	}

	@Override
	public PurchaseStatusDto createForum(String adminCid, String name, java.sql.Timestamp time,
			String location, int totalNum, String intro, String imageUrl,
			java.sql.Timestamp ticketGrabbingStartTime, int durationMinutes,
			Double latitude, Double longitude, int checkInRadiusMeters) {
		LectureForum forum = new LectureForum();
		forum.setName(name);
		forum.setTime(time);
		forum.setTicketGrabbingStartTime(ticketGrabbingStartTime);
		forum.setLocation(location);
		forum.setTotalNum(totalNum);
		forum.setNum(totalNum);
		forum.setIntro(intro);
		forum.setImageUrl(imageUrl);
		forum.setAdminCid(adminCid);
		forum.setDurationMinutes(durationMinutes > 0 ? durationMinutes : 120);
		forum.setLatitude(latitude);
		forum.setLongitude(longitude);
		forum.setCheckInRadiusMeters(checkInRadiusMeters > 0 ? checkInRadiusMeters : 100);
		return lectureForumDao.insert(forum)
				? new PurchaseStatusDto(PurchaseStatusEnum.CREATE_FORUM_SUCCESS)
				: new PurchaseStatusDto(PurchaseStatusEnum.CREATE_FORUM_FAIL);
	}

	@Override
	public PurchaseStatusDto updateForum(String counselorCid, String fid, String name, java.sql.Timestamp time,
			String location, int totalNum, String intro, String imageUrl,
			java.sql.Timestamp ticketGrabbingStartTime, int durationMinutes,
			Double latitude, Double longitude, int checkInRadiusMeters) {
		LectureForum forum = lectureForumDao.selectById(fid);
		if (forum == null)
			return new PurchaseStatusDto(PurchaseStatusEnum.CREATE_FORUM_FAIL);
		// 仅讲坛管理员可编辑
		if (forum.getAdminCid() == null || !forum.getAdminCid().equals(counselorCid))
			return new PurchaseStatusDto(PurchaseStatusEnum.PURCHASE_ERROR);

		int sold = forum.getTotalNum() - forum.getNum();
		if (totalNum < sold)
			totalNum = sold;

		forum.setName(name);
		forum.setTime(time);
		forum.setLocation(location);
		forum.setTotalNum(totalNum);
		forum.setNum(Math.max(0, totalNum - sold));
		forum.setIntro(intro);
		forum.setImageUrl(imageUrl);
		forum.setTicketGrabbingStartTime(ticketGrabbingStartTime);
		forum.setDurationMinutes(durationMinutes > 0 ? durationMinutes : 120);
		forum.setLatitude(latitude);
		forum.setLongitude(longitude);
		forum.setCheckInRadiusMeters(checkInRadiusMeters > 0 ? checkInRadiusMeters : 100);

		lectureForumDao.update(forum);
		return new PurchaseStatusDto(PurchaseStatusEnum.CREATE_FORUM_SUCCESS);
	}

	@Override
	public PurchaseStatusDto snapForumTicket(UserType userType, String uid, String fid, int num) {
		LectureForum forum = lectureForumDao.selectById(fid);
		if (forum == null)
			return new PurchaseStatusDto(PurchaseStatusEnum.PURCHASE_ERROR);

		Timestamp now = new Timestamp(new Date().getTime());
		Timestamp grabStart = forum.getTicketGrabbingStartTime();
		Timestamp forumTime = forum.getTime();

		// 抢票时间校验：未到开始时间或已过讲坛开始则拒绝
		if (grabStart != null) {
			if (now.before(grabStart))
				return new PurchaseStatusDto(PurchaseStatusEnum.GRAB_NOT_STARTED);
			if (forumTime != null && !now.before(forumTime))
				return new PurchaseStatusDto(PurchaseStatusEnum.GRAB_ENDED);
		}

		// 抢票窗口内使用 Redis
		boolean inGrabWindow = grabStart != null && !now.before(grabStart)
				&& (forumTime == null || now.before(forumTime));

		if (inGrabWindow && ticketRedisService.isLoadedInRedis(fid)) {
			// 同一学生同一讲坛只能抢一张票
			int p_num = purchaseRecordDao.getTicketNumPurchasedByUidAndFid(uid, fid);
			if (p_num >= 1)
				return new PurchaseStatusDto(PurchaseStatusEnum.ALREADY_PURCHASED);
			// Redis 原子抢票
			if (!ticketRedisService.tryGrab(uid, fid, num)) {
				int redisRem = ticketRedisService.getRedisRemaining(fid);
				if (redisRem >= 0 && redisRem < num)
					return new PurchaseStatusDto(PurchaseStatusEnum.NOT_ENOUGH);
				return new PurchaseStatusDto(PurchaseStatusEnum.MORE_THAN_NUM);
			}
			// 成功则落库
			PurchaseRecord purchaseRecord = new PurchaseRecord();
			purchaseRecord.setUid(uid);
			purchaseRecord.setFid(fid);
			purchaseRecord.setNum(num);
			purchaseRecord.setPurchaseTime(now);
			purchaseRecordDao.insert(purchaseRecord);
			return new PurchaseStatusDto(PurchaseStatusEnum.SUCCESS);
		}

		// 非 Redis 时段或未加载，走 DB
		int t_num = forum.getNum();
		int p_num = purchaseRecordDao.getTicketNumPurchasedByUidAndFid(uid, fid);
		if (p_num >= 1)
			return new PurchaseStatusDto(PurchaseStatusEnum.ALREADY_PURCHASED);
		if (p_num + num > 1)
			return new PurchaseStatusDto(PurchaseStatusEnum.MORE_THAN_NUM);
		if (t_num < num)
			return new PurchaseStatusDto(PurchaseStatusEnum.NOT_ENOUGH);

		PurchaseRecord purchaseRecord = new PurchaseRecord();
		purchaseRecord.setUid(uid);
		purchaseRecord.setFid(fid);
		purchaseRecord.setNum(num);
		purchaseRecord.setPurchaseTime(now);
		purchaseRecordDao.insert(purchaseRecord);

		lectureForumDao.decrementNum(fid, num);
		return new PurchaseStatusDto(PurchaseStatusEnum.SUCCESS);
	}

	@Override
	public PurchaseStatusDto deleteForum(String counselorCid, String fid) {
		LectureForum forum = lectureForumDao.selectById(fid);
		if (forum == null)
			return new PurchaseStatusDto(PurchaseStatusEnum.DELETE_FORUM_FAIL);
		if (forum.getAdminCid() == null || !forum.getAdminCid().equals(counselorCid))
			return new PurchaseStatusDto(PurchaseStatusEnum.PURCHASE_ERROR);
		if (ticketRedisService.isLoadedInRedis(fid))
			ticketRedisService.removeFromRedis(fid);
		return lectureForumDao.delete(fid)
				? new PurchaseStatusDto(PurchaseStatusEnum.DELETE_FORUM_SUCCESS)
				: new PurchaseStatusDto(PurchaseStatusEnum.DELETE_FORUM_FAIL);
	}

	@Override
	public java.util.List<String> listPurchasedFidsByUid(String uid) {
		return purchaseRecordDao.listPurchasedFidsByUid(uid);
	}
}

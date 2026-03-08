package lab.io.rush.service;

import lab.io.rush.dto.ActionStatusDto;
import lab.io.rush.dto.CreditsDto;
import lab.io.rush.dto.LectureWatchRecordListDto;
import lab.io.rush.dto.PendingReflectionListDto;
import lab.io.rush.dto.ReflectionListDto;

/**
 * 讲坛活动服务：观看记录、读后感、学分
 * @author cqy
 */
public interface LectureService {

	ActionStatusDto watch(String studentId, String fid);

	/**
	 * 打卡：校验时间（讲坛时间段内）和地点（指定坐标附近），通过则标记已观看
	 */
	ActionStatusDto checkIn(String studentId, String fid, double studentLat, double studentLng);

	LectureWatchRecordListDto listWatchRecords(String studentId);

	ActionStatusDto submitReflection(String studentId, String fid, String content);

	ReflectionListDto listMyReflections(String studentId);

	CreditsDto getCredits(String studentId);

	PendingReflectionListDto listPendingReflections();

	lab.io.rush.dto.ReflectionDetailDto getReflectionDetail(String reflectionId);

	ActionStatusDto scoreReflection(String counselorCid, String reflectionId, int score);
}


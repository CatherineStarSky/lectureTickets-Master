package lab.io.rush.service;

import lab.io.rush.dto.PurchaseStatusDto;
import lab.io.rush.dto.UserType;
import lab.io.rush.model.LectureForum;

/**
 * 讲坛票务服务
 * @author cqy
 */
public interface TicketService {

	int getTicketNum(String fid);

	LectureForum getForumById(String fid);

	java.util.List<LectureForum> listForums();

	PurchaseStatusDto createForum(String adminCid, String name, java.sql.Timestamp time,
			String location, int totalNum, String intro, String imageUrl,
			java.sql.Timestamp ticketGrabbingStartTime, int durationMinutes,
			Double latitude, Double longitude, int checkInRadiusMeters);

	PurchaseStatusDto updateForum(String counselorCid, String fid, String name, java.sql.Timestamp time,
			String location, int totalNum, String intro, String imageUrl,
			java.sql.Timestamp ticketGrabbingStartTime, int durationMinutes,
			Double latitude, Double longitude, int checkInRadiusMeters);

	PurchaseStatusDto snapForumTicket(UserType userType, String uid, String fid, int num);

	PurchaseStatusDto deleteForum(String counselorCid, String fid);

	java.util.List<String> listPurchasedFidsByUid(String uid);
}

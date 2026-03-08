package lab.io.rush.dto;

import org.json.JSONObject;

import lab.io.rush.model.LectureForum;

/**
 * 讲坛信息DTO
 * @author cqy
 */
public class LectureForumDto implements Dto {

	private String fid;
	private String name;
	private String time;
	private String ticketGrabbingStartTime;
	private String location;
	private int totalNum;
	private int num;
	private String intro;
	private String imageUrl;
	private String adminCid;
	private int durationMinutes;
	private Double latitude;
	private Double longitude;
	private int checkInRadiusMeters;

	public static LectureForumDto from(LectureForum f) {
		if (f == null) return null;
		LectureForumDto dto = new LectureForumDto();
		dto.fid = f.getFid();
		dto.name = f.getName();
		dto.time = f.getTime() != null ? f.getTime().toString() : "";
		dto.ticketGrabbingStartTime = f.getTicketGrabbingStartTime() != null ? f.getTicketGrabbingStartTime().toString() : "";
		dto.location = f.getLocation();
		dto.totalNum = f.getTotalNum();
		dto.num = f.getNum();
		dto.intro = f.getIntro();
		dto.imageUrl = f.getImageUrl();
		dto.adminCid = f.getAdminCid();
		dto.durationMinutes = f.getDurationMinutes();
		dto.latitude = f.getLatitude();
		dto.longitude = f.getLongitude();
		dto.checkInRadiusMeters = f.getCheckInRadiusMeters();
		return dto;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		o.put("fid", fid);
		o.put("name", name);
		o.put("time", time);
		o.put("ticketGrabbingStartTime", ticketGrabbingStartTime != null ? ticketGrabbingStartTime : "");
		o.put("location", location);
		o.put("totalNum", totalNum);
		o.put("num", num);
		o.put("intro", intro);
		o.put("imageUrl", imageUrl);
		o.put("adminCid", adminCid);
		o.put("durationMinutes", durationMinutes);
		o.put("latitude", latitude);
		o.put("longitude", longitude);
		o.put("checkInRadiusMeters", checkInRadiusMeters);
		return o;
	}
}

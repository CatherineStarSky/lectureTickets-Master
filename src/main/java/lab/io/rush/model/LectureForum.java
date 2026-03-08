package lab.io.rush.model;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.jdo.annotations.IdGeneratorStrategy;
import javax.jdo.annotations.PersistenceCapable;
import javax.jdo.annotations.Persistent;
import javax.jdo.annotations.PrimaryKey;

/**
 * 大学讲坛票模型
 * @author cqy
 */
@PersistenceCapable(table = "lecture_forum")
public class LectureForum implements Serializable {

	private static final long serialVersionUID = 1L;

	@PrimaryKey
	@Persistent(valueStrategy = IdGeneratorStrategy.UUIDHEX)
	private String fid;           // 讲坛id

	@Persistent
	private String name;          // 讲坛名称

	@Persistent
	private Timestamp time;       // 讲坛开始时间

	/** 开始抢票时间，抢票持续到票抢完或讲坛开始 */
	@Persistent
	private Timestamp ticketGrabbingStartTime;

	@Persistent
	private String location;      // 地点

	@Persistent
	private int totalNum;         // 讲坛总票数

	@Persistent
	private int num;              // 剩余票数

	@Persistent
	private String intro;         // 讲坛简介

	@Persistent
	private String imageUrl;      // 讲坛封面图片URL

	@Persistent
	private String adminCid;      // 讲坛管理员（发布讲坛的辅导员id）

	/** 讲坛持续时长（分钟），用于打卡时间校验 */
	@Persistent
	private int durationMinutes = 120;

	/** 讲坛地点纬度，用于打卡位置校验 */
	@Persistent
	private Double latitude;

	/** 讲坛地点经度，用于打卡位置校验 */
	@Persistent
	private Double longitude;

	/** 打卡允许的半径（米），默认100米 */
	@Persistent
	private int checkInRadiusMeters = 100;

	public String getFid() {
		return fid;
	}

	public void setFid(String fid) {
		this.fid = fid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Timestamp getTime() {
		return time;
	}

	public void setTime(Timestamp time) {
		this.time = time;
	}

	public Timestamp getTicketGrabbingStartTime() {
		return ticketGrabbingStartTime;
	}

	public void setTicketGrabbingStartTime(Timestamp ticketGrabbingStartTime) {
		this.ticketGrabbingStartTime = ticketGrabbingStartTime;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public int getTotalNum() {
		return totalNum;
	}

	public void setTotalNum(int totalNum) {
		this.totalNum = totalNum;
	}

	public int getNum() {
		return num;
	}

	public void setNum(int num) {
		this.num = num;
	}

	public String getIntro() {
		return intro;
	}

	public void setIntro(String intro) {
		this.intro = intro;
	}

	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	public String getAdminCid() {
		return adminCid;
	}

	public void setAdminCid(String adminCid) {
		this.adminCid = adminCid;
	}

	public int getDurationMinutes() {
		return durationMinutes;
	}

	public void setDurationMinutes(int durationMinutes) {
		this.durationMinutes = durationMinutes;
	}

	public Double getLatitude() {
		return latitude;
	}

	public void setLatitude(Double latitude) {
		this.latitude = latitude;
	}

	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	public int getCheckInRadiusMeters() {
		return checkInRadiusMeters;
	}

	public void setCheckInRadiusMeters(int checkInRadiusMeters) {
		this.checkInRadiusMeters = checkInRadiusMeters;
	}
}

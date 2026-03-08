package lab.io.rush.model;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.jdo.annotations.IdGeneratorStrategy;
import javax.jdo.annotations.PersistenceCapable;
import javax.jdo.annotations.Persistent;
import javax.jdo.annotations.PrimaryKey;

/**
 * 讲坛观看记录（学生观看完成后记录）
 * @author cqy
 */
@PersistenceCapable(table = "lecture_watch_record")
public class LectureWatchRecord implements Serializable {

	private static final long serialVersionUID = 1L;

	@PrimaryKey
	@Persistent(valueStrategy = IdGeneratorStrategy.UUIDHEX)
	private String id;

	@Persistent
	private String uid; // 学生id

	@Persistent
	private String fid; // 讲坛id

	@Persistent
	private Timestamp watchTime;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public String getFid() {
		return fid;
	}

	public void setFid(String fid) {
		this.fid = fid;
	}

	public Timestamp getWatchTime() {
		return watchTime;
	}

	public void setWatchTime(Timestamp watchTime) {
		this.watchTime = watchTime;
	}
}


package lab.io.rush.model;

import java.io.Serializable;
import java.sql.Timestamp;

import javax.jdo.annotations.IdGeneratorStrategy;
import javax.jdo.annotations.PersistenceCapable;
import javax.jdo.annotations.Persistent;
import javax.jdo.annotations.PrimaryKey;

/**
 * 学生读后感（讲坛观后感）
 * @author cqy
 */
@PersistenceCapable(table = "reflection")
public class Reflection implements Serializable {

	private static final long serialVersionUID = 1L;

	@PrimaryKey
	@Persistent(valueStrategy = IdGeneratorStrategy.UUIDHEX)
	private String id;

	@Persistent
	private String uid; // 学生id

	@Persistent
	private String fid; // 讲坛id

	@Persistent
	private String content;

	@Persistent
	private Timestamp submitTime;

	/**
	 * 评分：-1 代表未评分；>=60 合格获得 1 学分
	 */
	@Persistent
	private int score = -1;

	@Persistent
	private String reviewerCid; // 辅导员id

	@Persistent
	private Timestamp reviewTime;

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

	public String getContent() {
		return content;
	}

	public void setContent(String content) {
		this.content = content;
	}

	public Timestamp getSubmitTime() {
		return submitTime;
	}

	public void setSubmitTime(Timestamp submitTime) {
		this.submitTime = submitTime;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public String getReviewerCid() {
		return reviewerCid;
	}

	public void setReviewerCid(String reviewerCid) {
		this.reviewerCid = reviewerCid;
	}

	public Timestamp getReviewTime() {
		return reviewTime;
	}

	public void setReviewTime(Timestamp reviewTime) {
		this.reviewTime = reviewTime;
	}
}


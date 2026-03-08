package lab.io.rush.model;

import java.io.Serializable;

import javax.jdo.annotations.PersistenceCapable;
import javax.jdo.annotations.Persistent;
import javax.jdo.annotations.PrimaryKey;

/**
 * 学生模型（学生id、学生姓名、学生密码）
 * @author cqy
 */
@PersistenceCapable(table = "student")
public class Student implements Serializable {

	private static final long serialVersionUID = 1L;

	@PrimaryKey
	@Persistent
	private String sid;  // 学生id

	@Persistent
	private String name;

	@Persistent
	private String password;

	@Persistent
	private String email;  // 联系邮箱，用于抢票通知

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSid() {
		return sid;
	}

	public void setSid(String sid) {
		this.sid = sid;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}

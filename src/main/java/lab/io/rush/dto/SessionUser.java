package lab.io.rush.dto;

import java.io.Serializable;

/**
 * 会话用户，统一表示辅导员或学生
 * @author cqy
 */
public class SessionUser implements Serializable {

	private static final long serialVersionUID = 1L;

	private UserType userType;
	private String id;
	private String name;

	public SessionUser() {
	}

	public SessionUser(UserType userType, String id, String name) {
		this.userType = userType;
		this.id = id;
		this.name = name;
	}

	public UserType getUserType() {
		return userType;
	}

	public void setUserType(UserType userType) {
		this.userType = userType;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
}

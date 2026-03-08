package lab.io.rush.dto;

/**
 * 用户类型枚举
 * @author cqy
 */
public enum UserType {
	COUNSELOR("辅导员"),
	STUDENT("学生");

	private final String displayName;

	UserType(String displayName) {
		this.displayName = displayName;
	}

	public String getDisplayName() {
		return displayName;
	}
}

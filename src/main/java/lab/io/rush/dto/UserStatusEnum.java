package lab.io.rush.dto;

/**
 * 用户状态枚举
 * @author cqy
 */
public enum UserStatusEnum {
	REGISTER_SUCCESS(101, "恭喜您,注册成功"),
	EMAIL_EXIT(102, "该邮箱已被注册"),
	ID_EXIT(105, "该ID已被注册"),
	REGISTER_FAIL(103, "很遗憾,注册失败"),
	REGISTER_ERROR(104, "很遗憾,注册出错"),
	LOGIN_SUCCESS(201, "恭喜您,登录成功"),
	LOGIN_FAIL(202, "很遗憾,登录失败"),
	LOGIN_ERROR(203, "很遗憾,登录出错"),
	LOGOUT_SUCCESS(301, "恭喜您,注销成功"),
	USER_NO_LOGIN(302, "很遗憾,您未登录");

	private int code;
	private String message;

	private UserStatusEnum(int code, String message) {
		this.code = code;
		this.message = message;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}

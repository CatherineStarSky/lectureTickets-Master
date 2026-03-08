package lab.io.rush.dto;

/**
 * 通用操作状态枚举
 * @author cqy
 */
public enum ActionStatusEnum {
	SUCCESS(101, "操作成功！"),
	FAIL(102, "操作失败！"),
	NOT_LOGIN(401, "您未登录！"),
	NO_PERMISSION(403, "无权限！"),
	NOT_WATCHED(201, "请先观看该讲坛后再写读后感！"),
	ALREADY_SUBMITTED(202, "该讲坛读后感已提交！"),
	INVALID_SCORE(203, "评分必须在0-100之间！"),
	SCORE_SUCCESS(204, "评分成功！60分及以上将为学生计入1学分。"),
	OUT_OF_TIME(301, "当前不在讲坛进行时间段内，无法打卡！"),
	OUT_OF_LOCATION(302, "您未在讲坛指定地点附近，无法打卡！"),
	FORUM_NO_GEO(303, "该讲坛未设置打卡地点坐标，请联系管理员！");

	private int code;
	private String message;

	private ActionStatusEnum(int code, String message) {
		this.code = code;
		this.message = message;
	}

	public int getCode() {
		return code;
	}

	public String getMessage() {
		return message;
	}
}


package lab.io.rush.dto;

/**
 * 购票状态枚举
 * @author cqy
 */
public enum PurchaseStatusEnum {
	NOT_ENOUGH(201, "余票不足！"),
	PURCHASE_FAIL(202, "购买失败！"),
	MORE_THAN_NUM(203, "每人最多购买2张讲坛票！"),
	ALREADY_PURCHASED(205, "您已抢过该讲坛的票，每人限抢一张！"),
	PURCHASE_ERROR(204, "系统异常,购买失败！"),
	SUCCESS(101, "恭喜您,购买成功！"),
	CREATE_FORUM_SUCCESS(105, "讲坛发布成功！"),
	CREATE_FORUM_FAIL(106, "讲坛发布失败！"),
	DELETE_FORUM_SUCCESS(107, "讲坛删除成功！"),
	DELETE_FORUM_FAIL(108, "讲坛删除失败！"),
	GRAB_NOT_STARTED(401, "抢票尚未开始！"),
	GRAB_ENDED(402, "抢票已结束（讲坛已开始或票已抢完）！");

	private int code;
	private String message;

	private PurchaseStatusEnum(int code, String message) {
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

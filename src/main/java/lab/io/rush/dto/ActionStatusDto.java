package lab.io.rush.dto;

import org.json.JSONObject;

/**
 * 通用操作状态DTO
 * @author cqy
 */
public class ActionStatusDto implements Dto {
	private boolean status;
	private int code;
	private String message;

	public ActionStatusDto(ActionStatusEnum e) {
		this.code = e.getCode();
		this.message = e.getMessage();
		this.status = (e == ActionStatusEnum.SUCCESS || e == ActionStatusEnum.SCORE_SUCCESS);
	}

	public ActionStatusDto(int code, String message, boolean status) {
		this.code = code;
		this.message = message;
		this.status = status;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		o.put("code", code);
		o.put("message", message);
		o.put("status", status);
		return o;
	}
}


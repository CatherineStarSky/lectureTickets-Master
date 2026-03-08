package lab.io.rush.dto;

import org.json.JSONObject;

import lab.io.rush.model.Reflection;

/**
 * 读后感详情DTO（用于查看全文）
 */
public class ReflectionDetailDto implements Dto {

	private Reflection reflection;
	private String forumName;

	public ReflectionDetailDto(Reflection reflection, String forumName) {
		this.reflection = reflection;
		this.forumName = forumName;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		if (reflection != null) {
			o.put("id", reflection.getId());
			o.put("uid", reflection.getUid());
			o.put("fid", reflection.getFid());
			o.put("content", reflection.getContent() != null ? reflection.getContent() : "");
			o.put("submitTime", reflection.getSubmitTime() != null ? reflection.getSubmitTime().toString() : "");
			o.put("forumName", forumName != null ? forumName : "");
		}
		return o;
	}
}

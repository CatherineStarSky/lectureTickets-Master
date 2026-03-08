package lab.io.rush.dto;

import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import lab.io.rush.model.Reflection;

/**
 * 待审阅读后感列表DTO（辅导员端）
 * @author cqy
 */
public class PendingReflectionListDto implements Dto {

	private List<Reflection> list;
	private Map<String, String> forumNames;

	public PendingReflectionListDto(List<Reflection> list, Map<String, String> forumNames) {
		this.list = list;
		this.forumNames = forumNames;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		JSONArray arr = new JSONArray();
		if (list != null) {
			for (Reflection r : list) {
				JSONObject item = new JSONObject();
				item.put("id", r.getId());
				item.put("uid", r.getUid());
				item.put("fid", r.getFid());
				String fname = (forumNames != null && r.getFid() != null) ? forumNames.get(r.getFid()) : null;
				item.put("forumName", fname != null ? fname : ("讲坛 " + (r.getFid() != null ? r.getFid() : "")));
				item.put("content", r.getContent());
				item.put("submitTime", r.getSubmitTime() != null ? r.getSubmitTime().toString() : "");
				arr.put(item);
			}
		}
		o.put("pending", arr);
		return o;
	}
}


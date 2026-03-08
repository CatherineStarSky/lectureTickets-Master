package lab.io.rush.dto;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import lab.io.rush.model.Reflection;

/**
 * 读后感列表DTO（学生端）
 * @author cqy
 */
public class ReflectionListDto implements Dto {

	private List<Reflection> list;

	public ReflectionListDto(List<Reflection> list) {
		this.list = list;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		JSONArray arr = new JSONArray();
		if (list != null) {
			for (Reflection r : list) {
				JSONObject item = new JSONObject();
				item.put("id", r.getId());
				item.put("fid", r.getFid());
				item.put("content", r.getContent());
				item.put("submitTime", r.getSubmitTime() != null ? r.getSubmitTime().toString() : "");
				item.put("score", r.getScore());
				arr.put(item);
			}
		}
		o.put("reflections", arr);
		return o;
	}
}


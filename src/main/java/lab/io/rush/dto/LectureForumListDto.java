package lab.io.rush.dto;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import lab.io.rush.model.LectureForum;

/**
 * 讲坛列表DTO（按fid去重，每个讲坛只输出一条）
 * @author cqy
 */
public class LectureForumListDto implements Dto {

	private List<LectureForum> forums;

	public LectureForumListDto(List<LectureForum> forums) {
		this.forums = forums;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		JSONArray arr = new JSONArray();
		Map<String, LectureForum> byFid = new LinkedHashMap<>();
		if (forums != null) {
			for (LectureForum f : forums) {
				if (f != null && f.getFid() != null && !byFid.containsKey(f.getFid())) {
					byFid.put(f.getFid(), f);
				}
			}
		}
		for (LectureForum f : byFid.values()) {
			arr.put(LectureForumDto.from(f).toJson());
		}
		o.put("forums", arr);
		return o;
	}
}

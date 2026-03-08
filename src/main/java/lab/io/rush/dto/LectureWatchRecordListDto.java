package lab.io.rush.dto;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import lab.io.rush.model.LectureWatchRecord;

/**
 * 观看记录列表DTO
 * @author cqy
 */
public class LectureWatchRecordListDto implements Dto {

	private List<LectureWatchRecord> list;

	public LectureWatchRecordListDto(List<LectureWatchRecord> list) {
		this.list = list;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		JSONArray arr = new JSONArray();
		if (list != null) {
			for (LectureWatchRecord r : list) {
				JSONObject item = new JSONObject();
				item.put("id", r.getId());
				item.put("uid", r.getUid());
				item.put("fid", r.getFid());
				item.put("watchTime", r.getWatchTime() != null ? r.getWatchTime().toString() : "");
				arr.put(item);
			}
		}
		o.put("records", arr);
		return o;
	}
}


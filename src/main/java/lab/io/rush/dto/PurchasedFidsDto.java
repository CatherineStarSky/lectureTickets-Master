package lab.io.rush.dto;

import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

/**
 * 已购讲坛ID列表DTO
 */
public class PurchasedFidsDto implements Dto {

	private List<String> fids;

	public PurchasedFidsDto(List<String> fids) {
		this.fids = fids;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		JSONArray arr = new JSONArray();
		if (fids != null) {
			for (String fid : fids) {
				arr.put(fid);
			}
		}
		o.put("fids", arr);
		return o;
	}
}

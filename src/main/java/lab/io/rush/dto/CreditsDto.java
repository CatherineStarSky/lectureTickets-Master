package lab.io.rush.dto;

import org.json.JSONObject;

/**
 * 学分DTO
 * @author cqy
 */
public class CreditsDto implements Dto {
	private int credits;

	public CreditsDto(int credits) {
		this.credits = credits;
	}

	@Override
	public JSONObject toJson() {
		JSONObject o = new JSONObject();
		o.put("credits", credits);
		return o;
	}
}


package lab.io.rush.controller;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import lab.io.rush.dto.ActionStatusDto;
import lab.io.rush.dto.ActionStatusEnum;
import lab.io.rush.dto.PendingReflectionListDto;
import lab.io.rush.dto.ReflectionDetailDto;
import lab.io.rush.dto.ReflectionListDto;
import lab.io.rush.dto.SessionUser;
import lab.io.rush.dto.UserType;
import lab.io.rush.service.LectureService;
import lab.io.rush.util.ResponseHelper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

/**
 * 观看记录/读后感/学分接口
 * @author cqy
 */
@Controller
@RequestMapping("/lecture")
public class LectureController extends MultiActionController {

	@Autowired
	private LectureService lectureService;

	@RequestMapping(value = { "/checkIn.do" }, method = { RequestMethod.POST })
	public void checkIn(HttpSession session, HttpServletResponse response,
			@RequestParam("fid") String fid,
			@RequestParam(value = "lat", required = false, defaultValue = "0") double lat,
			@RequestParam(value = "lng", required = false, defaultValue = "0") double lng) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NOT_LOGIN));
			return;
		}
		if (su.getUserType() != UserType.STUDENT) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NO_PERMISSION));
			return;
		}
		new ResponseHelper().send(response, lectureService.checkIn(su.getId(), fid, lat, lng));
	}

	@RequestMapping(value = { "/watch.do" }, method = { RequestMethod.POST })
	public void watch(HttpSession session, HttpServletResponse response, @RequestParam("fid") String fid) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NOT_LOGIN));
			return;
		}
		if (su.getUserType() != UserType.STUDENT) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NO_PERMISSION));
			return;
		}
		new ResponseHelper().send(response, lectureService.watch(su.getId(), fid));
	}

	@RequestMapping(value = { "/listWatchRecords.do" }, method = { RequestMethod.GET })
	public void listWatchRecords(HttpSession session, HttpServletResponse response) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NOT_LOGIN));
			return;
		}
		if (su.getUserType() != UserType.STUDENT) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NO_PERMISSION));
			return;
		}
		new ResponseHelper().send(response, lectureService.listWatchRecords(su.getId()));
	}

	@RequestMapping(value = { "/submitReflection.do" }, method = { RequestMethod.POST })
	public void submitReflection(HttpSession session, HttpServletResponse response,
			@RequestParam("fid") String fid, @RequestParam("content") String content) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NOT_LOGIN));
			return;
		}
		if (su.getUserType() != UserType.STUDENT) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NO_PERMISSION));
			return;
		}
		new ResponseHelper().send(response, lectureService.submitReflection(su.getId(), fid, content));
	}

	@RequestMapping(value = { "/listMyReflections.do" }, method = { RequestMethod.GET })
	public void listMyReflections(HttpSession session, HttpServletResponse response) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NOT_LOGIN));
			return;
		}
		if (su.getUserType() != UserType.STUDENT) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NO_PERMISSION));
			return;
		}
		ReflectionListDto dto = lectureService.listMyReflections(su.getId());
		new ResponseHelper().send(response, dto);
	}

	@RequestMapping(value = { "/getCredits.do" }, method = { RequestMethod.GET })
	public void getCredits(HttpSession session, HttpServletResponse response) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NOT_LOGIN));
			return;
		}
		if (su.getUserType() != UserType.STUDENT) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NO_PERMISSION));
			return;
		}
		new ResponseHelper().send(response, lectureService.getCredits(su.getId()));
	}

	@RequestMapping(value = { "/listPendingReflections.do" }, method = { RequestMethod.GET })
	public void listPendingReflections(HttpSession session, HttpServletResponse response) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NOT_LOGIN));
			return;
		}
		if (su.getUserType() != UserType.COUNSELOR) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NO_PERMISSION));
			return;
		}
		PendingReflectionListDto dto = lectureService.listPendingReflections();
		new ResponseHelper().send(response, dto);
	}

	@RequestMapping(value = { "/getReflection.do" }, method = { RequestMethod.GET })
	public void getReflection(HttpSession session, HttpServletResponse response, @RequestParam("id") String id) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new lab.io.rush.dto.ReflectionDetailDto(null, ""));
			return;
		}
		if (su.getUserType() != UserType.COUNSELOR) {
			new ResponseHelper().send(response, new lab.io.rush.dto.ReflectionDetailDto(null, ""));
			return;
		}
		ReflectionDetailDto dto = lectureService.getReflectionDetail(id);
		new ResponseHelper().send(response, dto);
	}

	@RequestMapping(value = { "/scoreReflection.do" }, method = { RequestMethod.POST })
	public void scoreReflection(HttpSession session, HttpServletResponse response,
			@RequestParam("reflectionId") String reflectionId, @RequestParam("score") int score) {
		SessionUser su = (SessionUser) session.getAttribute("user");
		if (su == null) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NOT_LOGIN));
			return;
		}
		if (su.getUserType() != UserType.COUNSELOR) {
			new ResponseHelper().send(response, new ActionStatusDto(ActionStatusEnum.NO_PERMISSION));
			return;
		}
		new ResponseHelper().send(response, lectureService.scoreReflection(su.getId(), reflectionId, score));
	}
}


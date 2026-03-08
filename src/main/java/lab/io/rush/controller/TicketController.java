package lab.io.rush.controller;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import lab.io.rush.dto.LectureForumDto;
import lab.io.rush.dto.LectureForumListDto;
import lab.io.rush.dto.PurchaseStatusDto;
import lab.io.rush.dto.PurchasedFidsDto;
import lab.io.rush.dto.PurchaseStatusEnum;
import lab.io.rush.dto.SessionUser;
import lab.io.rush.service.TicketService;
import lab.io.rush.util.ResponseHelper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

/**
 * 讲坛票务Web接口
 * @author cqy
 */
@Controller
@RequestMapping("/ticket")
public class TicketController extends MultiActionController {

	@Autowired
	private TicketService ticketService;

	/**
	 * 获取讲坛余票数
	 * @param fid 讲坛ID
	 */
	@RequestMapping(value = { "/getTicketNum.do" }, method = { RequestMethod.GET })
	public void getTicketNum(HttpServletResponse response,
			@RequestParam("fid") String fid) {
		try {
			int num = ticketService.getTicketNum(fid);
			new ResponseHelper().send(response, String.valueOf(num));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@RequestMapping(value = { "/getForum.do" }, method = { RequestMethod.GET })
	public void getForum(HttpServletResponse response, @RequestParam("fid") String fid) {
		try {
			lab.io.rush.model.LectureForum forum = ticketService.getForumById(fid);
			LectureForumDto dto = LectureForumDto.from(forum);
			if (dto != null)
				new ResponseHelper().send(response, dto);
			else
				new ResponseHelper().send(response, "{}");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@RequestMapping(value = { "/createForum.do" }, method = { RequestMethod.POST })
	public void createForum(HttpSession session, HttpServletResponse response,
			@RequestParam("name") String name, @RequestParam("time") String time,
			@RequestParam("location") String location, @RequestParam("totalNum") int totalNum,
			@RequestParam(value = "intro", required = false) String intro,
			@RequestParam(value = "imageUrl", required = false) String imageUrl,
			@RequestParam(value = "ticketGrabbingStartTime", required = false) String ticketGrabbingStartTimeStr,
			@RequestParam(value = "durationMinutes", required = false, defaultValue = "120") int durationMinutes,
			@RequestParam(value = "latitude", required = false) Double latitude,
			@RequestParam(value = "longitude", required = false) Double longitude,
			@RequestParam(value = "checkInRadiusMeters", required = false, defaultValue = "100") int checkInRadiusMeters) {
		PurchaseStatusDto dto = null;
		try {
			SessionUser su = (SessionUser) session.getAttribute("user");
			if (su == null || su.getUserType() != lab.io.rush.dto.UserType.COUNSELOR) {
				dto = new PurchaseStatusDto(PurchaseStatusEnum.PURCHASE_ERROR);
			} else {
				java.sql.Timestamp ts = java.sql.Timestamp.valueOf(time);
				java.sql.Timestamp grabTs = null;
				if (ticketGrabbingStartTimeStr != null && !ticketGrabbingStartTimeStr.trim().isEmpty())
					grabTs = java.sql.Timestamp.valueOf(ticketGrabbingStartTimeStr.trim());
				dto = ticketService.createForum(su.getId(), name, ts, location, totalNum,
						intro != null ? intro : "", imageUrl != null ? imageUrl : "", grabTs, durationMinutes, latitude, longitude, checkInRadiusMeters);
			}
		} catch (Exception e) {
			if (dto == null) dto = new PurchaseStatusDto(PurchaseStatusEnum.PURCHASE_ERROR);
			e.printStackTrace();
		}
		new ResponseHelper().send(response, dto);
	}

	@RequestMapping(value = { "/updateForum.do" }, method = { RequestMethod.POST })
	public void updateForum(HttpSession session, HttpServletResponse response,
			@RequestParam("fid") String fid, @RequestParam("name") String name,
			@RequestParam("time") String time, @RequestParam("location") String location,
			@RequestParam("totalNum") int totalNum,
			@RequestParam(value = "intro", required = false) String intro,
			@RequestParam(value = "imageUrl", required = false) String imageUrl,
			@RequestParam(value = "ticketGrabbingStartTime", required = false) String ticketGrabbingStartTimeStr,
			@RequestParam(value = "durationMinutes", required = false, defaultValue = "120") int durationMinutes,
			@RequestParam(value = "latitude", required = false) Double latitude,
			@RequestParam(value = "longitude", required = false) Double longitude,
			@RequestParam(value = "checkInRadiusMeters", required = false, defaultValue = "100") int checkInRadiusMeters) {
		PurchaseStatusDto dto = null;
		try {
			SessionUser su = (SessionUser) session.getAttribute("user");
			if (su == null || su.getUserType() != lab.io.rush.dto.UserType.COUNSELOR) {
				dto = new PurchaseStatusDto(PurchaseStatusEnum.PURCHASE_ERROR);
			} else {
				java.sql.Timestamp ts = java.sql.Timestamp.valueOf(time);
				java.sql.Timestamp grabTs = null;
				if (ticketGrabbingStartTimeStr != null && !ticketGrabbingStartTimeStr.trim().isEmpty())
					grabTs = java.sql.Timestamp.valueOf(ticketGrabbingStartTimeStr.trim());
				dto = ticketService.updateForum(su.getId(), fid, name, ts, location, totalNum,
						intro != null ? intro : "", imageUrl != null ? imageUrl : "", grabTs, durationMinutes, latitude, longitude, checkInRadiusMeters);
			}
		} catch (Exception e) {
			if (dto == null)
				dto = new PurchaseStatusDto(PurchaseStatusEnum.PURCHASE_ERROR);
			e.printStackTrace();
		}
		new ResponseHelper().send(response, dto);
	}

	@RequestMapping(value = { "/deleteForum.do" }, method = { RequestMethod.POST })
	public void deleteForum(HttpSession session, HttpServletResponse response, @RequestParam("fid") String fid) {
		PurchaseStatusDto dto = null;
		try {
			SessionUser su = (SessionUser) session.getAttribute("user");
			if (su == null || su.getUserType() != lab.io.rush.dto.UserType.COUNSELOR) {
				dto = new PurchaseStatusDto(PurchaseStatusEnum.PURCHASE_ERROR);
			} else {
				dto = ticketService.deleteForum(su.getId(), fid);
			}
		} catch (Exception e) {
			dto = new PurchaseStatusDto(PurchaseStatusEnum.DELETE_FORUM_FAIL);
			e.printStackTrace();
		}
		new ResponseHelper().send(response, dto);
	}

	@RequestMapping(value = { "/listForums.do" }, method = { RequestMethod.GET })
	public void listForums(HttpServletResponse response) {
		try {
			response.setHeader("Cache-Control", "no-cache, no-store, must-revalidate");
			response.setHeader("Pragma", "no-cache");
			java.util.List<lab.io.rush.model.LectureForum> list = ticketService.listForums();
			new ResponseHelper().send(response, new LectureForumListDto(list));
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	@RequestMapping(value = { "/myPurchasedFids.do" }, method = { RequestMethod.GET })
	public void myPurchasedFids(HttpSession session, HttpServletResponse response) {
		try {
			SessionUser su = (SessionUser) session.getAttribute("user");
			if (su == null || su.getUserType() != lab.io.rush.dto.UserType.STUDENT) {
				new ResponseHelper().send(response, new PurchasedFidsDto(java.util.Collections.emptyList()));
				return;
			}
			java.util.List<String> fids = ticketService.listPurchasedFidsByUid(su.getId());
			new ResponseHelper().send(response, new PurchasedFidsDto(fids));
		} catch (Exception e) {
			e.printStackTrace();
			new ResponseHelper().send(response, new PurchasedFidsDto(java.util.Collections.emptyList()));
		}
	}

	@RequestMapping(value = { "/purchaseTicket.do" }, method = { RequestMethod.GET })
	public void purchaseTicket(HttpSession session,
			HttpServletResponse response, @RequestParam("fid") String fid,
			@RequestParam("num") int num) {
		PurchaseStatusDto purchaseStatusDto = null;
		try {
			SessionUser sessionUser = (SessionUser) session.getAttribute("user");
			String uid = sessionUser.getId();
			purchaseStatusDto = ticketService.snapForumTicket(sessionUser.getUserType(), uid, fid, num);
		} catch (Exception e) {
			if (purchaseStatusDto == null)
				purchaseStatusDto = new PurchaseStatusDto(
						PurchaseStatusEnum.PURCHASE_ERROR);
			e.printStackTrace();
		}
		new ResponseHelper().send(response, purchaseStatusDto);
	}
}

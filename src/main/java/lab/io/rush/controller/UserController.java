package lab.io.rush.controller;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import lab.io.rush.dto.SessionUser;
import lab.io.rush.dto.UserStatusDto;
import lab.io.rush.dto.UserStatusEnum;
import lab.io.rush.dto.UserType;
import lab.io.rush.service.AuthService;
import lab.io.rush.util.ResponseHelper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

/**
 * 用户服务Web接口（辅导员与学生）
 * @author cqy
 */
@Controller
@RequestMapping("/user")
public class UserController extends MultiActionController {

	@Autowired
	private AuthService authService;

	/**
	 * 辅导员注册
	 */
	@RequestMapping(value = { "/registerCounselor.do" }, method = { RequestMethod.POST })
	public void registerCounselor(HttpServletResponse response,
			@RequestParam("cid") String cid,
			@RequestParam("name") String name,
			@RequestParam("password") String password) {
		UserStatusDto dto = null;
		try {
			if (authService.isCounselorRegistered(cid))
				dto = new UserStatusDto(UserStatusEnum.ID_EXIT);
			else
				dto = authService.registerCounselor(cid, name, password);
		} catch (Exception e) {
			if (dto == null) {
				UserStatusDto err = new UserStatusDto(UserStatusEnum.REGISTER_ERROR);
				err.setMessage("注册出错：" + e.getMessage());
				dto = err;
			}
			e.printStackTrace();
		}
		new ResponseHelper().send(response, dto);
	}

	/**
	 * 学生注册
	 */
	@RequestMapping(value = { "/registerStudent.do" }, method = { RequestMethod.POST })
	public void registerStudent(HttpServletResponse response,
			@RequestParam("sid") String sid,
			@RequestParam("name") String name,
			@RequestParam("password") String password,
			@RequestParam(value = "email", required = false, defaultValue = "") String email) {
		UserStatusDto dto = null;
		try {
			if (authService.isStudentRegistered(sid))
				dto = new UserStatusDto(UserStatusEnum.ID_EXIT);
			else
				dto = authService.registerStudent(sid, name, password, email);
		} catch (Exception e) {
			if (dto == null) {
				UserStatusDto err = new UserStatusDto(UserStatusEnum.REGISTER_ERROR);
				err.setMessage("注册出错：" + e.getMessage());
				dto = err;
			}
			e.printStackTrace();
		}
		new ResponseHelper().send(response, dto);
	}

	/**
	 * 辅导员登录
	 */
	@RequestMapping(value = { "/loginCounselor.do" }, method = { RequestMethod.POST })
	public void loginCounselor(HttpSession session, HttpServletResponse response,
			@RequestParam("cid") String cid,
			@RequestParam("password") String password) {
		UserStatusDto dto = null;
		try {
			SessionUser su = authService.loginCounselor(cid, password);
			if (su != null) {
				session.setAttribute("user", su);
				dto = new UserStatusDto(UserStatusEnum.LOGIN_SUCCESS);
			} else
				dto = new UserStatusDto(UserStatusEnum.LOGIN_FAIL);
		} catch (Exception e) {
			if (dto == null)
				dto = new UserStatusDto(UserStatusEnum.LOGIN_ERROR);
			e.printStackTrace();
		}
		new ResponseHelper().send(response, dto);
	}

	/**
	 * 学生登录
	 */
	@RequestMapping(value = { "/loginStudent.do" }, method = { RequestMethod.POST })
	public void loginStudent(HttpSession session, HttpServletResponse response,
			@RequestParam("sid") String sid,
			@RequestParam("password") String password) {
		UserStatusDto dto = null;
		try {
			SessionUser su = authService.loginStudent(sid, password);
			if (su != null) {
				session.setAttribute("user", su);
				dto = new UserStatusDto(UserStatusEnum.LOGIN_SUCCESS);
			} else
				dto = new UserStatusDto(UserStatusEnum.LOGIN_FAIL);
		} catch (Exception e) {
			if (dto == null)
				dto = new UserStatusDto(UserStatusEnum.LOGIN_ERROR);
			e.printStackTrace();
		}
		new ResponseHelper().send(response, dto);
	}

	/**
	 * 登出接口
	 */
	@RequestMapping(value = { "/logout.do" }, method = { RequestMethod.GET })
	public void logout(HttpSession session, HttpServletResponse response) {
		UserStatusDto dto;
		if (session.getAttribute("user") != null) {
			session.removeAttribute("user");
			dto = new UserStatusDto(UserStatusEnum.LOGOUT_SUCCESS);
		} else
			dto = new UserStatusDto(UserStatusEnum.USER_NO_LOGIN);
		new ResponseHelper().send(response, dto);
	}
}

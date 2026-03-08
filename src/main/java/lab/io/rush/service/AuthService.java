package lab.io.rush.service;

import lab.io.rush.dto.SessionUser;
import lab.io.rush.dto.UserStatusDto;
import lab.io.rush.dto.UserType;

/**
 * 认证服务（辅导员与学生统一登录注册）
 * @author cqy
 */
public interface AuthService {

	/**
	 * 辅导员注册
	 */
	UserStatusDto registerCounselor(String cid, String name, String password);

	/**
	 * 学生注册
	 * @param email 联系邮箱，用于抢票前5分钟通知（可为空）
	 */
	UserStatusDto registerStudent(String sid, String name, String password, String email);

	/**
	 * 辅导员登录
	 */
	SessionUser loginCounselor(String cid, String password);

	/**
	 * 学生登录
	 */
	SessionUser loginStudent(String sid, String password);

	/**
	 * 检查辅导员id是否已注册
	 */
	boolean isCounselorRegistered(String cid);

	/**
	 * 检查学生id是否已注册
	 */
	boolean isStudentRegistered(String sid);
}

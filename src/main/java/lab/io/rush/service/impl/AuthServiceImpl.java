package lab.io.rush.service.impl;

import lab.io.rush.dao.CounselorDao;
import lab.io.rush.dao.StudentDao;
import lab.io.rush.dto.SessionUser;
import lab.io.rush.dto.UserStatusDto;
import lab.io.rush.dto.UserStatusEnum;
import lab.io.rush.dto.UserType;
import lab.io.rush.model.Counselor;
import lab.io.rush.model.Student;
import lab.io.rush.service.AuthService;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

/**
 * 认证服务实现
 * @author cqy
 */
@Transactional
public class AuthServiceImpl implements AuthService {

	@Autowired
	private CounselorDao counselorDao;
	@Autowired
	private StudentDao studentDao;

	@Override
	public UserStatusDto registerCounselor(String cid, String name, String password) {
		Counselor counselor = new Counselor();
		counselor.setCid(cid);
		counselor.setName(name);
		counselor.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
		return counselorDao.insert(counselor)
				? new UserStatusDto(UserStatusEnum.REGISTER_SUCCESS)
				: new UserStatusDto(UserStatusEnum.REGISTER_FAIL);
	}

	@Override
	public UserStatusDto registerStudent(String sid, String name, String password, String email) {
		Student student = new Student();
		student.setSid(sid);
		student.setName(name);
		student.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
		student.setEmail(email != null ? email.trim() : "");
		return studentDao.insert(student)
				? new UserStatusDto(UserStatusEnum.REGISTER_SUCCESS)
				: new UserStatusDto(UserStatusEnum.REGISTER_FAIL);
	}

	@Override
	public SessionUser loginCounselor(String cid, String password) {
		Counselor c = counselorDao.selectById(cid);
		if (c == null || !verifyPassword(password, c.getPassword()))
			return null;
		// 若为旧明文密码，登录成功后升级为哈希
		if (!c.getPassword().startsWith("$2")) {
			c.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
			counselorDao.updatePassword(cid, c.getPassword());
		}
		return new SessionUser(UserType.COUNSELOR, c.getCid(), c.getName());
	}

	@Override
	public SessionUser loginStudent(String sid, String password) {
		Student s = studentDao.selectById(sid);
		if (s == null || !verifyPassword(password, s.getPassword()))
			return null;
		// 若为旧明文密码，登录成功后升级为哈希
		if (!s.getPassword().startsWith("$2")) {
			s.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
			studentDao.updatePassword(sid, s.getPassword());
		}
		return new SessionUser(UserType.STUDENT, s.getSid(), s.getName());
	}

	/** 验证密码：支持 BCrypt 哈希或旧版明文（用于迁移） */
	private boolean verifyPassword(String plainPassword, String storedPassword) {
		if (storedPassword == null) return false;
		if (storedPassword.startsWith("$2")) {
			return BCrypt.checkpw(plainPassword, storedPassword);
		}
		return plainPassword.equals(storedPassword);
	}

	@Override
	public boolean isCounselorRegistered(String cid) {
		return counselorDao.selectById(cid) != null;
	}

	@Override
	public boolean isStudentRegistered(String sid) {
		return studentDao.selectById(sid) != null;
	}
}

package lab.io.rush.dao.impl;

import java.util.ArrayList;
import java.util.List;

import javax.jdo.PersistenceManager;
import javax.jdo.PersistenceManagerFactory;
import javax.jdo.Query;

import lab.io.rush.dao.StudentDao;
import lab.io.rush.model.Student;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * 学生数据层实现
 * @author cqy
 */
public class StudentDaoImpl implements StudentDao {

	@Autowired
	private PersistenceManagerFactory persistenceManagerFactory;

	@Override
	public boolean insert(Student student) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Student s = pm.makePersistent(student);
		return s != null;
	}

	@Override
	public Student selectById(String sid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Student.class, "sid == '" + sid + "'");
		@SuppressWarnings("unchecked")
		List<Student> list = (List<Student>) q.execute();
		return (list != null && !list.isEmpty()) ? list.get(0) : null;
	}

	@Override
	public Student selectByIdAndPassword(String sid, String password) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Student.class,
				"sid == '" + sid + "' && password == '" + password + "'");
		@SuppressWarnings("unchecked")
		List<Student> list = (List<Student>) q.execute();
		return (list != null && !list.isEmpty()) ? list.get(0) : null;
	}

	@Override
	public void updatePassword(String sid, String hashedPassword) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		String safeSid = sid.replace("'", "''");
		Query<?> q = pm.newQuery(Student.class, "sid == '" + safeSid + "'");
		@SuppressWarnings("unchecked")
		List<Student> list = (List<Student>) q.execute();
		if (list != null && !list.isEmpty()) {
			Student s = list.get(0);
			s.setPassword(hashedPassword);
			pm.makePersistent(s);
		}
	}

	@Override
	public List<Student> listAll() {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Student.class);
		@SuppressWarnings("unchecked")
		List<Student> list = (List<Student>) q.execute();
		return list != null ? list : new ArrayList<Student>();
	}
}

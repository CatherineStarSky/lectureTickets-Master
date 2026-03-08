package lab.io.rush.dao.impl;

import java.util.List;

import javax.jdo.PersistenceManager;
import javax.jdo.PersistenceManagerFactory;
import javax.jdo.Query;

import lab.io.rush.dao.CounselorDao;
import lab.io.rush.model.Counselor;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * 辅导员数据层实现
 * @author cqy
 */
public class CounselorDaoImpl implements CounselorDao {

	@Autowired
	private PersistenceManagerFactory persistenceManagerFactory;

	@Override
	public boolean insert(Counselor counselor) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Counselor c = pm.makePersistent(counselor);
		return c != null;
	}

	@Override
	public Counselor selectById(String cid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Counselor.class, "cid == '" + cid + "'");
		@SuppressWarnings("unchecked")
		List<Counselor> list = (List<Counselor>) q.execute();
		return (list != null && !list.isEmpty()) ? list.get(0) : null;
	}

	@Override
	public Counselor selectByIdAndPassword(String cid, String password) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Counselor.class,
				"cid == '" + cid + "' && password == '" + password + "'");
		@SuppressWarnings("unchecked")
		List<Counselor> list = (List<Counselor>) q.execute();
		return (list != null && !list.isEmpty()) ? list.get(0) : null;
	}

	@Override
	public void updatePassword(String cid, String hashedPassword) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		String safeCid = cid.replace("'", "''");
		Query<?> q = pm.newQuery(Counselor.class, "cid == '" + safeCid + "'");
		@SuppressWarnings("unchecked")
		List<Counselor> list = (List<Counselor>) q.execute();
		if (list != null && !list.isEmpty()) {
			Counselor c = list.get(0);
			c.setPassword(hashedPassword);
			pm.makePersistent(c);
		}
	}
}

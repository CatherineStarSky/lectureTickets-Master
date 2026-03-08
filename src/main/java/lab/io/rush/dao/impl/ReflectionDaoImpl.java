package lab.io.rush.dao.impl;

import java.util.ArrayList;
import java.util.List;

import javax.jdo.PersistenceManager;
import javax.jdo.PersistenceManagerFactory;
import javax.jdo.Query;

import lab.io.rush.dao.ReflectionDao;
import lab.io.rush.model.Reflection;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * 读后感DAO实现
 * @author cqy
 */
public class ReflectionDaoImpl implements ReflectionDao {

	@Autowired
	private PersistenceManagerFactory persistenceManagerFactory;

	@Override
	public boolean insert(Reflection reflection) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Reflection r = pm.makePersistent(reflection);
		return r != null;
	}

	@Override
	public Reflection selectById(String id) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Reflection.class, "id =='" + id + "'");
		@SuppressWarnings("unchecked")
		List<Reflection> list = (List<Reflection>) q.execute();
		return (list != null && !list.isEmpty()) ? list.get(0) : null;
	}

	@Override
	public Reflection selectByUidAndFid(String uid, String fid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Reflection.class, "uid =='" + uid + "' && fid == '" + fid + "'");
		@SuppressWarnings("unchecked")
		List<Reflection> list = (List<Reflection>) q.execute();
		return (list != null && !list.isEmpty()) ? list.get(0) : null;
	}

	@Override
	public List<Reflection> listByUid(String uid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Reflection.class, "uid =='" + uid + "'");
		@SuppressWarnings("unchecked")
		List<Reflection> list = (List<Reflection>) q.execute();
		return list != null ? list : new ArrayList<Reflection>();
	}

	@Override
	public List<Reflection> listPending() {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(Reflection.class, "score < 0");
		@SuppressWarnings("unchecked")
		List<Reflection> list = (List<Reflection>) q.execute();
		return list != null ? list : new ArrayList<Reflection>();
	}

	@Override
	public boolean update(Reflection reflection) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		pm.makePersistent(reflection);
		return true;
	}
}


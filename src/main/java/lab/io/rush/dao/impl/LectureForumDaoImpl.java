package lab.io.rush.dao.impl;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.jdo.PersistenceManager;
import javax.jdo.PersistenceManagerFactory;
import javax.jdo.Query;

import lab.io.rush.dao.LectureForumDao;
import lab.io.rush.model.LectureForum;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * 讲坛票数据层实现
 * @author cqy
 */
public class LectureForumDaoImpl implements LectureForumDao {

	@Autowired
	private PersistenceManagerFactory persistenceManagerFactory;

	@Override
	public int getTicketNum(String fid) {
		LectureForum forum = selectById(fid);
		return forum != null ? forum.getNum() : -1;
	}

	@Override
	public LectureForum selectById(String fid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(LectureForum.class, "fid == '" + fid + "'");
		@SuppressWarnings("unchecked")
		List<LectureForum> list = (List<LectureForum>) q.execute();
		return (list != null && !list.isEmpty()) ? list.get(0) : null;
	}

	@Override
	public boolean update(LectureForum forum) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		pm.makePersistent(forum);
		return true;
	}

	@Override
	public boolean decrementNum(String fid, int amount) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(LectureForum.class, "fid == '" + fid.replace("'", "''") + "'");
		@SuppressWarnings("unchecked")
		List<LectureForum> list = (List<LectureForum>) q.execute();
		if (list == null || list.isEmpty()) return false;
		LectureForum f = list.get(0);
		f.setNum(Math.max(0, f.getNum() - amount));
		pm.makePersistent(f);
		return true;
	}

	@Override
	public boolean setNum(String fid, int newNum) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(LectureForum.class, "fid == '" + fid.replace("'", "''") + "'");
		@SuppressWarnings("unchecked")
		List<LectureForum> list = (List<LectureForum>) q.execute();
		if (list == null || list.isEmpty()) return false;
		LectureForum f = list.get(0);
		f.setNum(Math.max(0, newNum));
		pm.makePersistent(f);
		return true;
	}

	@Override
	public List<LectureForum> selectAll() {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(LectureForum.class);
		@SuppressWarnings("unchecked")
		List<LectureForum> list = (List<LectureForum>) q.execute();
		if (list == null) return new ArrayList<LectureForum>();
		Map<String, LectureForum> byFid = new LinkedHashMap<String, LectureForum>();
		for (LectureForum f : list) {
			if (f != null && f.getFid() != null && !byFid.containsKey(f.getFid())) {
				byFid.put(f.getFid(), f);
			}
		}
		return new ArrayList<LectureForum>(byFid.values());
	}

	@Override
	public boolean insert(LectureForum forum) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		LectureForum f = pm.makePersistent(forum);
		return f != null;
	}

	@Override
	public boolean delete(String fid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(LectureForum.class, "fid == '" + fid.replace("'", "''") + "'");
		@SuppressWarnings("unchecked")
		List<LectureForum> list = (List<LectureForum>) q.execute();
		if (list == null || list.isEmpty()) return false;
		pm.deletePersistent(list.get(0));
		return true;
	}
}

package lab.io.rush.dao.impl;

import java.util.ArrayList;
import java.util.List;

import javax.jdo.PersistenceManager;
import javax.jdo.PersistenceManagerFactory;
import javax.jdo.Query;

import lab.io.rush.dao.LectureWatchRecordDao;
import lab.io.rush.model.LectureWatchRecord;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * 讲坛观看记录DAO实现
 * @author cqy
 */
public class LectureWatchRecordDaoImpl implements LectureWatchRecordDao {

	@Autowired
	private PersistenceManagerFactory persistenceManagerFactory;

	@Override
	public boolean insert(LectureWatchRecord record) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		LectureWatchRecord r = pm.makePersistent(record);
		return r != null;
	}

	@Override
	public boolean existsByUidAndFid(String uid, String fid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(LectureWatchRecord.class, "uid =='" + uid + "' && fid == '" + fid + "'");
		@SuppressWarnings("unchecked")
		List<LectureWatchRecord> list = (List<LectureWatchRecord>) q.execute();
		return list != null && !list.isEmpty();
	}

	@Override
	public List<LectureWatchRecord> listByUid(String uid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(LectureWatchRecord.class, "uid =='" + uid + "'");
		@SuppressWarnings("unchecked")
		List<LectureWatchRecord> list = (List<LectureWatchRecord>) q.execute();
		return list != null ? list : new ArrayList<LectureWatchRecord>();
	}
}


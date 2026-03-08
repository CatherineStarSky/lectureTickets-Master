package lab.io.rush.dao.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.jdo.PersistenceManager;
import javax.jdo.PersistenceManagerFactory;
import javax.jdo.Query;

import lab.io.rush.dao.PurchaseRecordDao;
import lab.io.rush.model.PurchaseRecord;

import org.springframework.beans.factory.annotation.Autowired;

/**
 * 购票服务持久层接口实现类
 * @author cqy
 * @data 2017年1月6日 下午2:20:12
 */
public class PurchaseRecordDaoImpl implements PurchaseRecordDao {

	@Autowired
	private PersistenceManagerFactory persistenceManagerFactory;

	@Override
	public boolean insert(PurchaseRecord purchaseRecord) {
		PersistenceManager pm = persistenceManagerFactory
				.getPersistenceManager();
		PurchaseRecord record = pm.makePersistent(purchaseRecord);
		boolean result = false;
		if (record != null)
			result = true;
		return result;
	}

	@Override
	public int getTicketNumPurchasedByUidAndFid(String uid, String fid) {
		PersistenceManager pm = persistenceManagerFactory
				.getPersistenceManager();
		Query<?> q = pm.newQuery(PurchaseRecord.class, "uid =='" + uid
				+ "'&& fid == '" + fid + "'");
		@SuppressWarnings("unchecked")
		List<PurchaseRecord> records = (List<PurchaseRecord>) q.execute();
		int num = 0;
		if (records != null) {
			for (PurchaseRecord r : records) {
				num += r.getNum();
			}
		}
		return num;
	}

	@Override
	public List<String> listPurchasedFidsByUid(String uid) {
		PersistenceManager pm = persistenceManagerFactory.getPersistenceManager();
		Query<?> q = pm.newQuery(PurchaseRecord.class, "uid == '" + uid + "'");
		@SuppressWarnings("unchecked")
		List<PurchaseRecord> records = (List<PurchaseRecord>) q.execute();
		Set<String> fids = new HashSet<>();
		if (records != null) {
			for (PurchaseRecord r : records) {
				if (r != null && r.getFid() != null && r.getNum() > 0)
					fids.add(r.getFid());
			}
		}
		return new ArrayList<>(fids);
	}
}

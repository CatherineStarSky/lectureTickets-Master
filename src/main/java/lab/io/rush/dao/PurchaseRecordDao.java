package lab.io.rush.dao;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import lab.io.rush.model.PurchaseRecord;

/**
 * 购票记录数据层
 * @author cqy
 */
public interface PurchaseRecordDao {

	/**
	 * 插入购票记录
	 * @param purchaseRecord 购票记录
	 * @return 是否成功
	 */
	@CacheEvict(value = "TicketNumPurchased",
			key = "'TicketNumPurchased-uid-fid:'+#purchaseRecord.uid+'-'+#purchaseRecord.fid",
			beforeInvocation = true)
	boolean insert(PurchaseRecord purchaseRecord);

	@Cacheable(value = "TicketNumPurchased",
			key = "'TicketNumPurchased-uid-fid:'+#uid+'-'+#fid")
	int getTicketNumPurchasedByUidAndFid(String uid, String fid);

	java.util.List<String> listPurchasedFidsByUid(String uid);
}

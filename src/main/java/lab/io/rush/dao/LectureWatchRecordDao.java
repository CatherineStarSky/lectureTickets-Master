package lab.io.rush.dao;

import java.util.List;

import lab.io.rush.model.LectureWatchRecord;

/**
 * 讲坛观看记录DAO
 * @author cqy
 */
public interface LectureWatchRecordDao {

	boolean insert(LectureWatchRecord record);

	boolean existsByUidAndFid(String uid, String fid);

	List<LectureWatchRecord> listByUid(String uid);
}


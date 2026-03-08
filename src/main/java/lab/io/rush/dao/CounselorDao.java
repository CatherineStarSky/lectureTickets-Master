package lab.io.rush.dao;

import lab.io.rush.model.Counselor;

/**
 * 辅导员数据层接口
 * @author cqy
 */
public interface CounselorDao {

	boolean insert(Counselor counselor);

	Counselor selectById(String cid);

	Counselor selectByIdAndPassword(String cid, String password);

	void updatePassword(String cid, String hashedPassword);
}

package lab.io.rush.dao;

import java.util.List;

import lab.io.rush.model.Reflection;

/**
 * 读后感DAO
 * @author cqy
 */
public interface ReflectionDao {

	boolean insert(Reflection reflection);

	Reflection selectById(String id);

	Reflection selectByUidAndFid(String uid, String fid);

	List<Reflection> listByUid(String uid);

	List<Reflection> listPending();

	boolean update(Reflection reflection);
}


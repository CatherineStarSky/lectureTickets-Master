package lab.io.rush.dao;

import java.util.List;

import lab.io.rush.model.LectureForum;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.Caching;

/**
 * 讲坛票数据层接口
 * @author cqy
 */
public interface LectureForumDao {

	@Cacheable(value = "LectureForumNum", key = "'LectureForumNum-id:'+#fid")
	int getTicketNum(String fid);

	@Cacheable(value = "LectureForum", key = "'LectureForum-id:'+#fid")
	LectureForum selectById(String fid);

	List<LectureForum> selectAll();

	@Caching(evict = {
			@CacheEvict(value = "LectureForum", key = "'LectureForum-id:'+#forum.fid", beforeInvocation = true),
			@CacheEvict(value = "LectureForumNum", key = "'LectureForumNum-id:'+#forum.fid", beforeInvocation = true)
	})
	boolean update(LectureForum forum);

	/**
	 * 仅扣减余票数，不涉及插入操作，避免 JDO 对 detached 对象误执行 insert
	 */
	@Caching(evict = {
			@CacheEvict(value = "LectureForum", key = "'LectureForum-id:'+#fid", beforeInvocation = true),
			@CacheEvict(value = "LectureForumNum", key = "'LectureForumNum-id:'+#fid", beforeInvocation = true)
	})
	boolean decrementNum(String fid, int amount);

	@Caching(evict = {
			@CacheEvict(value = "LectureForum", key = "'LectureForum-id:'+#fid", beforeInvocation = true),
			@CacheEvict(value = "LectureForumNum", key = "'LectureForumNum-id:'+#fid", beforeInvocation = true)
	})
	boolean setNum(String fid, int newNum);

	boolean insert(LectureForum forum);

	@CacheEvict(value = {"LectureForum", "LectureForumNum"}, allEntries = true, beforeInvocation = true)
	boolean delete(String fid);
}

package lab.io.rush.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import lab.io.rush.service.TicketRedisService;

/**
 * 抢票 Redis 服务实现
 * 使用 Redis 原子操作应对高并发
 * @author cqy
 */
@Service
public class TicketRedisServiceImpl implements TicketRedisService {

	private static final String KEY_TICKETS = "forum:tickets:";
	private static final String KEY_USER_COUNT = "forum:user:";

	@Autowired
	private StringRedisTemplate stringRedisTemplate;

	@Override
	public void loadToRedis(String fid, int remainingNum) {
		String key = KEY_TICKETS + fid;
		stringRedisTemplate.opsForValue().set(key, String.valueOf(Math.max(0, remainingNum)));
	}

	@Override
	public void removeFromRedis(String fid) {
		String key = KEY_TICKETS + fid;
		String userPrefix = KEY_USER_COUNT + fid + ":";
		stringRedisTemplate.delete(key);
		// 清理用户计数（可用 SCAN 按模式删除，此处简化为不清理，过期即可；或保留用于统计）
	}

	@Override
	public boolean tryGrab(String uid, String fid, int num) {
		String ticketsKey = KEY_TICKETS + fid;
		String userKey = KEY_USER_COUNT + fid + ":" + uid;

		if (!Boolean.TRUE.equals(stringRedisTemplate.hasKey(ticketsKey)))
			return false;

		// 1. 先增加用户已抢数量（每人每讲坛限1张）
		Long userCount = stringRedisTemplate.opsForValue().increment(userKey, num);
		if (userCount != null && userCount > 1) {
			stringRedisTemplate.opsForValue().increment(userKey, -num);
			return false;
		}

		// 2. 原子扣减余票
		Long newTickets = stringRedisTemplate.opsForValue().increment(ticketsKey, -num);
		if (newTickets != null && newTickets < 0) {
			stringRedisTemplate.opsForValue().increment(ticketsKey, num);
			stringRedisTemplate.opsForValue().increment(userKey, -num);
			return false;
		}
		return true;
	}

	@Override
	public int getRedisRemaining(String fid) {
		String key = KEY_TICKETS + fid;
		String s = stringRedisTemplate.opsForValue().get(key);
		if (s == null)
			return -1;
		try {
			return Integer.parseInt(s);
		} catch (NumberFormatException e) {
			return -1;
		}
	}

	@Override
	public boolean isLoadedInRedis(String fid) {
		return stringRedisTemplate.hasKey(KEY_TICKETS + fid);
	}
}

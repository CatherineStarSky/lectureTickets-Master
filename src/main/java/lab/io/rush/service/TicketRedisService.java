package lab.io.rush.service;

/**
 * 抢票 Redis 服务：余票移入/移出 Redis，原子扣减
 * @author cqy
 */
public interface TicketRedisService {

	/**
	 * 将讲坛余票移入 Redis（抢票开始时调用）
	 */
	void loadToRedis(String fid, int remainingNum);

	/**
	 * 将讲坛从 Redis 移出，并同步剩余票数回 DB（抢票结束时调用）
	 */
	void removeFromRedis(String fid);

	/**
	 * 原子抢票：校验用户限额与库存，扣减成功返回 true
	 * @return true 成功，false 失败（库存不足或用户已超限）
	 */
	boolean tryGrab(String uid, String fid, int num);

	/**
	 * 获取 Redis 中的余票数，若未加载返回 -1
	 */
	int getRedisRemaining(String fid);

	/**
	 * 检查讲坛是否已加载到 Redis
	 */
	boolean isLoadedInRedis(String fid);
}

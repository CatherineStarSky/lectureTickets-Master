package lab.io.rush.cache.redis;

import java.lang.reflect.Method;

import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.CachingConfigurerSupport;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.data.redis.cache.RedisCacheManager;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.connection.jedis.JedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;

/**
 * redis缓存配置类（不使用@Configuration，避免 JDK17+ 下 cglib 增强失败）
 */
public class RedisCacheConfig extends CachingConfigurerSupport {

	private final JedisConnectionFactory mJedisConnectionFactory;
	private final RedisTemplate<String, String> mRedisTemplate;
	private final RedisCacheManager mRedisCacheManager;
	private final KeyGenerator customKeyGenerator;

	public RedisCacheConfig(JedisConnectionFactory mJedisConnectionFactory,
			RedisTemplate<String, String> mRedisTemplate,
			RedisCacheManager mRedisCacheManager,
			KeyGenerator customKeyGenerator) {
		this.mJedisConnectionFactory = mJedisConnectionFactory;
		this.mRedisTemplate = mRedisTemplate;
		this.mRedisCacheManager = mRedisCacheManager;
		this.customKeyGenerator = customKeyGenerator;
	}

	public JedisConnectionFactory redisConnectionFactory() {
		return mJedisConnectionFactory;
	}

	public RedisTemplate<String, String> redisTemplate(RedisConnectionFactory cf) {
		return mRedisTemplate;
	}

	@Override
	public CacheManager cacheManager() {
		return mRedisCacheManager;
	}

	@Override
	public KeyGenerator keyGenerator() {
		return customKeyGenerator;
	}
}

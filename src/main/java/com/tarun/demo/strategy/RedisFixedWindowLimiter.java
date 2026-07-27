package com.tarun.demo.strategy;

import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class RedisFixedWindowLimiter implements RateLimiterStrategy {

    private static final int MAX_REQUESTS = 5;

    private final StringRedisTemplate redis;

    public RedisFixedWindowLimiter(StringRedisTemplate redis) {
        this.redis = redis;
    }

    @Override
    public boolean allowRequest(String key) {

        String redisKey = "rate_limit:" + key;

        Long count = redis.opsForValue().increment(redisKey);

        if (count == 1) {
            redis.expire(redisKey, 60, TimeUnit.SECONDS);
        }

        return count <= MAX_REQUESTS;
    }
}
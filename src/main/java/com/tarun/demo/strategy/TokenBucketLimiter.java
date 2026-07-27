package com.tarun.demo.strategy;

import com.tarun.demo.model.TokenBucket;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class TokenBucketLimiter implements RateLimiterStrategy {

    private static final int CAPACITY = 5;
    private static final int REFILL_RATE = 1; // tokens per second

    private final ConcurrentHashMap<String, TokenBucket> buckets =
            new ConcurrentHashMap<>();

    @Override
    public boolean allowRequest(String key) {

        long now = System.currentTimeMillis();

        buckets.putIfAbsent(key, new TokenBucket(CAPACITY, now));

        TokenBucket bucket = buckets.get(key);

        synchronized (bucket) {

            refill(bucket, now);

            if (bucket.getTokens() <= 0) {
                return false;
            }

            bucket.setTokens(bucket.getTokens() - 1);

            return true;
        }
    }

    private void refill(TokenBucket bucket, long now) {

        long seconds = (now - bucket.getLastRefillTime()) / 1000;

        if (seconds <= 0) {
            return;
        }

        int newTokens = (int) (seconds * REFILL_RATE);

        bucket.setTokens(
                Math.min(CAPACITY,
                        bucket.getTokens() + newTokens)
        );

        bucket.setLastRefillTime(now);
    }
}
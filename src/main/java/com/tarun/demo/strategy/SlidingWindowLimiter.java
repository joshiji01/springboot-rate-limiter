package com.tarun.demo.strategy;

import org.springframework.stereotype.Component;

import java.util.Deque;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class SlidingWindowLimiter implements RateLimiterStrategy {

    private static final int MAX_REQUESTS = 5;
    private static final long WINDOW_SIZE = 60_000;

    private final ConcurrentHashMap<String, Deque<Long>> cache =
            new ConcurrentHashMap<>();

    @Override
    public boolean allowRequest(String key) {

        long now = System.currentTimeMillis();

        cache.putIfAbsent(key, new LinkedList<>());

        Deque<Long> requests = cache.get(key);

        synchronized (requests) {

            while (!requests.isEmpty() &&
                    now - requests.peekFirst() >= WINDOW_SIZE) {
                requests.pollFirst();
            }

            if (requests.size() >= MAX_REQUESTS) {
                return false;
            }

            requests.offerLast(now);
            return true;
        }
    }
}
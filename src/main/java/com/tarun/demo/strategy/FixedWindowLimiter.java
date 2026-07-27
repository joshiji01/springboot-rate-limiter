package com.tarun.demo.strategy;

import com.tarun.demo.model.WindowData;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentHashMap;

@Component
public class FixedWindowLimiter implements RateLimiterStrategy {

    private static final int MAX_REQUESTS = 5;
    private static final long WINDOW_SIZE = 60_000;

    private final ConcurrentHashMap<String, WindowData> cache =
            new ConcurrentHashMap<>();

    @Override
    public boolean allowRequest(String key) {

        long currentTime = System.currentTimeMillis();

        cache.putIfAbsent(key, new WindowData(0, currentTime));

        WindowData data = cache.get(key);

        synchronized (data) {

            if (currentTime - data.getWindowStartTime() >= WINDOW_SIZE) {
                data.reset(currentTime);
                return true;
            }

            if (data.getRequestCount() < MAX_REQUESTS) {
                data.incrementRequestCount();
                return true;
            }

            return false;
        }
    }
}
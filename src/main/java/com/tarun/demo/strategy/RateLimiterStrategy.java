package com.tarun.demo.strategy;

public interface RateLimiterStrategy {

    boolean allowRequest(String key);

}

package com.kriti.ratelimiter.service;

import com.kriti.ratelimiter.model.TokenBucket;
import com.kriti.ratelimiter.config.RateLimiterConfig;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterService {

    private final ConcurrentHashMap<String, TokenBucket> buckets = new ConcurrentHashMap<>();

    private final RateLimiterConfig config;

    // Constructor Injection
    public RateLimiterService(RateLimiterConfig config) {
        this.config = config;
    }

    public boolean allowRequest(String userId) {
        TokenBucket bucket = buckets.computeIfAbsent(
                userId,
                key -> new TokenBucket(
                        config.getCapacity(),
                        config.getRefillRate()
                )
        );

        return bucket.allowRequest();
    }

    public double getRemainingTokens(String userId) {
        TokenBucket bucket = buckets.get(userId);
        return (bucket != null) ? bucket.getTokens() : 0;
    }

    public void resetBucket(String userId) {
        buckets.remove(userId);
    }
}
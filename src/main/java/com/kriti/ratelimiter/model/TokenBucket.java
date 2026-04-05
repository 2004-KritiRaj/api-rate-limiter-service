package com.kriti.ratelimiter.model;

public class TokenBucket {

    private int capacity;
    private double tokens;
    private double refillRate;
    private long lastRefillTime;

    public TokenBucket(int capacity, double refillRate) {
        this.capacity = capacity;
        this.tokens = capacity;
        this.refillRate = refillRate;
        this.lastRefillTime = System.currentTimeMillis();
    }

    public synchronized boolean allowRequest() {
        refill();

        if (tokens >= 1) {
            tokens -= 1;
            return true;
        }
        return false;
    }

    private void refill() {
        long now = System.currentTimeMillis();
        double tokensToAdd = (now - lastRefillTime) / 1000.0 * refillRate;

        tokens = Math.min(capacity, tokens + tokensToAdd);
        lastRefillTime = now;
    }

    public double getTokens() {
        return tokens;
    }
}
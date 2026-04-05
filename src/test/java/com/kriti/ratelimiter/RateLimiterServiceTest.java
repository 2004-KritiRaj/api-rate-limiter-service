package com.kriti.ratelimiter;

import com.kriti.ratelimiter.config.RateLimiterConfig;
import com.kriti.ratelimiter.service.RateLimiterService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RateLimiterServiceTest {

    private RateLimiterService service;

    public RateLimiterServiceTest() {
        RateLimiterConfig config = new RateLimiterConfig();
        config.setCapacity(20);
        config.setRefillRate(2);

        service = new RateLimiterService(config);
    }

    // 👇 ADD TESTS HERE

    @Test
    void testAllowRequest() {
        boolean result = service.allowRequest("kriti");
        assertTrue(result);
    }

    @Test
    void testRateLimitExceeded() {
        String user = "kriti";

        for (int i = 0; i < 25; i++) {
            service.allowRequest(user);
        }

        boolean result = service.allowRequest(user);
        assertFalse(result);
    }

    @Test
    void testTokensDecrease() {
        String user = "kriti";

        // create bucket first
        service.allowRequest(user);

        double before = service.getRemainingTokens(user);

        service.allowRequest(user);

        double after = service.getRemainingTokens(user);

        assertTrue(after < before);
    }

    @Test
    void testResetBucket() {
        String user = "kriti";

        service.allowRequest(user);
        service.resetBucket(user);

        double tokens = service.getRemainingTokens(user);
        assertEquals(0, tokens);
    }

    @Test
    void testRefillTokens() throws InterruptedException {
        String user = "kriti";

        service.allowRequest(user);

        Thread.sleep(2000);

        double tokens = service.getRemainingTokens(user);

        assertTrue(tokens > 0);
    }
}
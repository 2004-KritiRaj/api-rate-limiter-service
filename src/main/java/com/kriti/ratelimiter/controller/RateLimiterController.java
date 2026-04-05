package com.kriti.ratelimiter.controller;

import com.kriti.ratelimiter.service.RateLimiterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api")
public class RateLimiterController {

    @Autowired
    private RateLimiterService rateLimiterService;

    @GetMapping("/check")
    public ResponseEntity<String> checkRateLimit(@RequestParam String userId) {

        boolean allowed = rateLimiterService.allowRequest(userId);
        double remainingTokens = rateLimiterService.getRemainingTokens(userId);

        if (allowed) {
            return ResponseEntity.ok()
                    .header("X-Rate-Limit-Limit", "10")
                    .header("X-Rate-Limit-Remaining", String.valueOf((int) remainingTokens))
                    .body("Request Allowed ✅");
        } else {
            return ResponseEntity.status(429)
                    .header("X-Rate-Limit-Limit", "10")
                    .header("X-Rate-Limit-Remaining", "0")
                    .body("Too Many Requests ❌");
        }
    }

    @GetMapping("/tokens")
    public double getTokens(@RequestParam String userId) {
        return rateLimiterService.getRemainingTokens(userId);
    }

    @PostMapping("/reset")
    public String reset(@RequestParam String userId) {
        rateLimiterService.resetBucket(userId);
        return "Bucket Reset 🔄";
    }
}
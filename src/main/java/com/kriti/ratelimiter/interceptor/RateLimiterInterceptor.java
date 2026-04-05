package com.kriti.ratelimiter.interceptor;

import com.kriti.ratelimiter.service.RateLimiterService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RateLimiterInterceptor implements HandlerInterceptor {

    private final RateLimiterService rateLimiterService;

    public RateLimiterInterceptor(RateLimiterService rateLimiterService) {
        this.rateLimiterService = rateLimiterService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        String userId = request.getParameter("userId");

        if (userId == null) {
            response.setStatus(400);
            response.getWriter().write("Missing userId ❌");
            return false;
        }

        boolean allowed = rateLimiterService.allowRequest(userId);

        if (!allowed) {
            response.setStatus(429);
            response.getWriter().write("Too Many Requests ❌");
            return false;
        }

        return true;
    }
}
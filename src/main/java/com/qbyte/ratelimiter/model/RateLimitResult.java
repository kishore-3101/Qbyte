package com.qbyte.ratelimiter.model;

public record RateLimitResult(
        boolean allowed,
        int remainingRequests,
        String message
) {}
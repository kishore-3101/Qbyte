package com.qbyte.ratelimiter.service;

import com.qbyte.ratelimiter.model.RateLimitResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

@Service
public class RateLimitService {

    private static final int BUCKET_CAPACITY = 5;

    private static final double REFILL_RATE = 1.0;

    private final ConcurrentMap<String, TokenBucket> buckets =
            new ConcurrentHashMap<>();

    public RateLimitResult checkRequest(String clientId) {

        TokenBucket bucket = buckets.computeIfAbsent(
                clientId,
                id -> new TokenBucket(BUCKET_CAPACITY, REFILL_RATE)
        );

        TokenBucket.ConsumptionResult result = bucket.tryConsume();

        if (result.allowed()) {
            return new RateLimitResult(
                    true,
                    result.remainingTokens(),
                    "Request allowed"
            );
        }

        return new RateLimitResult(
                false,
                0,
                "Rate limit exceeded. Please try again later."
        );
    }
}

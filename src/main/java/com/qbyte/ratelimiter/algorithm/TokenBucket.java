
package com.qbyte.ratelimiter.algorithm;

public class TokenBucket {

    private final int capacity;
    private final double refillRate;

    private double availableTokens;
    private long lastRefillTimestamp;

    public TokenBucket(int capacity, double refillRate) {
        this.capacity = capacity;
        this.refillRate = refillRate;

        this.availableTokens = capacity;
        this.lastRefillTimestamp = System.nanoTime();
    }

    public synchronized boolean allowRequest() {

        refillTokens();

        if (availableTokens >= 1) {
            availableTokens--;
            return true;
        }

        return false;
    }

    private void refillTokens() {

        long currentTime = System.nanoTime();

        double elapsedTime =
                (currentTime - lastRefillTimestamp) / 1_000_000_000.0;

        double tokensToAdd = elapsedTime * refillRate;

        availableTokens = Math.min(
                capacity,
                availableTokens + tokensToAdd
        );

        lastRefillTimestamp = currentTime;
    }

    public synchronized double getAvailableTokens() {
        refillTokens();
        return availableTokens;
    }
}

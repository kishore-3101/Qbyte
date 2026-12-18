package com.qbyte.ratelimiter.service;

public class TokenBucket {

    private final int capacity;
    private final double refillRatePerSecond;

    private double availableTokens;
    private long lastRefillTime;

    public TokenBucket(int capacity, double refillRatePerSecond) {
        this.capacity = capacity;
        this.refillRatePerSecond = refillRatePerSecond;

        this.availableTokens = capacity;
        this.lastRefillTime = System.nanoTime();
    }

    public synchronized ConsumptionResult tryConsume() {

        refill();

        if (availableTokens >= 1) {
            availableTokens--;

            return new ConsumptionResult(
                    true,
                    (int) Math.floor(availableTokens)
            );
        }

        return new ConsumptionResult(
                false,
                0
        );
    }

    private void refill() {

        long currentTime = System.nanoTime();

        long elapsedTime = currentTime - lastRefillTime;

        double elapsedSeconds = elapsedTime / 1_000_000_000.0;

        double tokensToAdd = elapsedSeconds * refillRatePerSecond;

        availableTokens = Math.min(
                capacity,
                availableTokens + tokensToAdd
        );

        lastRefillTime = currentTime;
    }

    public record ConsumptionResult(
            boolean allowed,
            int remainingTokens
    ) {}
}

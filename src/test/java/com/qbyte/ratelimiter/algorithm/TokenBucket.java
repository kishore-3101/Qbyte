
package com.qbyte.ratelimiter.algorithm;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TokenBucketTest {

    @Test
    void shouldAllowOnlyFiveRequestsInitially() {

        TokenBucket bucket = new TokenBucket(5, 1);

        for (int i = 1; i <= 5; i++) {
            assertTrue(bucket.allowRequest());
        }

        assertFalse(bucket.allowRequest());
        assertFalse(bucket.allowRequest());
    }
}

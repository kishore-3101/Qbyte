package com.qbyte.ratelimiter.config;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.connection.RedisConnectionFactory;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class RedisConnectionTest {

    @Autowired
    private RedisConnectionFactory connectionFactory;

    @Test
    void shouldConnectToValkey() {
        String response = connectionFactory
                .getConnection()
                .ping();

        assertEquals("PONG", response);
    }
}

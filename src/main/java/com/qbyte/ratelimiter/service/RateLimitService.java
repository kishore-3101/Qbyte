package com.qbyte.ratelimiter.service;

import org.springframework.stereotype.Service;

@Service
public class RateLimitService {

    public String checkRequest() {
        return "Request received successfully!";
    }
}
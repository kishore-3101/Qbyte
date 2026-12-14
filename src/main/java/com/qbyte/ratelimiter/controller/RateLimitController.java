package com.qbyte.ratelimiter.controller;

import com.qbyte.ratelimiter.service.RateLimitService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class RateLimitController {

    private final RateLimitService rateLimitService;

    public RateLimitController(RateLimitService rateLimitService) {
        this.rateLimitService = rateLimitService;
    }

    @GetMapping("/check")
    public String checkRequest() {
        return rateLimitService.checkRequest();
    }
}
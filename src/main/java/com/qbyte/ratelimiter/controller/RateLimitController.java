package com.qbyte.ratelimiter.controller;

import com.qbyte.ratelimiter.model.RateLimitResult;
import com.qbyte.ratelimiter.service.RateLimitService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class RateLimitController {

    private final RateLimitService rateLimitService;

    public RateLimitController(RateLimitService rateLimitService) {
        this.rateLimitService = rateLimitService;
    }

    @GetMapping("/check")
    public ResponseEntity<RateLimitResult> checkRequest(
            @RequestHeader(
                    value = "X-Client-Id",
                    defaultValue = "anonymous"
            ) String clientId
    ) {

        RateLimitResult result =
                rateLimitService.checkRequest(clientId);

        if (!result.allowed()) {
            return ResponseEntity
                    .status(HttpStatus.TOO_MANY_REQUESTS)
                    .body(result);
        }

        return ResponseEntity.ok(result);
    }
}

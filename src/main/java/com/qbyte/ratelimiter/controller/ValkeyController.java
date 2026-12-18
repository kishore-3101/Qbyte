
package com.qbyte.ratelimiter.controller;

import com.qbyte.ratelimiter.service.ValkeyService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/valkey")
public class ValkeyController {

    private final ValkeyService valkeyService;

    public ValkeyController(ValkeyService valkeyService) {
        this.valkeyService = valkeyService;
    }

    @PostMapping("/test")
    public String testConnection() {

        valkeyService.saveValue(
                "qbyte:test",
                "Hello from Qbyte!"
        );

        return valkeyService.getValue("qbyte:test");
    }
}

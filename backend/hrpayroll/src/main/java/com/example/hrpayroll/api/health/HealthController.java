package com.example.hrpayroll.api.health;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hrpayroll.api.health.dto.HealthResponse;
import com.example.hrpayroll.health.HealthService;

@RestController
public class HealthController {

    private final HealthService service;

    public HealthController(HealthService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<HealthResponse> overall() {
        return service.overall();
    }

    @GetMapping("/live")
    public ResponseEntity<HealthResponse> live() {
        return service.liveness();
    }
}

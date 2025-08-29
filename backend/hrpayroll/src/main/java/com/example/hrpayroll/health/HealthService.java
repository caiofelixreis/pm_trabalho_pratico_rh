package com.example.hrpayroll.health;

import org.springframework.http.CacheControl;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.hrpayroll.api.health.dto.HealthResponse;
import com.example.hrpayroll.health.check.HealthCheck;
import com.example.hrpayroll.health.check.LivenessCheck;

@Service
public class HealthService {
    private final HealthCheck liveness = new LivenessCheck();

    public ResponseEntity<HealthResponse> overall() {
        return buildFrom(liveness.check());
    }

    public ResponseEntity<HealthResponse> liveness() {
        return buildFrom(liveness.check());
    }

    private ResponseEntity<HealthResponse> buildFrom(HealthCheck.CheckResult result) {
        String status = result.up() ? "UP" : "DOWN";
        int http = result.up() ? 200 : 503;

        HealthResponse response = new HealthResponse(
                status,
                java.time.Instant.now(),
                java.util.Map.of(liveness.name(), result.detail()));

        return ResponseEntity.status(http)
                .cacheControl(CacheControl.noCache())
                .body(response);
    }
}

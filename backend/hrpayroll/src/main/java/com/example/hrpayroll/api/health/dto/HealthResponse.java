package com.example.hrpayroll.api.health.dto;

import java.time.Instant;
import java.util.Map;

public record HealthResponse(
        String status, // "UP" ou "DOWN"
        Instant timestamp, // quando foi verificado
        Map<String, Object> details // opcional: detalhes por check
) {
}

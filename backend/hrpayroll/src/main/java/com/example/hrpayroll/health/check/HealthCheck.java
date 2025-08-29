package com.example.hrpayroll.health.check;

public interface HealthCheck {
    String name();

    boolean isEssential();

    CheckResult check();

    record CheckResult(boolean up, Object detail) {}
}

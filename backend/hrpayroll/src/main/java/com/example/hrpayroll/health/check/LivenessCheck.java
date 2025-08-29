package com.example.hrpayroll.health.check;

public class LivenessCheck implements HealthCheck {

    @Override
    public String name() {
        return "liveness";
    }

    @Override
    public boolean isEssential() {
        return false;
    }

    @Override
    public CheckResult check() {
        return new CheckResult(true, "alive");
    }
}

package com.framework.config;

import java.util.Arrays;

public enum Environment {

    QA("qa"),
    UAT("uat"),
    STAGE("stage"),
    PROD("prod");

    private final String value;

    Environment(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static Environment from(String environment) {

        if (environment == null || environment.isBlank()) {
            throw new IllegalArgumentException("Environment cannot be null or empty.");
        }

        return Arrays.stream(values())
                .filter(env -> env.value.equalsIgnoreCase(environment.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Unsupported environment: " + environment));
    }

    @Override
    public String toString() {
        return value;
    }
}
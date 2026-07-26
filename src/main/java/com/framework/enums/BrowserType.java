package com.framework.enums;

import java.util.Arrays;

public enum BrowserType {

    CHROME("chrome"),
    FIREFOX("firefox"),
    EDGE("edge");

    private final String value;

    BrowserType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static BrowserType from(String browser) {

        if (browser == null || browser.isBlank()) {
            throw new IllegalArgumentException("Browser cannot be null or empty.");
        }

        return Arrays.stream(values())
                .filter(type -> type.value.equalsIgnoreCase(browser.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unsupported browser: " + browser +
                                        ". Supported browsers: " + Arrays.toString(values())
                        ));
    }

    @Override
    public String toString() {
        return value;
    }
}
package com.framework.enums;

import java.util.Arrays;

public enum ExecutionType {

    LOCAL("local"),
    GRID("grid"),
    BROWSERSTACK("browserstack"),
    LAMBDATEST("lambdatest");

    private final String value;

    ExecutionType(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static ExecutionType from(String executionType) {

        if (executionType == null || executionType.isBlank()) {
            throw new IllegalArgumentException("Execution type cannot be null or empty.");
        }

        return Arrays.stream(values())
                .filter(type -> type.value.equalsIgnoreCase(executionType.trim()))
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Unsupported execution type: "
                                        + executionType
                                        + ". Supported types: "
                                        + Arrays.toString(values())
                        ));
    }

    @Override
    public String toString() {
        return value;
    }
}
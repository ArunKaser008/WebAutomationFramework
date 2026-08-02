package com.framework.execution;

public enum ExecutionType {

    LOCAL,

    REMOTE,

    GRID,

    BROWSERSTACK,

    LAMBDATEST;

    public static ExecutionType from(String execution) {

        return valueOf(execution.trim().toUpperCase());
    }
}
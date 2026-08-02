package com.framework.reporting;

public final class ExecutionTimer {

    private static final ThreadLocal<Long> START =
            new ThreadLocal<>();

    private ExecutionTimer() {
    }

    public static void start() {

        START.set(System.currentTimeMillis());
    }

    public static long stop() {

        long duration =
                System.currentTimeMillis() - START.get();

        START.remove();

        return duration;
    }
}
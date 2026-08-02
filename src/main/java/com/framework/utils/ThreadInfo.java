package com.framework.utils;

public final class ThreadInfo {

    private ThreadInfo() {
    }

    public static long id() {
        return Thread.currentThread().threadId();
    }

    public static String name() {
        return Thread.currentThread().getName();
    }

    public static String info() {

        return "[Thread-" +
                id() +
                "] " +
                name();
    }
}
package com.framework.execution;

public enum BrowserType {

    CHROME,

    EDGE,

    FIREFOX;

    public static BrowserType from(String browser) {

        return valueOf(browser.trim().toUpperCase());
    }
}
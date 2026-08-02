package com.framework.reporting;

import com.aventstack.extentreports.Status;

public final class ReportLogger {

    private ReportLogger() {
    }

    public static void info(String message) {

        ExtentTestManager
                .getTest()
                .log(Status.INFO, message);
    }

    public static void pass(String message) {

        ExtentTestManager
                .getTest()
                .log(Status.PASS, message);
    }

    public static void fail(String message) {

        ExtentTestManager
                .getTest()
                .log(Status.FAIL, message);
    }

    public static void skip(String message) {

        ExtentTestManager
                .getTest()
                .log(Status.SKIP, message);
    }

    public static void warning(String message) {

        ExtentTestManager
                .getTest()
                .log(Status.WARNING, message);
    }

    public static void pass(String title, String details) {

        ExtentTestManager
                .getTest()
                .pass("<b>" + title + "</b><br>" + details);
    }

    public static void fail(String title, String details) {

        ExtentTestManager
                .getTest()
                .fail("<b>" + title + "</b><br>" + details);
    }

    public static void info(String title, String details) {

        ExtentTestManager
                .getTest()
                .info("<b>" + title + "</b><br>" + details);
    }
}
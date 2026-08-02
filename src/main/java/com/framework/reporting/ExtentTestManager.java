package com.framework.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public final class ExtentTestManager {

    private static final ThreadLocal<ExtentTest> TEST =
            new ThreadLocal<>();

    private ExtentTestManager() {
    }

    public static ExtentTest createTest(String testName) {

        ExtentReports report =
                ExtentReportManager.getInstance();

        ExtentTest test =
                report.createTest(testName);

        TEST.set(test);

        return test;
    }

    public static ExtentTest getTest() {

        return TEST.get();
    }

    public static void removeTest() {

        TEST.remove();
    }
}
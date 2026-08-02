package com.framework.reporting;

import com.aventstack.extentreports.MediaEntityBuilder;

public final class ReportService {

    private ReportService() {
    }

    public static void info(String message) {

        ReportLogger.info(message);
    }

    public static void pass(String message) {

        ReportLogger.pass(message);
    }

    public static void fail(String message) {

        ReportLogger.fail(message);
    }

    public static void warning(String message) {

        ReportLogger.warning(message);
    }

    public static void attachScreenshot(String screenshotPath) {

        try {

            ExtentTestManager.getTest().pass(
                    MediaEntityBuilder
                            .createScreenCaptureFromPath(screenshotPath)
                            .build()
            );

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public static void failWithScreenshot(
            String message,
            String screenshotPath) {

        try {

            ExtentTestManager.getTest().fail(
                    message,
                    MediaEntityBuilder
                            .createScreenCaptureFromPath(screenshotPath)
                            .build()
            );

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }
}
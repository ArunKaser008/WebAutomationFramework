package com.framework.reporting;

public final class ReportPath {

    private ReportPath() {
    }

    public static final String REPORT_FOLDER =
            "test-output/";

    public static final String EXTENT_FOLDER =
            REPORT_FOLDER + "extent/";

    public static final String SCREENSHOT_FOLDER =
            REPORT_FOLDER + "screenshots/";

    public static final String ALLURE_RESULTS =
            "allure-results/";
}
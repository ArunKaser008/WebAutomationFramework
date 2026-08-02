package com.framework.reporting;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public final class ExtentReportManager {

    private static ExtentReports extentReports;

    private ExtentReportManager() {
    }

    public static synchronized ExtentReports getInstance() {

        if (extentReports == null) {

            ExtentSparkReporter sparkReporter =
                    new ExtentSparkReporter(
                            ReportPath.EXTENT_FOLDER + "ExtentReport.html"
                    );

            sparkReporter.config().setReportName(
                    ReportConstants.REPORT_NAME
            );

            sparkReporter.config().setDocumentTitle(
                    ReportConstants.DOCUMENT_TITLE
            );

            extentReports = new ExtentReports();

            extentReports.attachReporter(sparkReporter);

            extentReports.setSystemInfo(
                    "Framework",
                    "Enterprise Selenium Framework"
            );

            extentReports.setSystemInfo(
                    "Java",
                    System.getProperty("java.version")
            );

            extentReports.setSystemInfo(
                    "OS",
                    System.getProperty("os.name")
            );

            extentReports.setSystemInfo(
                    "Tester",
                    ReportConstants.TESTER
            );

            extentReports.setSystemInfo(
                    "Environment",
                    com.framework.context.FrameworkContext
                            .config()
                            .environment()
            );

            extentReports.setSystemInfo(
                    "Browser",
                    com.framework.context.FrameworkContext
                            .config()
                            .browser()
            );
        }

        return extentReports;
    }

    public static synchronized void flush() {

        if (extentReports != null) {
            extentReports.flush();
        }
    }
}
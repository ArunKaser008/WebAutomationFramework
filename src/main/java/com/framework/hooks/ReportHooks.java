package com.framework.hooks;

import com.framework.reporting.*;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class ReportHooks {

    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {
        ExecutionTimer.start();

        ExtentTestManager.createTest(
                scenario.getName()
        );

        EnvironmentWriter.generate();

        ReportLogger.info(
                "Scenario Started : " + scenario.getName()
        );
    }

    @After(order = 100)
    public void afterScenario(Scenario scenario) {

        if (scenario.isFailed()) {

            String screenshot =
                    ScreenshotManager.capture(
                            scenario.getName().replace(" ", "_")
                    );

            ExtentTestManager
                    .getTest()
                    .addScreenCaptureFromPath(screenshot);

            ReportLogger.fail(
                    "Scenario Failed"
            );

        } else {

            ReportLogger.pass(
                    "Scenario Passed"
            );
        }

        long executionTime =
                ExecutionTimer.stop();

        ReportService.info(
                "Execution Time : "
                        + executionTime
                        + " ms");

        ExtentReportManager.flush();

        ExtentTestManager.removeTest();
    }
}
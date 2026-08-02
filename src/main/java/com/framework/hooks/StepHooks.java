package com.framework.hooks;

import com.framework.reporting.ReportService;
import com.framework.reporting.ScreenshotManager;
import io.cucumber.java.AfterStep;
import io.cucumber.java.BeforeStep;
import io.cucumber.java.Scenario;

public class StepHooks {

    @BeforeStep
    public void beforeStep(Scenario scenario) {

        ReportService.info(
                "Executing Step : "
                        + scenario.getName()
        );
    }

    @AfterStep
    public void afterStep(Scenario scenario) {

        if (scenario.isFailed()) {

            String screenshot =
                    ScreenshotManager.capture(
                            "FAILED_STEP"
                    );

            ReportService.failWithScreenshot(
                    "Step Failed",
                    screenshot
            );

        } else {

            ReportService.pass(
                    "Step Passed"
            );
        }
    }
}
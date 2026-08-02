package com.framework.rerun;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "@target/failedrerun.txt",
        glue = "com.framework",
        plugin = {
                "pretty",
                "summary"
        },
        monochrome = true
)
public class RerunFailedScenariosRunner extends AbstractTestNGCucumberTests {
}
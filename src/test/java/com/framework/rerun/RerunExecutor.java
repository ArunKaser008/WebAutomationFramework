package com.framework.rerun;

import org.testng.TestNG;

import java.util.Collections;

public final class RerunExecutor {

    private RerunExecutor() {
    }

    public static void execute() {

        if (!RerunManager.hasFailedScenarios()) {
            return;
        }

        TestNG testNG = new TestNG();

        testNG.setTestClasses(new Class[]{
                RerunFailedScenariosRunner.class
        });

        testNG.run();
    }
}
package com.framework;

import com.framework.context.FrameworkContext;
import com.framework.driver.DriverManager;
import com.framework.logging.LoggerManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

public class DriverTest {

    @Test
    public void verifyBrowserLaunch() {

        DriverManager.initDriver();

        System.out.println("Environment : " + FrameworkContext.environment());
        System.out.println("Base URL : " + FrameworkContext.config().baseUrl());
        System.out.println("Browser : " + FrameworkContext.config().browser());

        System.out.println("--------------------------------");

        System.out.println("Environment : " + FrameworkContext.environment());

        System.out.println("Framework   : " + FrameworkContext.config().frameworkName());

        System.out.println("Browser     : " + FrameworkContext.config().browser());

        System.out.println("Base URL    : " + FrameworkContext.config().baseUrl());

        System.out.println("Execution   : " + FrameworkContext.config().executionType());

        System.out.println("--------------------------------");

        DriverManager.navigateTo(
                FrameworkContext.config().baseUrl()
        );

        System.out.println("Title : " + DriverManager.getTitle());

        System.out.println("URL : " + DriverManager.getCurrentUrl());

        DriverManager.quitDriver();
    }

    private static final Logger log =
            LoggerManager.getLogger(DriverTest.class);

    @Test
    public void verifyLogging() {

        log.info("Framework logging initialized.");

        log.debug("Debug message.");

        log.warn("Warning message.");

        log.error("Error message.");

        log.info("Logging validation completed.");
    }
}
package com.framework.hooks;

import com.framework.context.FrameworkContext;
import com.framework.driver.DriverManager;
import com.framework.logging.LoggerManager;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.apache.logging.log4j.Logger;

public class Hooks {

    private static final Logger log =
            LoggerManager.getLogger(Hooks.class);

    @Before(order = 0)
    public void beforeScenario(Scenario scenario) {

        log.info("====================================================");
        log.info(  "Starting Scenario : "
                + scenario.getName()
                + " "
                + com.framework.utils.ThreadInfo.info());


        DriverManager.initDriver();

        DriverManager.setImplicitWait(
                FrameworkContext.config().implicitWait()
        );

        DriverManager.navigateTo(
                FrameworkContext.config().baseUrl()
        );

        log.info("Application URL : {}",
                FrameworkContext.config().baseUrl());
    }

    @After(order = 0)
    public void afterScenario(Scenario scenario) {

        log.info("Scenario Status : {}", scenario.getStatus());

        DriverManager.quitDriver();

        log.info("Browser Closed");
        log.info( "Finished Scenario : "
                + scenario.getName()
                + " "
                + com.framework.utils.ThreadInfo.info());
        log.info("====================================================");
    }
}
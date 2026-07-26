package com.framework.config;

import org.aeonbits.owner.Config;

/**
 * Framework configuration contract.
 *
 * This interface maps configuration keys from the property files
 * to strongly typed Java methods using the Owner library.
 */
@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "classpath:application.properties",
        "classpath:${environment}.properties"
})
public interface FrameworkConfig extends Config {

    /*---------------------------------------------------------
     * Framework
     *---------------------------------------------------------*/

    @Key("framework.name")
    String frameworkName();

    @Key("framework.version")
    String frameworkVersion();

    /*---------------------------------------------------------
     * Environment
     *---------------------------------------------------------*/

    @Key("environment")
    @DefaultValue("qa")
    String environment();

    /*---------------------------------------------------------
     * Browser
     *---------------------------------------------------------*/

    @Key("browser")
    @DefaultValue("chrome")
    String browser();

    @Key("headless")
    @DefaultValue("false")
    boolean headless();

    @Key("incognito")
    @DefaultValue("false")
    boolean incognito();

    @Key("guest.mode")
    @DefaultValue("false")
    boolean guestMode();

    /*---------------------------------------------------------
     * Execution
     *---------------------------------------------------------*/

    @Key("execution.type")
    @DefaultValue("local")
    String executionType();

    @Key("parallel.enabled")
    @DefaultValue("false")
    boolean parallelExecution();

    @Key("thread.count")
    @DefaultValue("1")
    int threadCount();

    /*---------------------------------------------------------
     * Timeouts
     *---------------------------------------------------------*/

    @Key("implicit.wait")
    @DefaultValue("5")
    int implicitWait();

    @Key("explicit.wait")
    @DefaultValue("20")
    int explicitWait();

    @Key("page.load.timeout")
    @DefaultValue("60")
    int pageLoadTimeout();

    @Key("script.timeout")
    @DefaultValue("30")
    int scriptTimeout();

    /*---------------------------------------------------------
     * Screenshot & Reports
     *---------------------------------------------------------*/

    @Key("screenshot.on.failure")
    @DefaultValue("true")
    boolean screenshotOnFailure();

    @Key("screenshot.on.pass")
    @DefaultValue("false")
    boolean screenshotOnPass();

    @Key("report.extent")
    @DefaultValue("true")
    boolean extentReportEnabled();

    @Key("report.allure")
    @DefaultValue("true")
    boolean allureReportEnabled();

    /*---------------------------------------------------------
     * Retry
     *---------------------------------------------------------*/

    @Key("retry.count")
    @DefaultValue("1")
    int retryCount();

    /*---------------------------------------------------------
     * Grid
     *---------------------------------------------------------*/

    @Key("grid.url")
    String gridUrl();

    /*---------------------------------------------------------
     * BrowserStack
     *---------------------------------------------------------*/

    @Key("browserstack.username")
    String browserStackUsername();

    @Key("browserstack.accesskey")
    String browserStackAccessKey();

    /*---------------------------------------------------------
     * LambdaTest
     *---------------------------------------------------------*/

    @Key("lambdatest.username")
    String lambdaTestUsername();

    @Key("lambdatest.accesskey")
    String lambdaTestAccessKey();

    /*---------------------------------------------------------
     * Environment Specific
     *---------------------------------------------------------*/

    @Key("base.url")
    String baseUrl();

    @Key("username")
    String username();

    @Key("password")
    String password();

    @Key("api.base.url")
    String apiBaseUrl();

    @Key("database.url")
    String databaseUrl();

    @Key("database.username")
    String databaseUsername();

    @Key("database.password")
    String databasePassword();
}
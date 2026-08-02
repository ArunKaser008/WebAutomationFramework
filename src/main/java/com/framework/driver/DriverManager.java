package com.framework.driver;

import com.framework.factory.DriverFactory;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

@Slf4j
public final class DriverManager {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverManager() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Initializes a new WebDriver instance for the current thread.
     */
    public static void initDriver() {

        if (DRIVER.get() == null) {

            WebDriver driver = DriverFactory.createDriver();

            driver.manage().window().maximize();

            driver.manage().deleteAllCookies();

            DRIVER.set(driver);
        }
    }

    /**
     * Returns the current thread's WebDriver instance.
     *
     * @return WebDriver
     */
    public static WebDriver getDriver() {

        WebDriver driver = DRIVER.get();

        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. Call DriverManager.initDriver() first."
            );
        }

        return driver;
    }

    /**
     * Opens the specified URL.
     *
     * @param url Application URL
     */
    public static void navigateTo(String url) {
        getDriver().get(url);
    }

    /**
     * Returns current page title.
     *
     * @return page title
     */
    public static String getTitle() {
        return getDriver().getTitle();
    }

    /**
     * Returns current URL.
     *
     * @return current URL
     */
    public static String getCurrentUrl() {
        return getDriver().getCurrentUrl();
    }

    /**
     * Clears cookies.
     */
    public static void clearCookies() {
        getDriver().manage().deleteAllCookies();
    }

    /**
     * Sets implicit wait.
     *
     * @param seconds timeout in seconds
     */
    public static void setImplicitWait(int seconds) {
        getDriver().manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(seconds));
    }

    /**
     * Closes the current browser.
     */
    public static void closeBrowser() {
        getDriver().close();
    }

    /**
     * Quits browser and removes ThreadLocal reference.
     */
    public static void quitDriver() {
        log.info(
                "Driver Quit : "
                        + Thread.currentThread().threadId()
        );
        WebDriver driver = DRIVER.get();

        if (driver != null) {

            try {
                driver.quit();
            } finally {
                DRIVER.remove();
            }
        }
    }

    /**
     * Returns true if driver is initialized.
     *
     * @return boolean
     */
    public static boolean isDriverInitialized() {
        return DRIVER.get() != null;
    }
}
package com.framework.waits;

import com.framework.context.FrameworkContext;
import com.framework.driver.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public final class WaitManager {

    private WaitManager() {
        throw new IllegalStateException("Utility class");
    }

    private static WebDriver driver() {
        return DriverManager.getDriver();
    }

    public static WebDriverWait explicitWait() {

        return new WebDriverWait(
                driver(),
                Duration.ofSeconds(
                        FrameworkContext.config().explicitWait()
                )
        );
    }

    public static WebDriverWait explicitWait(long seconds) {

        return new WebDriverWait(
                driver(),
                Duration.ofSeconds(seconds)
        );
    }

    public static FluentWait<WebDriver> fluentWait(
            long timeout,
            long polling) {

        return new FluentWait<>(driver())
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(polling))
                .ignoring(Exception.class);
    }

    public static WebElement waitForVisible(By locator) {

        return explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public static WebElement waitForClickable(By locator) {

        return explicitWait()
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static WebElement waitForPresence(By locator) {

        return explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public static boolean waitForInvisible(By locator) {

        return explicitWait()
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public static boolean waitForText(
            By locator,
            String text) {

        return explicitWait()
                .until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public static boolean waitForAttribute(
            By locator,
            String attribute,
            String value) {

        return explicitWait()
                .until(ExpectedConditions.attributeContains(locator, attribute, value));
    }

    public static boolean waitForTitle(String title) {

        return explicitWait()
                .until(ExpectedConditions.titleContains(title));
    }

    public static boolean waitForUrl(String url) {

        return explicitWait()
                .until(ExpectedConditions.urlContains(url));
    }

    public static void waitForPageLoad() {

        explicitWait().until(driver ->

                ((JavascriptExecutor) driver)
                        .executeScript("return document.readyState")
                        .equals("complete"));
    }
}
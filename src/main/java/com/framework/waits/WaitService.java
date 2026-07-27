package com.framework.waits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class WaitService {

    public WebElement untilVisible(By locator) {

        return WaitManager
                .explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement untilClickable(By locator) {

        return WaitManager
                .explicitWait()
                .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public WebElement untilPresent(By locator) {

        return WaitManager
                .explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public boolean untilInvisible(By locator) {

        return WaitManager
                .explicitWait()
                .until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    public boolean untilTextPresent(By locator, String text) {

        return WaitManager
                .explicitWait()
                .until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    public boolean untilAttributeContains(
            By locator,
            String attribute,
            String value) {

        return WaitManager
                .explicitWait()
                .until(ExpectedConditions.attributeContains(locator, attribute, value));
    }

    public boolean untilTitleContains(String title) {

        return WaitManager
                .explicitWait()
                .until(ExpectedConditions.titleContains(title));
    }

    public boolean untilUrlContains(String url) {

        return WaitManager
                .explicitWait()
                .until(ExpectedConditions.urlContains(url));
    }
}
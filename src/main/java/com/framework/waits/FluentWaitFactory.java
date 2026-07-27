package com.framework.waits;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;

public final class FluentWaitFactory {

    private FluentWaitFactory() {
    }

    public static FluentWait<WebDriver> defaultWait() {

        return WaitManager.fluentWait(30, 500);
    }

    public static FluentWait<WebDriver> customWait(
            long timeout,
            long polling) {

        return WaitManager.fluentWait(timeout, polling);
    }
}
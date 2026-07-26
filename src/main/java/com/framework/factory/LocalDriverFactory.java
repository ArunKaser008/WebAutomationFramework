package com.framework.factory;

import com.framework.browser.BrowserOptionsFactory;
import com.framework.enums.BrowserType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public final class LocalDriverFactory {

    private LocalDriverFactory() {
        throw new IllegalStateException("Utility class");
    }

    public static WebDriver createDriver(BrowserType browserType) {

        return switch (browserType) {

            case CHROME ->
                    new ChromeDriver(
                            BrowserOptionsFactory.getChromeOptions());

            case FIREFOX ->
                    new FirefoxDriver(
                            BrowserOptionsFactory.getFirefoxOptions());

            case EDGE ->
                    new EdgeDriver(
                            BrowserOptionsFactory.getEdgeOptions());
        };
    }
}
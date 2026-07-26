package com.framework.factory;

import com.framework.browser.BrowserOptionsFactory;
import com.framework.context.FrameworkContext;
import com.framework.enums.BrowserType;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import java.net.MalformedURLException;
import java.net.URL;

public final class RemoteDriverFactory {

    private RemoteDriverFactory() {
        throw new IllegalStateException("Utility class");
    }

    public static WebDriver createDriver(BrowserType browserType) {

        try {

            MutableCapabilities capabilities = switch (browserType) {

                case CHROME ->
                        BrowserOptionsFactory.getChromeOptions();

                case FIREFOX ->
                        BrowserOptionsFactory.getFirefoxOptions();

                case EDGE ->
                        BrowserOptionsFactory.getEdgeOptions();
            };

            return new RemoteWebDriver(
                    new URL(FrameworkContext.config().gridUrl()),
                    capabilities
            );

        } catch (MalformedURLException e) {

            throw new RuntimeException(
                    "Invalid Selenium Grid URL : "
                            + FrameworkContext.config().gridUrl(),
                    e
            );
        }
    }
}
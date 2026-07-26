package com.framework.browser;

import com.framework.context.FrameworkContext;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.util.ArrayList;
import java.util.List;

public final class BrowserOptionsFactory {

    private BrowserOptionsFactory() {
        throw new IllegalStateException("Utility class");
    }

    public static ChromeOptions getChromeOptions() {

        ChromeOptions options = new ChromeOptions();

        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        options.addArguments(getCommonArguments());

        if (FrameworkContext.config().headless()) {
            options.addArguments("--headless=new");
        }

        if (FrameworkContext.config().incognito()) {
            options.addArguments("--incognito");
        }

        if (FrameworkContext.config().guestMode()) {
            options.addArguments("--guest");
        }

        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");
        options.addArguments("--start-maximized");

        return options;
    }

    public static FirefoxOptions getFirefoxOptions() {

        FirefoxOptions options = new FirefoxOptions();

        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);

        if (FrameworkContext.config().headless()) {
            options.addArguments("-headless");
        }

        return options;
    }

    public static EdgeOptions getEdgeOptions() {

        EdgeOptions options = new EdgeOptions();

        options.setPageLoadStrategy(PageLoadStrategy.NORMAL);
        options.addArguments(getCommonArguments());

        if (FrameworkContext.config().headless()) {
            options.addArguments("--headless=new");
        }

        if (FrameworkContext.config().incognito()) {
            options.addArguments("--inprivate");
        }

        options.addArguments("--start-maximized");

        return options;
    }

    private static List<String> getCommonArguments() {

        List<String> arguments = new ArrayList<>();

        arguments.add("--disable-notifications");
        arguments.add("--disable-popup-blocking");
        arguments.add("--disable-extensions");
        arguments.add("--disable-gpu");
        arguments.add("--disable-infobars");

        return arguments;
    }
}
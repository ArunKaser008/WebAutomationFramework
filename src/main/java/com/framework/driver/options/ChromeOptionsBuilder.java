package com.framework.driver.options;

import com.framework.execution.ExecutionRequest;
import org.openqa.selenium.chrome.ChromeOptions;

public final class ChromeOptionsBuilder {

    private ChromeOptionsBuilder() {
    }

    public static ChromeOptions build(
            ExecutionRequest request) {

        ChromeOptions options = new ChromeOptions();

        if (request.headless()) {
            options.addArguments("--headless=new");
        }

        if (request.incognito()) {
            options.addArguments("--incognito");
        }

        if (request.guestMode()) {
            options.addArguments("--guest");
        }

        options.addArguments("--start-maximized");

        return options;
    }
}
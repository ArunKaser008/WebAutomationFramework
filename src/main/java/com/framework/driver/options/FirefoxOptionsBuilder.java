package com.framework.driver.options;

import com.framework.execution.ExecutionRequest;
import org.openqa.selenium.firefox.FirefoxOptions;

public final class FirefoxOptionsBuilder {

    private FirefoxOptionsBuilder() {
    }

    public static FirefoxOptions build(
            ExecutionRequest request) {

        FirefoxOptions options = new FirefoxOptions();

        if (request.headless()) {
            options.addArguments("-headless");
        }

        options.addArguments("--width=1920");
        options.addArguments("--height=1080");

        return options;
    }
}
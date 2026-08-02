package com.framework.factory;

import com.framework.context.FrameworkContext;
import com.framework.enums.BrowserType;
import com.framework.enums.ExecutionType;
import lombok.extern.slf4j.Slf4j;
import org.openqa.selenium.WebDriver;

@Slf4j
public final class DriverFactory {

    private DriverFactory() {
        throw new IllegalStateException("Utility class");
    }

    public static WebDriver createDriver() {

        log.info(
                "Driver Created : "
                        + Thread.currentThread().threadId()
        );
        BrowserType browserType =
                BrowserType.from(FrameworkContext.config().browser());

        ExecutionType executionType =
                ExecutionType.from(FrameworkContext.config().executionType());

        return switch (executionType) {

            case LOCAL ->
                    LocalDriverFactory.createDriver(browserType);

            case GRID,
                 BROWSERSTACK,
                 LAMBDATEST ->
                    RemoteDriverFactory.createDriver(browserType);
        };
    }
}
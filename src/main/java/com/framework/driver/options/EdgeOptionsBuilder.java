package com.framework.driver.options;

import com.framework.execution.ExecutionRequest;
import org.openqa.selenium.edge.EdgeOptions;

public final class EdgeOptionsBuilder {

    private EdgeOptionsBuilder() {
    }

    public static EdgeOptions build(
            ExecutionRequest request) {

        EdgeOptions options = new EdgeOptions();

        if (request.headless()) {
            options.addArguments("--headless=new");
        }

        if (request.incognito()) {
            options.addArguments("--inprivate");
        }

        options.addArguments("--start-maximized");

        return options;
    }
}
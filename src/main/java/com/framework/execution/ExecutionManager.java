package com.framework.execution;

import com.framework.context.FrameworkContext;
import com.framework.config.FrameworkConfig;

public final class ExecutionManager {

    private ExecutionManager() {
    }

    public static ExecutionRequest getExecutionRequest() {

        FrameworkConfig config =
                FrameworkContext.config();

        return new ExecutionRequest(

                BrowserType.from(
                        config.browser()
                ),

                ExecutionType.from(
                        config.executionType()
                ),

                config.headless(),

                config.incognito(),

                config.guestMode()
        );
    }
}
package com.framework.javascript;

import com.framework.driver.DriverManager;
import org.openqa.selenium.JavascriptExecutor;

public final class JavaScriptExecutorFactory {

    private JavaScriptExecutorFactory() {
        throw new IllegalStateException("Utility class");
    }

    public static JavascriptExecutor getExecutor() {
        return (JavascriptExecutor) DriverManager.getDriver();
    }
}
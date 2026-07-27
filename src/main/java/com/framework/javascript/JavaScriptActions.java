package com.framework.javascript;

import com.framework.driver.DriverManager;
import com.framework.logging.LoggerManager;
import com.framework.waits.WaitManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

public final class JavaScriptActions {

    private static final Logger log =
            LoggerManager.getLogger(JavaScriptActions.class);

    private JavaScriptActions() {
        throw new IllegalStateException("Utility class");
    }

    private static JavascriptExecutor js() {
        return (JavascriptExecutor) DriverManager.getDriver();
    }

    public static Object execute(String script, Object... args) {
        return js().executeScript(script, args);
    }

    public static void click(WebElement element) {

        WaitManager.waitForPageLoad();

        log.info("Performing JavaScript click.");

        execute(ScriptConstants.CLICK, element);
    }

    public static void scrollIntoView(WebElement element) {

        log.info("Scrolling element into view.");

        execute(ScriptConstants.SCROLL_TO_ELEMENT, element);
    }

    public static void scrollToTop() {

        log.info("Scrolling to top.");

        execute(ScriptConstants.SCROLL_TOP);
    }

    public static void scrollToBottom() {

        log.info("Scrolling to bottom.");

        execute(ScriptConstants.SCROLL_BOTTOM);
    }

    public static void setValue(WebElement element, String value) {

        log.info("Setting value using JavaScript.");

        execute(ScriptConstants.SET_VALUE, element, value);
    }

    public static String getInnerText(WebElement element) {

        return String.valueOf(
                execute(ScriptConstants.GET_INNER_TEXT, element)
        );
    }

    public static String getTextContent(WebElement element) {

        return String.valueOf(
                execute(ScriptConstants.GET_TEXT_CONTENT, element)
        );
    }

    public static void highlight(WebElement element) {

        execute(ScriptConstants.HIGHLIGHT, element);
    }

    public static void removeHighlight(WebElement element) {

        execute(ScriptConstants.REMOVE_HIGHLIGHT, element);
    }

    public static boolean isPageLoaded() {

        return "complete".equals(
                execute(ScriptConstants.PAGE_READY)
        );
    }

    public static void waitForPageReady() {

        WaitManager.waitForPageLoad();
    }
}
package com.framework.actions;

import com.framework.driver.DriverManager;
import com.framework.logging.LoggerManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public final class ActionManager {

    private static final Logger log =
            LoggerManager.getLogger(ActionManager.class);

    private ActionManager() {
        throw new IllegalStateException("Utility class");
    }

    private static Actions actions() {
        return new Actions(DriverManager.getDriver());
    }

    public static void moveToElement(WebElement element) {

        log.info("Hovering over element.");

        actions()
                .moveToElement(element)
                .perform();
    }

    public static void click(WebElement element) {

        log.info("Actions Click.");

        actions()
                .click(element)
                .perform();
    }

    public static void doubleClick(WebElement element) {

        log.info("Double Click.");

        actions()
                .doubleClick(element)
                .perform();
    }

    public static void rightClick(WebElement element) {

        log.info("Right Click.");

        actions()
                .contextClick(element)
                .perform();
    }

    public static void dragAndDrop(
            WebElement source,
            WebElement target) {

        log.info("Drag and Drop.");

        actions()
                .dragAndDrop(source, target)
                .perform();
    }

    public static void clickAndHold(WebElement element) {

        actions()
                .clickAndHold(element)
                .perform();
    }

    public static void release(WebElement element) {

        actions()
                .release(element)
                .perform();
    }

    public static void sendKeys(Keys keys) {

        actions()
                .sendKeys(keys)
                .perform();
    }

    public static void keyDown(Keys key) {

        actions()
                .keyDown(key)
                .perform();
    }

    public static void keyUp(Keys key) {

        actions()
                .keyUp(key)
                .perform();
    }

    public static void dragByOffset(
            WebElement element,
            int x,
            int y) {

        actions()
                .dragAndDropBy(element, x, y)
                .perform();
    }

    public static void moveByOffset(
            int x,
            int y) {

        actions()
                .moveByOffset(x, y)
                .perform();
    }

    public static void scrollToElement(WebElement element) {

        actions()
                .scrollToElement(element)
                .perform();
    }

    public static void scrollByAmount(
            int x,
            int y) {

        actions()
                .scrollByAmount(x, y)
                .perform();
    }

    public static void build() {
        actions().build().perform();
    }
}
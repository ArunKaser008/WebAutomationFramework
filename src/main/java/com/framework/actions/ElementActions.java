package com.framework.actions;

import com.framework.driver.DriverManager;
import com.framework.javascript.JavaScriptActions;
import com.framework.logging.LoggerManager;
import com.framework.waits.WaitManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

public class ElementActions {

    private static final Logger log =
            LoggerManager.getLogger(ElementActions.class);

    private final WebDriver driver;

    public ElementActions() {
        this.driver = DriverManager.getDriver();
    }

    public void click(By locator) {

        WebElement element = WaitManager.waitForClickable(locator);

        try {

            log.info("Clicking element : {}", locator);

            element.click();

        } catch (Exception ex) {

            log.warn("Normal click failed. Falling back to JavaScript click.");

            JavaScriptActions.click(element);
        }
    }

    public void type(By locator, String value) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        log.info("Typing '{}' into {}", value, locator);

        element.clear();
        element.sendKeys(value);
    }

    public String getText(By locator) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        String text = element.getText();

        log.info("Reading text from {} : {}", locator, text);

        return text;
    }

    public String getAttribute(By locator, String attribute) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        String value = element.getAttribute(attribute);

        log.info("Attribute '{}' of {} : {}", attribute, locator, value);

        return value;
    }

    public boolean isDisplayed(By locator) {

        try {

            return WaitManager.explicitWait()
                    .until(ExpectedConditions.visibilityOfElementLocated(locator))
                    .isDisplayed();

        } catch (TimeoutException ex) {

            log.warn("Element not displayed : {}", locator);

            return false;
        }
    }

    public boolean isEnabled(By locator) {

        try {

            return WaitManager.explicitWait()
                    .until(ExpectedConditions.visibilityOfElementLocated(locator))
                    .isEnabled();

        } catch (TimeoutException ex) {

            log.warn("Element not enabled : {}", locator);

            return false;
        }
    }

    public void clear(By locator) {

        WaitManager.explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator))
                .clear();
    }

    public void submit(By locator) {

        WaitManager.explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator))
                .submit();
    }

    public void navigateTo(String url) {

        log.info("Navigating to {}", url);

        driver.get(url);
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public WebElement find(By locator) {

        return WaitManager.explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void enterText(By locator, String text) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        log.info("Entering text '{}' into {}", text, locator);

        element.clear();
        element.sendKeys(text);
    }

    public void appendText(By locator, String text) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        log.info("Appending text '{}' into {}", text, locator);

        element.sendKeys(text);
    }

    public String getValue(By locator) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.visibilityOfElementLocated(locator));

        return element.getAttribute("value");
    }

    public void selectByValue(By locator, String value) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));

        log.info("Selecting option with value '{}' from {}", value, locator);

        Select select = new Select(element);
        select.selectByValue(value);
    }

    public void selectByText(By locator, String text) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));

        log.info("Selecting option with text '{}' from {}", text, locator);

        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    public void selectByIndex(By locator, int index) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));

        log.info("Selecting option at index {} from {}", index, locator);

        Select select = new Select(element);
        select.selectByIndex(index);
    }

    public String getSelectedText(By locator) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));

        Select select = new Select(element);
        String selectedText = select.getFirstSelectedOption().getText();

        log.info("Selected text from {} : {}", locator, selectedText);

        return selectedText;
    }

    public String getSelectedValue(By locator) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));

        Select select = new Select(element);
        String selectedValue = select.getFirstSelectedOption().getAttribute("value");

        log.info("Selected value from {} : {}", locator, selectedValue);

        return selectedValue;
    }

    public int getOptionsCount(By locator) {

        WebElement element = WaitManager.explicitWait()
                .until(ExpectedConditions.presenceOfElementLocated(locator));

        Select select = new Select(element);
        int count = select.getOptions().size();

        log.info("Options count for {} : {}", locator, count);

        return count;
    }

    public void scrollIntoView(By locator) {

        JavaScriptActions.scrollIntoView(
                WaitManager.waitForVisible(locator)
        );
    }

    public void highlight(By locator) {

        JavaScriptActions.highlight(
                WaitManager.waitForVisible(locator)
        );
    }

    public void removeHighlight(By locator) {

        JavaScriptActions.removeHighlight(
                WaitManager.waitForVisible(locator)
        );
    }

    public boolean isPageLoaded() {

        return JavaScriptActions.isPageLoaded();
    }

    public void waitForPageLoad() {

        JavaScriptActions.waitForPageReady();
    }

    public void clickUsingJavaScript(By locator) {

        JavaScriptActions.click(
                WaitManager.waitForClickable(locator)
        );
    }

    public void setValueUsingJavaScript(
            By locator,
            String value) {

        JavaScriptActions.setValue(
                WaitManager.waitForVisible(locator),
                value
        );
    }

    public String getInnerText(By locator) {

        return JavaScriptActions.getInnerText(
                WaitManager.waitForVisible(locator)
        );
    }

    public String getTextContent(By locator) {

        return JavaScriptActions.getTextContent(
                WaitManager.waitForVisible(locator)
        );
    }

    public void hover(By locator) {

        ActionManager.moveToElement(
                WaitManager.waitForVisible(locator)
        );
    }

    public void doubleClick(By locator) {

        ActionManager.doubleClick(
                WaitManager.waitForClickable(locator)
        );
    }

    public void rightClick(By locator) {

        ActionManager.rightClick(
                WaitManager.waitForClickable(locator)
        );
    }

    public void dragAndDrop(
            By source,
            By target) {

        ActionManager.dragAndDrop(
                WaitManager.waitForVisible(source),
                WaitManager.waitForVisible(target)
        );
    }

    public void dragByOffset(
            By locator,
            int x,
            int y) {

        ActionManager.dragByOffset(
                WaitManager.waitForVisible(locator),
                x,
                y
        );
    }

    public void scrollToElement(By locator) {

        ActionManager.scrollToElement(
                WaitManager.waitForVisible(locator)
        );
    }

    public void scrollByAmount(
            int x,
            int y) {

        ActionManager.scrollByAmount(x, y);
    }
}
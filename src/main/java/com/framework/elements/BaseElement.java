package com.framework.elements;

import com.framework.actions.ElementActions;
import org.openqa.selenium.By;

public abstract class BaseElement {

    protected final By locator;
    protected final ElementActions actions;

    protected BaseElement(By locator) {
        this.locator = locator;
        this.actions = new ElementActions();
    }

    /**
     * Click element.
     */
    public void click() {
        actions.click(locator);
    }

    /**
     * Clear element.
     */
    public void clear() {
        actions.clear(locator);
    }

    /**
     * Submit element.
     */
    public void submit() {
        actions.submit(locator);
    }

    /**
     * Returns element text.
     */
    public String getText() {
        return actions.getText(locator);
    }

    /**
     * Returns attribute value.
     */
    public String getAttribute(String attribute) {
        return actions.getAttribute(locator, attribute);
    }

    /**
     * Returns true if displayed.
     */
    public boolean isDisplayed() {
        return actions.isDisplayed(locator);
    }

    /**
     * Returns true if enabled.
     */
    public boolean isEnabled() {
        return actions.isEnabled(locator);
    }

    /**
     * Returns locator.
     */
    public By getLocator() {
        return locator;
    }

    public void hover() {
        actions.hover(locator);
    }

    public void doubleClick() {
        actions.doubleClick(locator);
    }

    public void rightClick() {
        actions.rightClick(locator);
    }

    public void scrollIntoView() {
        actions.scrollIntoView(locator);
    }
}
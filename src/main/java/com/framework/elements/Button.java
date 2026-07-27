package com.framework.elements;

import org.openqa.selenium.By;

public class Button extends BaseElement {

    public Button(By locator) {
        super(locator);
    }

    /**
     * Clicks button and returns self for chaining.
     */
    @Override
    public void click() {
        actions.click(locator);
    }

    /**
     * Returns true if button is clickable.
     */
    public boolean isClickable() {
        return isEnabled() && isDisplayed();
    }

    /**
     * Performs double-click on button.
     */
    public void doubleClick() {
        actions.click(locator);
        actions.click(locator);
    }
}

package com.framework.elements;

import org.openqa.selenium.By;

public class TextBox extends BaseElement {

    public TextBox(By locator) {
        super(locator);
    }

    /**
     * Clears existing value and enters new text.
     */
    public TextBox enterText(String text) {

        actions.enterText(locator, text);

        return this;
    }

    /**
     * Appends text without clearing.
     */
    public TextBox appendText(String text) {

        actions.appendText(locator, text);

        return this;
    }

    /**
     * Returns current textbox value.
     */
    public String getValue() {

        return actions.getValue(locator);
    }

    /**
     * Clears textbox.
     */
    @Override
    public void clear() {

        actions.clear(locator);
    }

    /**
     * Returns true if textbox is empty.
     */
    public boolean isEmpty() {

        String value = getValue();

        return value == null || value.isBlank();
    }
}
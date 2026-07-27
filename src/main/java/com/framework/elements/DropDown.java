package com.framework.elements;

import org.openqa.selenium.By;

public class DropDown extends BaseElement {

    public DropDown(By locator) {
        super(locator);
    }

    /**
     * Selects option by value attribute.
     */
    public DropDown selectByValue(String value) {
        actions.selectByValue(locator, value);
        return this;
    }

    /**
     * Selects option by visible text.
     */
    public DropDown selectByText(String text) {
        actions.selectByText(locator, text);
        return this;
    }

    /**
     * Selects option by index (0-based).
     */
    public DropDown selectByIndex(int index) {
        actions.selectByIndex(locator, index);
        return this;
    }

    /**
     * Returns currently selected option text.
     */
    public String getSelectedText() {
        return actions.getSelectedText(locator);
    }

    /**
     * Returns currently selected option value.
     */
    public String getSelectedValue() {
        return actions.getSelectedValue(locator);
    }

    /**
     * Returns number of options in dropdown.
     */
    public int getOptionsCount() {
        return actions.getOptionsCount(locator);
    }

    /**
     * Returns true if multiple options can be selected.
     */
    public boolean isMultiple() {
        String multiple = getAttribute("multiple");
        return multiple != null && (multiple.equals("true") || multiple.equals("multiple"));
    }
}

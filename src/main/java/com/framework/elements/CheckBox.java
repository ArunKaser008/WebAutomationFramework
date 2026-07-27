package com.framework.elements;

import org.openqa.selenium.By;

public class CheckBox extends BaseElement {

    public CheckBox(By locator) {
        super(locator);
    }

    /**
     * Checks the checkbox if not already checked.
     */
    public CheckBox check() {
        if (!isChecked()) {
            actions.click(locator);
        }
        return this;
    }

    /**
     * Unchecks the checkbox if currently checked.
     */
    public CheckBox uncheck() {
        if (isChecked()) {
            actions.click(locator);
        }
        return this;
    }

    /**
     * Toggles checkbox state.
     */
    public CheckBox toggle() {
        actions.click(locator);
        return this;
    }

    /**
     * Returns true if checkbox is checked.
     */
    public boolean isChecked() {
        String checked = getAttribute("checked");
        return checked != null && (checked.equals("true") || checked.equals("checked"));
    }

    /**
     * Sets checkbox to desired state.
     */
    public CheckBox setChecked(boolean checked) {
        if (checked) {
            check();
        } else {
            uncheck();
        }
        return this;
    }
}

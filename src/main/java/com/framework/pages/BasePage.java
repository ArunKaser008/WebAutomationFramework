package com.framework.pages;

import com.framework.actions.ElementActions;
import com.framework.driver.DriverManager;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {

    protected final WebDriver driver;
    protected final ElementActions actions;

    protected BasePage() {
        this.driver = DriverManager.getDriver();
        this.actions = new ElementActions();
    }

    /**
     * Returns current page title.
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Returns current page URL.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Refresh current page.
     */
    public void refreshPage() {
        driver.navigate().refresh();
    }

    /**
     * Navigate back.
     */
    public void navigateBack() {
        driver.navigate().back();
    }

    /**
     * Navigate forward.
     */
    public void navigateForward() {
        driver.navigate().forward();
    }

    /**
     * Maximize browser window.
     */
    public void maximizeWindow() {
        driver.manage().window().maximize();
    }

    /**
     * Returns WebDriver instance.
     */
    protected WebDriver getDriver() {
        return driver;
    }

    /**
     * Returns ElementActions instance.
     */
    protected ElementActions actions() {
        return actions;
    }
}
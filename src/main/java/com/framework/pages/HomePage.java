package com.framework.pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {

    /*
     * Locators
     */

    private final By homeBanner =
            By.cssSelector("img.banner-image");

    /*
     * Constructor
     */

    public HomePage() {
        super();
    }

    /*
     * Business Methods
     */

    /**
     * Returns Home Page Title
     */
    public String getHomePageTitle() {
        return getPageTitle();
    }

    /**
     * Returns Current URL
     */
    public String getHomePageUrl() {
        return getCurrentUrl();
    }

    /**
     * Verify Home Banner is displayed
     */
    public boolean isHomeBannerDisplayed() {
        return actions().isDisplayed(homeBanner);
    }

    /**
     * Refresh Home Page
     */
    public HomePage refresh() {
        refreshPage();
        return this;
    }

    /**
     * Verify User is on Home Page
     */
    public boolean isAt() {

        return getCurrentUrl().contains("demoqa.com")
                && isHomeBannerDisplayed();
    }
}
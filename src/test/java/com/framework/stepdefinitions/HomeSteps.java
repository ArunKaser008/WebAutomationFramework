package com.framework.stepdefinitions;

import com.framework.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.testng.Assert;

public class HomeSteps {

    private final HomePage homePage = new HomePage();

    @Given("user launches the application")
    public void userLaunchesTheApplication() {

        Assert.assertTrue(
                homePage.isAt(),
                "Application failed to launch successfully."
        );
    }

    @Then("application title should be {string}")
    public void applicationTitleShouldBe(String expectedTitle) {

        Assert.assertEquals(
                homePage.getHomePageTitle(),
                expectedTitle,
                "Home page title mismatch."
        );
    }

    @Then("current url should be {string}")
    public void currentUrlShouldBe(String expectedUrl) {

        Assert.assertEquals(
                homePage.getHomePageUrl(),
                expectedUrl,
                "Current URL mismatch."
        );
    }

    @Then("home page should be displayed")
    public void homePageShouldBeDisplayed() {

        Assert.assertTrue(
                homePage.isHomeBannerDisplayed(),
                "Home page banner is not displayed."
        );
    }
}
package com.framework.stepdefinitions;

import com.framework.assertions.FrameworkAssert;
import com.framework.pages.PageManager;
import com.framework.reporting.ReportLogger;
import io.cucumber.java.en.*;

public class LoginSteps {

    @Given("user launches OrangeHRM application")
    public void launchApplication() {

        ReportLogger.info(
                "Navigation",
                "Launching OrangeHRM"
        );

        PageManager.getInstance()
                .loginPage()
                .open();
    }

    @When("user enters username {string}")
    public void enterUsername(String username) {

        ReportLogger.info(
                "Username",
                username
        );

        PageManager.getInstance()
                .loginPage()
                .enterUsername(username);
    }

    @When("user enters password {string}")
    public void enterPassword(String password) {

        PageManager.getInstance()
                .loginPage()
                .enterPassword(password);
    }

    @When("user clicks on Login button")
    public void clickLogin() {

        ReportLogger.info(
                "Action",
                "Click Login"
        );

        PageManager.getInstance()
                .loginPage()
                .clickLogin();
    }

    @Then("user should be navigated to Dashboard page")
    public void verifyDashboard() {

        FrameworkAssert.assertTrue(
                PageManager.getInstance()
                        .dashboardPage()
                        .isDashboardDisplayed(),
                "Dashboard Verification"
        );

        ReportLogger.pass(
                "Verification",
                "Dashboard displayed successfully"
        );
    }

}
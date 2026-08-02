package com.framework.pages;

import com.framework.context.FrameworkContext;
import com.framework.driver.DriverManager;
import com.framework.objectrepository.LoginRepository;

public class LoginPage extends BasePage {

    private final LoginRepository repository =
            new LoginRepository();

    public LoginPage open() {

        DriverManager.navigateTo(
                FrameworkContext.config().baseUrl()
        );

        return this;
    }

    public LoginPage enterUsername(String username) {

        actions().enterText(repository.username, username);

        return this;
    }

    public LoginPage enterPassword(String password) {

        actions().enterText(repository.password, password);

        return this;
    }

    public DashboardPage clickLogin() {

        actions().click(repository.loginButton);

        return PageManager.getInstance().dashboardPage();
    }
    public boolean isDashboardDisplayed() {

        return actions().getText(repository.dashboardTitle)
                .equalsIgnoreCase("Dashboard");
    }
}
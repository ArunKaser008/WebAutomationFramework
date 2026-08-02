package com.framework.objectrepository;

import org.openqa.selenium.By;

public class LoginRepository extends PageRepository {

    public final By username =
            locator(LocatorType.NAME, "username");

    public final By password =
            locator(LocatorType.NAME, "password");

    public final By loginButton =
            locator(LocatorType.CSS, "button[type='submit']");

    public final By dashboardTitle =
            locator(LocatorType.CSS, "h6");
}
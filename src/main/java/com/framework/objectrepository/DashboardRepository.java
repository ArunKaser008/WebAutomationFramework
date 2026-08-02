package com.framework.objectrepository;

import org.openqa.selenium.By;

public class DashboardRepository extends PageRepository {

    public final By dashboardTitle =
            locator(
                    LocatorType.CSS,
                    "h6"
            );
}
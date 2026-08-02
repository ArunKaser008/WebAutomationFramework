package com.framework.pages;

import com.framework.objectrepository.DashboardRepository;

public class DashboardPage extends BasePage {

    private final DashboardRepository repository =
            new DashboardRepository();

    public boolean isDashboardDisplayed() {

        return actions().getText(repository.dashboardTitle)
                .equalsIgnoreCase("Dashboard");
    }
}
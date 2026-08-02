package com.framework.pages;

public final class PageManager {

    private static final ThreadLocal<PageManager> INSTANCE =
            ThreadLocal.withInitial(PageManager::new);

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private HomePage homePage;

    private PageManager() {
    }

    public static PageManager getInstance() {
        return INSTANCE.get();
    }

    public LoginPage loginPage() {

        if (loginPage == null) {
            loginPage = new LoginPage();
        }

        return loginPage;
    }

    public DashboardPage dashboardPage() {

        if (dashboardPage == null) {
            dashboardPage = new DashboardPage();
        }

        return dashboardPage;
    }

    public HomePage homePage() {

        if (homePage == null) {
            homePage = new HomePage();
        }

        return homePage;
    }

    public static void unload() {
        INSTANCE.remove();
    }
}
package com.framework.config;


import lombok.Getter;

public final class ConfigManager {

    private static volatile ConfigManager instance;

    private final FrameworkConfig frameworkConfig;
    @Getter
    private final Environment environment;

    private ConfigManager() {

        String environmentName = System.getProperty("environment");

        if (environmentName == null || environmentName.isBlank()) {
            environmentName = "qa";
        }

        this.environment = Environment.from(environmentName);
        this.frameworkConfig = ConfigurationLoader.load(this.environment);
    }

    public static ConfigManager getInstance() {

        if (instance == null) {

            synchronized (ConfigManager.class) {

                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }

        return instance;
    }

    public FrameworkConfig getConfig() {
        return frameworkConfig;
    }

    public String getBaseUrl() {
        return frameworkConfig.baseUrl();
    }

    public String getBrowser() {
        return frameworkConfig.browser();
    }

    public boolean isHeadless() {
        return frameworkConfig.headless();
    }

    public boolean isIncognito() {
        return frameworkConfig.incognito();
    }

    public boolean isGuestMode() {
        return frameworkConfig.guestMode();
    }

    public String getExecutionType() {
        return frameworkConfig.executionType();
    }

    public int getImplicitWait() {
        return frameworkConfig.implicitWait();
    }

    public int getExplicitWait() {
        return frameworkConfig.explicitWait();
    }

    public int getPageLoadTimeout() {
        return frameworkConfig.pageLoadTimeout();
    }

    public int getScriptTimeout() {
        return frameworkConfig.scriptTimeout();
    }

    public int getRetryCount() {
        return frameworkConfig.retryCount();
    }

    public boolean isParallelExecutionEnabled() {
        return frameworkConfig.parallelExecution();
    }

    public int getThreadCount() {
        return frameworkConfig.threadCount();
    }

    public String getGridUrl() {
        return frameworkConfig.gridUrl();
    }

    public String getUsername() {
        return frameworkConfig.username();
    }

    public String getPassword() {
        return frameworkConfig.password();
    }

    public String getApiBaseUrl() {
        return frameworkConfig.apiBaseUrl();
    }

    public String getDatabaseUrl() {
        return frameworkConfig.databaseUrl();
    }

    public String getDatabaseUsername() {
        return frameworkConfig.databaseUsername();
    }

    public String getDatabasePassword() {
        return frameworkConfig.databasePassword();
    }
}
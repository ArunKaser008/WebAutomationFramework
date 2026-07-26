package com.framework.config;


public final class ConfigManager {

    private static volatile ConfigManager instance;

    private final FrameworkConfig config;
    private final Environment environment;

    private ConfigManager() {

        String environmentName = System.getProperty("environment");

        if (environmentName == null || environmentName.isBlank()) {
            environmentName = "qa";
        }

        this.environment = Environment.from(environmentName);
        this.config = ConfigurationLoader.load(this.environment);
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
        return config;
    }

    public Environment getEnvironment() {
        return environment;
    }

    public void reload() {
        instance = new ConfigManager();
    }
}
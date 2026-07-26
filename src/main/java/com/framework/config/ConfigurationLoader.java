package com.framework.config;

import org.aeonbits.owner.ConfigFactory;

import java.util.Properties;

public final class ConfigurationLoader {

    private ConfigurationLoader() {
        throw new IllegalStateException("Utility class");
    }

    public static FrameworkConfig load(Environment environment) {

        try {
            Properties properties = new Properties();

            properties.setProperty("environment", environment.getValue());

            return ConfigFactory.create(
                    FrameworkConfig.class,
                    System.getProperties(),
                    properties
            );

        } catch (Exception ex) {
            throw new ConfigurationException(
                    "Unable to load configuration for environment : "
                            + environment.getValue(),
                    ex
            );
        }
    }

    public static FrameworkConfig load(String environmentName) {

        Environment environment = Environment.from(environmentName);

        return load(environment);
    }
}
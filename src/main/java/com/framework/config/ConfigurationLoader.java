package com.framework.config;


import org.aeonbits.owner.ConfigFactory;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigurationLoader {

    private ConfigurationLoader() {
        throw new IllegalStateException("Utility class");
    }

    public static FrameworkConfig load(Environment environment) {

        try {

            Properties properties = new Properties();

            load(properties, "application.properties");
            load(properties, environment.getValue() + ".properties");

            return ConfigFactory.create(
                    FrameworkConfig.class,
                    System.getProperties(),
                    properties
            );

        } catch (Exception ex) {

            throw new ConfigurationException(
                    "Failed to load configuration for environment: "
                            + environment.getValue(),
                    ex
            );
        }
    }

    private static void load(Properties properties, String fileName)
            throws IOException {

        try (InputStream inputStream =
                     ConfigurationLoader.class.getClassLoader()
                             .getResourceAsStream(fileName)) {

            if (inputStream == null) {
                throw new ConfigurationException(
                        "Configuration file not found : " + fileName);
            }

            Properties temp = new Properties();
            temp.load(inputStream);

            properties.putAll(temp);
        }
    }
}
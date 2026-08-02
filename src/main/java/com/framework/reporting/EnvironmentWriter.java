package com.framework.reporting;

import com.framework.context.FrameworkContext;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Properties;

public final class EnvironmentWriter {

    private EnvironmentWriter() {
    }

    public static void generate() {

        try {

            Properties properties = new Properties();

            properties.setProperty(
                    "Environment",
                    FrameworkContext.config().environment());

            properties.setProperty(
                    "Browser",
                    FrameworkContext.config().browser());

            properties.setProperty(
                    "Execution",
                    FrameworkContext.config().executionType());

            properties.setProperty(
                    "BaseUrl",
                    FrameworkContext.config().baseUrl());

            FileWriter writer =
                    new FileWriter(
                            ReportPath.ALLURE_RESULTS +
                                    "environment.properties");

            properties.store(writer, null);

            writer.close();

        } catch (IOException e) {

            throw new RuntimeException(e);
        }
    }
}
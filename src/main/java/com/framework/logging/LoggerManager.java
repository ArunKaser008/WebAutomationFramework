package com.framework.logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class LoggerManager {

    private LoggerManager() {
        throw new IllegalStateException("Utility class");
    }

    /**
     * Returns logger for the calling class.
     *
     * Usage:
     * Logger log = LoggerManager.getLogger(MyClass.class);
     */
    public static Logger getLogger(Class<?> clazz) {
        return LogManager.getLogger(clazz);
    }

    /**
     * Returns logger by name.
     */
    public static Logger getLogger(String loggerName) {
        return LogManager.getLogger(loggerName);
    }

    /**
     * Framework Logger
     */
    public static Logger frameworkLogger() {
        return LogManager.getLogger(LogConstants.FRAMEWORK_LOGGER);
    }

    /**
     * Driver Logger
     */
    public static Logger driverLogger() {
        return LogManager.getLogger(LogConstants.DRIVER_LOGGER);
    }

    /**
     * Test Logger
     */
    public static Logger testLogger() {
        return LogManager.getLogger(LogConstants.TEST_LOGGER);
    }

    /**
     * Page Logger
     */
    public static Logger pageLogger() {
        return LogManager.getLogger(LogConstants.PAGE_LOGGER);
    }

    /**
     * API Logger
     */
    public static Logger apiLogger() {
        return LogManager.getLogger(LogConstants.API_LOGGER);
    }

    /**
     * Database Logger
     */
    public static Logger databaseLogger() {
        return LogManager.getLogger(LogConstants.DB_LOGGER);
    }
}
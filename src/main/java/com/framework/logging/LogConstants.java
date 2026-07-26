package com.framework.logging;

public final class LogConstants {

    private LogConstants() {
        throw new IllegalStateException("Utility class");
    }

    public static final String FRAMEWORK_LOGGER = "FrameworkLogger";

    public static final String TEST_LOGGER = "TestLogger";

    public static final String DRIVER_LOGGER = "DriverLogger";

    public static final String PAGE_LOGGER = "PageLogger";

    public static final String API_LOGGER = "ApiLogger";

    public static final String DB_LOGGER = "DatabaseLogger";
}
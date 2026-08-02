package com.framework.reporting;

import com.framework.driver.DriverManager;
import com.framework.logging.LoggerManager;
import org.apache.commons.io.FileUtils;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public final class ScreenshotManager {

    private static final Logger log =
            LoggerManager.getLogger(ScreenshotManager.class);

    private static final String SCREENSHOT_DIRECTORY =
            "test-output/screenshots/";

    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    private ScreenshotManager() {
    }

    public static String capture(String fileName) {

        try {

            File directory = new File(SCREENSHOT_DIRECTORY);

            if (!directory.exists()) {
                directory.mkdirs();
            }

            String screenshotName =
                    fileName + "_" +
                            LocalDateTime.now().format(FORMATTER) +
                            ".png";

            File source =
                    ((TakesScreenshot) DriverManager.getDriver())
                            .getScreenshotAs(OutputType.FILE);

            File destination =
                    new File(directory, screenshotName);

            FileUtils.copyFile(source, destination);

            log.info("Screenshot captured : {}",
                    destination.getAbsolutePath());

            return destination.getAbsolutePath();

        } catch (IOException ex) {

            throw new RuntimeException(
                    "Unable to capture screenshot.",
                    ex
            );
        }
    }

    public static byte[] captureAsBytes() {

        return ((TakesScreenshot) DriverManager.getDriver())
                .getScreenshotAs(OutputType.BYTES);
    }

    public static String captureFailure(String name) {

        return capture("FAILED_" + name);
    }

    public static String captureSuccess(String name) {

        return capture("PASSED_" + name);
    }
}
package com.framework.assertions;

import com.framework.logging.LoggerManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

public final class FrameworkAssert {

    private static final Logger log =
            LoggerManager.getLogger(FrameworkAssert.class);

    private FrameworkAssert() {
    }

    public static void assertTrue(boolean condition, String message) {
        log.info("Assertion : {}", message);
        Assert.assertTrue(condition, message);
    }

    public static void assertFalse(boolean condition, String message) {
        log.info("Assertion : {}", message);
        Assert.assertFalse(condition, message);
    }

    public static <T> void assertEquals(T actual, T expected, String message) {
        log.info("Assertion : {}", message);
        Assert.assertEquals(actual, expected, message);
    }

    public static <T> void assertNotEquals(T actual, T expected, String message) {
        log.info("Assertion : {}", message);
        Assert.assertNotEquals(actual, expected, message);
    }

    public static void assertNull(Object object, String message) {
        log.info("Assertion : {}", message);
        Assert.assertNull(object, message);
    }

    public static void assertNotNull(Object object, String message) {
        log.info("Assertion : {}", message);
        Assert.assertNotNull(object, message);
    }

    public static void assertContains(String actual, String expected, String message) {

        log.info("Assertion : {}", message);

        Assert.assertTrue(
                actual.contains(expected),
                message +
                        "\nExpected : " + expected +
                        "\nActual : " + actual
        );
    }

    public static void fail(String message) {
        log.error(message);
        Assert.fail(message);
    }
}
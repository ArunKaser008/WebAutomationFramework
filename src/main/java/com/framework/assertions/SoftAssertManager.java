package com.framework.assertions;

import org.testng.asserts.SoftAssert;

public final class SoftAssertManager {

    private static final ThreadLocal<SoftAssert> SOFT_ASSERT =
            ThreadLocal.withInitial(SoftAssert::new);

    private SoftAssertManager() {
    }

    public static SoftAssert getSoftAssert() {
        return SOFT_ASSERT.get();
    }

    public static void assertAll() {
        SOFT_ASSERT.get().assertAll();
        SOFT_ASSERT.remove();
    }
}
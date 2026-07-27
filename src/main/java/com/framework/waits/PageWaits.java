package com.framework.waits;

public final class PageWaits {

    private PageWaits() {
    }

    public static void waitForPageToLoad() {
        WaitManager.waitForPageLoad();
    }
}
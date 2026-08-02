package com.framework.objectrepository;

import org.openqa.selenium.By;

public final class LocatorFactory {

    private LocatorFactory() {
    }

    public static By getLocator(
            LocatorType type,
            String value) {

        return switch (type) {

            case ID -> By.id(value);

            case NAME -> By.name(value);

            case XPATH -> By.xpath(value);

            case CSS -> By.cssSelector(value);

            case CLASS_NAME -> By.className(value);

            case TAG_NAME -> By.tagName(value);

            case LINK_TEXT -> By.linkText(value);

            case PARTIAL_LINK_TEXT -> By.partialLinkText(value);
        };
    }
}
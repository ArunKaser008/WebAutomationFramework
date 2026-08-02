package com.framework.objectrepository;

import org.openqa.selenium.By;

public abstract class PageRepository {

    protected By locator(
            LocatorType type,
            String value) {

        return LocatorFactory.getLocator(type, value);
    }
}
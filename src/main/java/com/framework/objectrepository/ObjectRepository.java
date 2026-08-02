package com.framework.objectrepository;

import org.openqa.selenium.By;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class ObjectRepository {

    private static final Map<String, By> LOCATORS =
            new ConcurrentHashMap<>();

    private ObjectRepository() {
    }

    public static void add(String name, By locator) {
        LOCATORS.put(name, locator);
    }

    public static By get(String name) {

        By locator = LOCATORS.get(name);

        if (locator == null) {
            throw new IllegalArgumentException(
                    "Locator not found : " + name
            );
        }

        return locator;
    }

    public static boolean contains(String name) {
        return LOCATORS.containsKey(name);
    }

    public static void remove(String name) {
        LOCATORS.remove(name);
    }

    public static void clear() {
        LOCATORS.clear();
    }
}
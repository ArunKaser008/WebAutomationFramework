package com.framework.context;

import com.framework.config.ConfigManager;
import com.framework.config.Environment;
import com.framework.config.FrameworkConfig;

public final class FrameworkContext {

    private static final ConfigManager CONFIG_MANAGER = ConfigManager.getInstance();

    private FrameworkContext() {
        throw new IllegalStateException("Utility class");
    }

    public static FrameworkConfig config() {
        return CONFIG_MANAGER.getConfig();
    }

    public static Environment environment() {
        return CONFIG_MANAGER.getEnvironment();
    }

    public static ConfigManager configManager() {
        return CONFIG_MANAGER;
    }

    public static void reload() {
        CONFIG_MANAGER.reload();
    }
}
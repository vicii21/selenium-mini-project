package com.miniproject.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Config {

    private static final Properties properties = new Properties();

    static {
        try (InputStream input = Config.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("config.properties not found in classpath");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getBaseURL() {
        return properties.getProperty("baseURL");
    }

    public static String getSearchQuery() {
        return properties.getProperty("searchQuery");
    }

    public static String getExpectedResultText() {
        return properties.getProperty("expectedResultText");
    }

    public static int getImplicitWaitSeconds() {
        return Integer.parseInt(properties.getProperty("implicitWaitSeconds", "10"));
    }

    public static int getPageLoadTimeoutSeconds() {
        return Integer.parseInt(properties.getProperty("pageLoadTimeoutSeconds", "30"));
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}

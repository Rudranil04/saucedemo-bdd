package com.saucedemo.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Reads settings from src/test/resources/config.properties.
 * Any property can also be overridden from Maven, e.g.:
 *   mvn test -Dheadless=true
 */
public class ConfigReader {

    private static final Properties PROPERTIES = new Properties();

    // Static initializer runs once when ConfigReader is first used
    static {
        try (InputStream input = ConfigReader.class
                .getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Could not find config.properties in src/test/resources");
            }
            PROPERTIES.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    private ConfigReader() {
        // Prevent creating objects of this helper class
    }

    public static String get(String key) {
        // Command-line flag (-Dkey=value) takes priority over config.properties
        String systemValue = System.getProperty(key);
        if (systemValue != null && !systemValue.isBlank()) {
            return systemValue.trim();
        }
        String fileValue = PROPERTIES.getProperty(key);
        if (fileValue == null) {
            throw new RuntimeException("Missing configuration key: " + key);
        }
        return fileValue.trim();
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    public static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}

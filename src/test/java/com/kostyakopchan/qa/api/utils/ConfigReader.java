package com.kostyakopchan.qa.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Utility class for reading configuration properties from files.
 *
 * <p>Supports multiple environment configurations (dev, stage, prod).
 * Configuration file is determined by system property "env" with default value "dev".</p>
 *
 * <p>Usage example:</p>
 * <pre>
 * String baseUrl = ConfigReader.getProperty("base.url");
 * String value = ConfigReader.getProperty("custom.key", "default");
 * </pre>
 *
 * @see java.util.Properties
 * @since 1.0
 */
public class ConfigReader {

    /**
     * Retrieves property value by key from configuration file.
     *
     * @param key property key to retrieve
     * @return property value or null if key not found
     * @throws RuntimeException if configuration file cannot be loaded
     */
    private static Properties properties;

    static {

        String env = System.getProperty("env", "dev");

        String configFile = "config/" + env + ".properties";

        properties = new Properties();
        try (InputStream inputStream = ConfigReader.class.getClassLoader()
                .getResourceAsStream(configFile)) {

            if (inputStream == null) {
                throw new RuntimeException(
                        "Configuration file not found: " + configFile +
                                ". Make sure environment is set correctly: -Denv=dev|stage|prod"
                );
            }

            properties.load(inputStream);

        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration: " + configFile, e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    /**
     * Retrieves property value by key with default fallback.
     *
     * @param key property key to retrieve
     * @param defaultValue value to return if key not found
     * @return property value or default value if key not found
     */
    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
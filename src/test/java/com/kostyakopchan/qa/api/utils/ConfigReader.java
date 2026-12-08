package com.kostyakopchan.qa.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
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

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }
}
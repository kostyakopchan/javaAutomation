package com.kostyakopchan.qa.api.utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static Properties properties;

    static {
        properties = new Properties();

        try {
            InputStream inputStream = ConfigReader.class.getClassLoader()
                    .getResourceAsStream("config/test.properties");

            if (inputStream == null) {
                throw new RuntimeException("Configuration file not found: config/test.properties");
            }

            properties.load(inputStream);

            inputStream.close();

        } catch (IOException e) {
            throw new RuntimeException("Failed to load configuration", e);
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

}
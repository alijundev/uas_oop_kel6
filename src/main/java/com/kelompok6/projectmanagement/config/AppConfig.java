package com.kelompok6.projectmanagement.config;

import java.io.InputStream;
import java.util.Properties;

public class AppConfig {
    private static final Properties properties = new Properties();

    static {
        try {
            InputStream input = AppConfig.class
                .getClassLoader()
                .getResourceAsStream("application.properties");

            properties.load(input);
        } catch (Exception e) {
            throw new RuntimeException("Failed load config", e);
        }
    }

    public static String get(String key) {
        return properties.getProperty(key);
    }
}

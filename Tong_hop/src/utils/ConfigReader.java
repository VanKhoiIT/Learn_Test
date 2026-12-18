package utils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

/**
 * ==============================================================================
 * TÍCH HỢP BUỔI 9 - UTILITY: CONFIG READER
 * Đọc các tham số cấu hình hệ thống từ file src/config.properties
 * ==============================================================================
 */
public class ConfigReader {
    private static final Properties properties = new Properties();

    static {
        try {
            InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
            if (is != null) {
                properties.load(is);
            } else {
                try (FileInputStream fis = new FileInputStream("src/config.properties")) {
                    properties.load(fis);
                }
            }
        } catch (Exception e) {
            System.err.println("Không thể nạp file config.properties: " + e.getMessage());
        }
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public static int getIntProperty(String key, int defaultValue) {
        String val = properties.getProperty(key);
        if (val != null) {
            try {
                return Integer.parseInt(val.trim());
            } catch (NumberFormatException ignored) {
            }
        }
        return defaultValue;
    }
}


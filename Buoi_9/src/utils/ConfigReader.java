package utils;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

/**
 * ==============================================================================
 * BÀI THỰC HÀNH SỐ 9 - UTILITY: CONFIG READER
 * Đọc các tham số cấu hình hệ thống từ file config.properties
 * ==============================================================================
 */
public class ConfigReader {
    private static Properties properties;

    static {
        properties = new Properties();
        try {
            // Thử đọc từ classpath trước
            InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties");
            if (is != null) {
                properties.load(is);
            } else {
                // Đọc từ đường dẫn file tương đối
                FileInputStream fis = new FileInputStream("src/config.properties");
                properties.load(fis);
            }
        } catch (Exception e) {
            System.err.println("Không thể nạp file config.properties: " + e.getMessage());
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }

    public static String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public static int getIntProperty(String key, int defaultValue) {
        String val = properties.getProperty(key);
        if (val != null) {
            try {
                return Integer.parseInt(val.trim());
            } catch (NumberFormatException ignored) {}
        }
        return defaultValue;
    }
}

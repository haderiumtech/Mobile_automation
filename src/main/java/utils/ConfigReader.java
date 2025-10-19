package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

    private static Properties properties = new Properties();
    private static final String CONFIG_PATH = "src/main/resources/config.properties";

    static {
        try (FileInputStream inputStream = new FileInputStream(CONFIG_PATH)) {
            properties.load(inputStream);
        } catch (IOException e) {
            throw new RuntimeException("❌ Failed to load config.properties file: " + e.getMessage());
        }
    }

    /**
     * Get value from config.properties by key
     */
    public static String get(String key) {
        String value = properties.getProperty(key);
        if (value == null) {
            System.out.println("⚠️ Warning: Config key not found -> " + key);
        }
        return value;
    }

    /**
     * Get value from config.properties by key with default
     */
    public static String get(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    /**
     * Print all config values (for debugging)
     */
    public static void printAll() {
        properties.forEach((k, v) -> System.out.println(k + " = " + v));
    }
}

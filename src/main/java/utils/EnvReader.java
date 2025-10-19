package utils;

import io.github.cdimascio.dotenv.Dotenv;

/**
 * EnvReader utility reads environment variables from either:
 * 1. System environment variables (like on GitHub Actions or Docker)
 * 2. .env file in the project root (for local runs)
 */
public class EnvReader {

    private static final Dotenv dotenv = Dotenv.configure()
            .ignoreIfMissing()
            .load();

    /**
     * Reads environment variable by key.
     * Priority:
     * 1. System environment variable
     * 2. .env file variable
     *
     * @param key variable name
     * @return value or null if not found
     */
    public static String get(String key) {
        String systemValue = System.getenv(key);
        if (systemValue != null && !systemValue.isEmpty()) {
            return systemValue;
        }
        return dotenv.get(key);
    }

    /**
     * Reads environment variable by key, returns default value if not found
     *
     * @param key variable name
     * @param defaultValue fallback if key not found
     * @return value
     */
    public static String get(String key, String defaultValue) {
        String value = get(key);
        return (value != null) ? value : defaultValue;
    }

    /**
     * Utility to print all environment variables loaded (for debugging)
     */
    public static void printAll() {
        dotenv.entries().forEach(entry ->
                System.out.println(entry.getKey() + " = " + entry.getValue()));
    }
}

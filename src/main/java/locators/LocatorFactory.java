package locators;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import locators.Android.AndroidLocators;
import locators.iOS.IOSLocators;

/**
 * LocatorFactory - returns platform-specific locator classes.
 * Reads platform from config.properties or environment variable.
 */
public class LocatorFactory {

    private static String platform;
    private static Properties props;

    static {
        props = new Properties();
        try (FileInputStream fis = new FileInputStream("src/test/resources/config.properties")) {
            props.load(fis);
            platform = System.getenv("PLATFORM") != null
                    ? System.getenv("PLATFORM").toLowerCase()
                    : props.getProperty("platform", "android").toLowerCase();
        } catch (IOException e) {
            e.printStackTrace();
            platform = "android";
        }
    }

    /**
     * Returns platform-specific locator class
     */
    public static ILocators getLocators() {
        switch (platform) {
            case "android":
                return new AndroidLocators();
            case "ios":
                return new IOSLocators();
            default:
                throw new IllegalArgumentException("❌ Invalid platform: " + platform);
        }
    }

    public static String getPlatform() {
        return platform;
    }
}

package drivers;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

public class DriverManager {
    private static final ThreadLocal<AppiumDriver<MobileElement>> driver = new ThreadLocal<>();

    public static void initializeDriver(String platformName) {
        DesiredCapabilities caps = new DesiredCapabilities();
        try {
            URI appiumServerUri = new URI("http://127.0.0.1:4723/wd/hub");

            if (platformName.equalsIgnoreCase("android")) {
                caps.setCapability("platformName", "Android");
                caps.setCapability("deviceName", "Pixel_7");
                caps.setCapability("automationName", "UiAutomator2");
                caps.setCapability("app", System.getProperty("user.dir") + "/apps/app.apk");
                driver.set(new AndroidDriver<MobileElement>(appiumServerUri.toURL(), caps));

            } else if (platformName.equalsIgnoreCase("ios")) {
                caps.setCapability("platformName", "iOS");
                caps.setCapability("deviceName", "iPhone 14");
                caps.setCapability("automationName", "XCUITest");
                caps.setCapability("app", System.getProperty("user.dir") + "/apps/app.ipa");
                driver.set(new IOSDriver<MobileElement>(appiumServerUri.toURL(), caps));
            }

        } catch (URISyntaxException | MalformedURLException e) {
            throw new RuntimeException("Invalid Appium server URI", e);
        }
    }

    public static AppiumDriver<MobileElement> getDriver() {
        return driver.get();
    }

    public static void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}

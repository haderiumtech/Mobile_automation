package base;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.MobileElement;
import drivers.DriverManager;

public class BaseTest {
	protected AppiumDriver<MobileElement> driver;  // ✅ parameterized type
    protected String platformName; // class variable

    @BeforeClass
    public void setUp() {
        platformName = System.getProperty("platformName"); // assign to class variable
        if (platformName == null) {
            throw new RuntimeException("Platform name is not set. Please run with -DplatformName=Android or -Pandroid");
        }
        DriverManager.initializeDriver(platformName);
        driver = DriverManager.getDriver();
    }

    @AfterClass
    public void tearDown() {
        DriverManager.quitDriver();
    }
}

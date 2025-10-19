package locators.iOS;

import org.openqa.selenium.By;
import locators.ILocators;

/**
 * IOSLocators
 * --------------------
 * Holds all iOS-specific locators for the Login Page.
 * Locators are private fields for encapsulation.
 */
public class IOSLocators implements ILocators {

    // Private locators
    private final By usernameField = By.xpath("//XCUIElementTypeTextField[@name='username']");
    private final By passwordField = By.xpath("//XCUIElementTypeSecureTextField[@name='password']");
    private final By loginButton = By.xpath("//XCUIElementTypeButton[@name='Login']");
    private final By homeTitle = By.xpath("//XCUIElementTypeStaticText[@name='Home']");
    private final By logoutButton = By.xpath("//XCUIElementTypeButton[@name='Logout']");

    // Public methods to access private locators
    @Override
    public By usernameField() {
        return usernameField;
    }

    @Override
    public By passwordField() {
        return passwordField;
    }

    @Override
    public By loginButton() {
        return loginButton;
    }

    @Override
    public By homeTitle() {
        return homeTitle;
    }

    @Override
    public By logoutButton() {
        return logoutButton;
    }
}

package locators.Android;

import org.openqa.selenium.By;
import locators.ILocators;

/**
 * AndroidLocators
 * ------------------------
 * Holds all Android-specific locators for the Login Page.
 * Locators are private fields for encapsulation.
 */
public class AndroidLocators implements ILocators {

    // Private locators
    private final By usernameField = By.id("com.example.myapp:id/et_username");
    private final By passwordField = By.id("com.example.myapp:id/et_password");
    private final By loginButton = By.id("com.example.myapp:id/btn_login");
    private final By homeTitle = By.id("com.example.myapp:id/tv_homeTitle");
    private final By logoutButton = By.id("com.example.myapp:id/btn_logout");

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

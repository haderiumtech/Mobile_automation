package locators;

import org.openqa.selenium.By;

/**
 * ILocators
 * ----------
 * This interface defines a common structure for page locators
 * across Android and iOS platforms.
 *
 * Each page will have its own Android/iOS locator class
 * implementing this interface.
 */
public interface ILocators {

    // Example shared elements (can vary per page)
    By usernameField();
    By passwordField();
    By loginButton();
    By homeTitle();
    By logoutButton();
}

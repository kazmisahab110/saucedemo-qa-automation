
package tests;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    @DisplayName("TC01 - Login with valid credentials")
    public void testValidLogin() {

        LoginPage loginPage =
            new LoginPage(driver, explicitWait);

        loginPage.login("standard_user", "secret_sauce");

        assertTrue(
            loginPage.isLoginSuccessful(),
            "User should reach the inventory page"
        );

        assertEquals(
            "Products",
            loginPage.getInventoryTitle(),
            "Inventory page title should be Products"
        );
    }

    @Test
    @DisplayName("TC02 - Login with invalid password")
    public void testInvalidPassword() {

        LoginPage loginPage =
            new LoginPage(driver, explicitWait);

        loginPage.login("standard_user", "wrong_password");

        assertTrue(
            loginPage.getErrorMessage()
                .contains("Username and password do not match"),
            "Invalid password error should be displayed"
        );
    }

    @Test
    @DisplayName("TC03 - Login with invalid username")
    public void testInvalidUsername() {

        LoginPage loginPage =
            new LoginPage(driver, explicitWait);

        loginPage.login("invalid_user", "secret_sauce");

        assertTrue(
            loginPage.getErrorMessage()
                .contains("Username and password do not match"),
            "Invalid username error should be displayed"
        );
    }

    @Test
    @DisplayName("TC04 - Login with empty credentials")
    public void testEmptyCredentials() {

        LoginPage loginPage =
            new LoginPage(driver, explicitWait);

        loginPage.login("", "");

        assertTrue(
            loginPage.getErrorMessage()
                .contains("Username is required"),
            "Username validation error should be displayed"
        );
    }

    @Test
    @DisplayName("TC05 - Login with locked-out user")
    public void testLockedOutUser() {

        LoginPage loginPage =
            new LoginPage(driver, explicitWait);

        loginPage.login("locked_out_user", "secret_sauce");

        assertTrue(
            loginPage.getErrorMessage()
                .contains("locked out"),
            "Locked-out user error should be displayed"
        );
    }
}


package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By usernameField =
        By.id("user-name");

    private final By passwordField =
        By.id("password");

    private final By loginButton =
        By.id("login-button");

    private final By errorMessage =
        By.cssSelector("[data-test='error']");

    private final By inventoryTitle =
        By.cssSelector("[data-test='title']");

    public LoginPage(WebDriver driver, int waitSeconds) {

        this.driver = driver;

        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(waitSeconds));
    }

    public void enterUsername(String username) {

        wait.until(ExpectedConditions
            .visibilityOfElementLocated(usernameField))
            .clear();

        driver.findElement(usernameField)
            .sendKeys(username);
    }

    public void enterPassword(String password) {

        driver.findElement(passwordField).clear();

        driver.findElement(passwordField)
            .sendKeys(password);
    }

    public void clickLogin() {

        wait.until(ExpectedConditions
            .elementToBeClickable(loginButton))
            .click();
    }

    public void login(String username, String password) {

        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {

        return wait.until(ExpectedConditions
            .visibilityOfElementLocated(errorMessage))
            .getText();
    }

    public boolean isLoginSuccessful() {

        return wait.until(ExpectedConditions
            .urlContains("inventory.html"));
    }

    public String getInventoryTitle() {

        return wait.until(ExpectedConditions
            .visibilityOfElementLocated(inventoryTitle))
            .getText();
    }
}

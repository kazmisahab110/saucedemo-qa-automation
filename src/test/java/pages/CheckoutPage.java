
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.math.BigDecimal;

public class CheckoutPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Customer information locators

    private final By firstNameInput =
        By.id("first-name");

    private final By lastNameInput =
        By.id("last-name");

    private final By postalCodeInput =
        By.id("postal-code");

    private final By continueButton =
        By.id("continue");

    private final By cancelButton =
        By.id("cancel");

    private final By errorMessage =
        By.cssSelector("[data-test='error']");

    // Checkout overview locators

    private final By subtotalLabel =
        By.cssSelector("[data-test='subtotal-label']");

    private final By taxLabel =
        By.cssSelector("[data-test='tax-label']");

    private final By totalLabel =
        By.cssSelector("[data-test='total-label']");

    private final By finishButton =
        By.id("finish");

    // Order completion locators

    private final By completeHeader =
        By.cssSelector("[data-test='complete-header']");

    private final By completeText =
        By.cssSelector("[data-test='complete-text']");

    private final By backHomeButton =
        By.id("back-to-products");

    // Constructor

    public CheckoutPage(WebDriver driver, int waitSeconds) {

        this.driver = driver;

        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(waitSeconds));
    }

    // Customer information methods

    private void enterText(By locator, String value) {

        WebElement input = wait.until(
            ExpectedConditions
                .visibilityOfElementLocated(locator));

        input.clear();
        input.sendKeys(value);
    }

    public void enterFirstName(String firstName) {

        enterText(firstNameInput, firstName);
    }

    public void enterLastName(String lastName) {

        enterText(lastNameInput, lastName);
    }

    public void enterPostalCode(String postalCode) {

        enterText(postalCodeInput, postalCode);
    }

    public void enterCustomerInformation(
            String firstName,
            String lastName,
            String postalCode) {

        enterFirstName(firstName);
        enterLastName(lastName);
        enterPostalCode(postalCode);
    }

    public void continueCheckout() {

        wait.until(ExpectedConditions
            .elementToBeClickable(continueButton))
            .click();
    }

    public String getErrorMessage() {

        return wait.until(ExpectedConditions
            .visibilityOfElementLocated(errorMessage))
            .getText();
    }

    public boolean isOverviewDisplayed() {

        return wait.until(ExpectedConditions
            .urlContains("checkout-step-two.html"));
    }

    public void cancelCheckout() {

        wait.until(ExpectedConditions
            .elementToBeClickable(cancelButton))
            .click();
    }

    // Financial validation methods

    private BigDecimal extractAmount(By locator) {

        String text = wait.until(ExpectedConditions
            .visibilityOfElementLocated(locator))
            .getText();

        String amount = text.substring(
            text.indexOf("$") + 1).trim();

        return new BigDecimal(amount);
    }

    public BigDecimal getSubtotal() {

        return extractAmount(subtotalLabel);
    }

    public BigDecimal getTax() {

        return extractAmount(taxLabel);
    }

    public BigDecimal getTotal() {

        return extractAmount(totalLabel);
    }

    // Order completion methods

    public void finishOrder() {

        wait.until(ExpectedConditions
            .elementToBeClickable(finishButton))
            .click();

        wait.until(ExpectedConditions
            .urlContains("checkout-complete.html"));
    }

    public String getConfirmationHeader() {

        return wait.until(ExpectedConditions
            .visibilityOfElementLocated(completeHeader))
            .getText();
    }

    public String getConfirmationMessage() {

        return wait.until(ExpectedConditions
            .visibilityOfElementLocated(completeText))
            .getText();
    }

    public boolean isOrderComplete() {

        return wait.until(ExpectedConditions
            .urlContains("checkout-complete.html"));
    }

    public void backToHome() {

        wait.until(ExpectedConditions
            .elementToBeClickable(backHomeButton))
            .click();

        wait.until(ExpectedConditions
            .urlContains("inventory.html"));
    }
}

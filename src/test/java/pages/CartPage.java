
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.math.BigDecimal;
import java.util.List;

public class CartPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Locators

    private final By cartList =
        By.cssSelector("[data-test='cart-list']");

    private final By cartItems =
        By.cssSelector("[data-test='inventory-item']");

    private final By itemName =
        By.cssSelector("[data-test='inventory-item-name']");

    private final By itemPrice =
        By.cssSelector("[data-test='inventory-item-price']");

    private final By itemQuantity =
        By.cssSelector("[data-test='item-quantity']");

    private final By removeButton =
        By.cssSelector("button[data-test^='remove-']");

    private final By continueShoppingButton =
        By.id("continue-shopping");

    private final By checkoutButton =
        By.id("checkout");

    // Constructor

    public CartPage(WebDriver driver, int waitSeconds) {

        this.driver = driver;

        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(waitSeconds));
    }

    // Cart information methods

    public List<WebElement> getCartItems() {

        wait.until(ExpectedConditions
            .visibilityOfElementLocated(cartList));

        return driver.findElements(cartItems);
    }

    public int getItemCount() {

        return getCartItems().size();
    }

    public List<String> getCartProductNames() {

        return getCartItems().stream()
            .map(item -> item.findElement(itemName))
            .map(WebElement::getText)
            .toList();
    }

    private WebElement findCartProduct(String name) {

        return getCartItems().stream()
            .filter(item -> item.findElement(itemName)
                .getText().equals(name))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                "Cart product not found: " + name));
    }

    public BigDecimal getCartProductPrice(String name) {

        String price = findCartProduct(name)
            .findElement(itemPrice)
            .getText();

        return new BigDecimal(
            price.replace("$", "").trim());
    }

    public int getProductQuantity(String name) {

        String quantity = findCartProduct(name)
            .findElement(itemQuantity)
            .getText();

        return Integer.parseInt(quantity);
    }

    public boolean isCartEmpty() {

        return getCartItems().isEmpty();
    }

    // Cart interaction methods

    public void removeProduct(String name) {

        WebElement item = findCartProduct(name);

        WebElement button =
            item.findElement(removeButton);

        wait.until(ExpectedConditions
            .elementToBeClickable(button))
            .click();

        // Wait until the removed product is no longer
        // present in the shopping cart.

        wait.withMessage(
            "Product was not removed from cart: " + name
        ).until(currentDriver -> {

            try {

                return currentDriver.findElements(cartItems)
                    .stream()
                    .noneMatch(cartItem -> cartItem
                        .findElement(itemName)
                        .getText()
                        .equals(name));

            } catch (StaleElementReferenceException e) {

                return false;
            }
        });
    }

    public void continueShopping() {

        wait.until(ExpectedConditions
            .elementToBeClickable(continueShoppingButton))
            .click();

        wait.until(ExpectedConditions
            .urlContains("inventory.html"));
    }

    public void proceedToCheckout() {

        wait.until(ExpectedConditions
            .elementToBeClickable(checkoutButton))
            .click();

        wait.until(ExpectedConditions
            .urlContains("checkout-step-one.html"));
    }
}

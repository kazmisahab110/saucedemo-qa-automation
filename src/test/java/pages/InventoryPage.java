
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.math.BigDecimal;
import java.util.List;

public class InventoryPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Inventory locators

    private final By inventoryItems =
        By.cssSelector("[data-test='inventory-item']");

    private final By productName =
        By.cssSelector("[data-test='inventory-item-name']");

    private final By productPrice =
        By.cssSelector("[data-test='inventory-item-price']");

    private final By sortDropdown =
        By.cssSelector("[data-test='product-sort-container']");

    // Shopping cart locators

    private final By cartBadge =
        By.cssSelector("[data-test='shopping-cart-badge']");

    private final By cartLink =
        By.cssSelector("[data-test='shopping-cart-link']");

    private final By addToCartButton =
        By.cssSelector("button[data-test^='add-to-cart-']");

    private final By removeButton =
        By.cssSelector("button[data-test^='remove-']");

    // Constructor

    public InventoryPage(WebDriver driver, int waitSeconds) {

        this.driver = driver;

        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(waitSeconds));
    }

    // Inventory methods

    public List<WebElement> getProducts() {

        return wait.until(ExpectedConditions
            .visibilityOfAllElementsLocatedBy(inventoryItems));
    }

    public int getProductCount() {

        return getProducts().size();
    }

    public List<String> getProductNames() {

        return getProducts()
            .stream()
            .map(product -> product.findElement(productName))
            .map(WebElement::getText)
            .toList();
    }

    public List<BigDecimal> getProductPrices() {

        return getProducts()
            .stream()
            .map(product -> product.findElement(productPrice))
            .map(WebElement::getText)
            .map(price -> price.replace("$", "").trim())
            .map(BigDecimal::new)
            .toList();
    }

    public void sortProducts(String option) {

        WebElement dropdown = wait.until(
            ExpectedConditions
                .elementToBeClickable(sortDropdown));

        Select select = new Select(dropdown);

        select.selectByValue(option);
    }

    public boolean hasValidProductInformation() {

        return getProducts().stream().allMatch(product -> {

            String name = product
                .findElement(productName).getText();

            String price = product
                .findElement(productPrice).getText();

            BigDecimal amount = new BigDecimal(
                price.replace("$", "").trim());

            return !name.isBlank()
                && amount.compareTo(BigDecimal.ZERO) > 0;
        });
    }

    // Product lookup methods

    private WebElement findProduct(String name) {

        return getProducts().stream()
            .filter(product -> product
                .findElement(productName)
                .getText()
                .equals(name))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException(
                "Product not found: " + name));
    }

    public BigDecimal getProductPrice(String name) {

        String price = findProduct(name)
            .findElement(productPrice)
            .getText();

        return new BigDecimal(
            price.replace("$", "").trim());
    }

    // Shopping cart methods

    public void addProductToCart(String name) {

        int previousCount = getCartCount();

        WebElement button =
            findProduct(name).findElement(addToCartButton);

        wait.until(ExpectedConditions
            .elementToBeClickable(button))
            .click();

        wait.withMessage(
            "Cart count did not increase after adding: " + name
        ).until(currentDriver ->
            getCartCount() == previousCount + 1
        );
}

    public void removeProductFromCart(String name) {

        int previousCount = getCartCount();

        WebElement button =
            findProduct(name).findElement(removeButton);

        wait.until(ExpectedConditions
            .elementToBeClickable(button))
            .click();

        wait.withMessage(
            "Cart count did not decrease after removing: " + name
        ).until(currentDriver ->
            getCartCount() == previousCount - 1
        );
}

    public int getCartCount() {

        List<WebElement> badges =
            driver.findElements(cartBadge);

        if (badges.isEmpty()) {
            return 0;
        }

        return Integer.parseInt(badges.get(0).getText());
    }

    public void openCart() {

        wait.until(ExpectedConditions
            .elementToBeClickable(cartLink))
            .click();

        wait.until(ExpectedConditions
            .urlContains("cart.html"));
    }
}

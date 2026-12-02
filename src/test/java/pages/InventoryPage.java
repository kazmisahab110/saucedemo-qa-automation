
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

    private final By inventoryItems =
        By.cssSelector("[data-test='inventory-item']");

    private final By productName =
        By.cssSelector("[data-test='inventory-item-name']");

    private final By productPrice =
        By.cssSelector("[data-test='inventory-item-price']");

    private final By sortDropdown =
        By.cssSelector("[data-test='product-sort-container']");

    public InventoryPage(WebDriver driver, int waitSeconds) {

        this.driver = driver;

        this.wait = new WebDriverWait(
            driver, Duration.ofSeconds(waitSeconds));
    }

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
}

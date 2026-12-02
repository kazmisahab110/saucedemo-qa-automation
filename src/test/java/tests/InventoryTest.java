
package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InventoryTest extends BaseTest {

    private InventoryPage inventoryPage;

    @BeforeEach
    public void loginBeforeTest() {

        LoginPage loginPage =
            new LoginPage(driver, explicitWait);

        loginPage.login("standard_user", "secret_sauce");

        assertTrue(loginPage.isLoginSuccessful());

        inventoryPage =
            new InventoryPage(driver, explicitWait);
    }

    @Test
    @DisplayName("TC06 - Verify six products are displayed")
    public void testProductCount() {

        assertEquals(
            6,
            inventoryPage.getProductCount(),
            "Inventory should display six products"
        );
    }

    @Test
    @DisplayName("TC07 - Sort prices low to high")
    public void testPriceLowToHigh() {

        List<BigDecimal> expected =
            new ArrayList<>(inventoryPage.getProductPrices());

        expected.sort(Comparator.naturalOrder());

        inventoryPage.sortProducts("lohi");

        List<BigDecimal> actual =
            inventoryPage.getProductPrices();

        assertEquals(
            expected,
            actual,
            "Prices should be sorted from low to high"
        );
    }

    @Test
    @DisplayName("TC08 - Sort prices high to low")
    public void testPriceHighToLow() {

        List<BigDecimal> expected =
            new ArrayList<>(inventoryPage.getProductPrices());

        expected.sort(Comparator.reverseOrder());

        inventoryPage.sortProducts("hilo");

        List<BigDecimal> actual =
            inventoryPage.getProductPrices();

        assertEquals(
            expected,
            actual,
            "Prices should be sorted from high to low"
        );
    }

    @Test
    @DisplayName("TC09 - Sort product names A to Z")
    public void testNameAscending() {

        List<String> expected =
            new ArrayList<>(inventoryPage.getProductNames());

        expected.sort(Comparator.naturalOrder());

        inventoryPage.sortProducts("az");

        List<String> actual =
            inventoryPage.getProductNames();

        assertEquals(
            expected,
            actual,
            "Product names should be sorted A to Z"
        );
    }

    @Test
    @DisplayName("TC10 - Sort product names Z to A")
    public void testNameDescending() {

        List<String> expected =
            new ArrayList<>(inventoryPage.getProductNames());

        expected.sort(Comparator.reverseOrder());

        inventoryPage.sortProducts("za");

        List<String> actual =
            inventoryPage.getProductNames();

        assertEquals(
            expected,
            actual,
            "Product names should be sorted Z to A"
        );
    }

    @Test
    @DisplayName("TC11 - Verify product names and prices")
    public void testProductInformation() {

        assertTrue(
            inventoryPage.hasValidProductInformation(),
            "Every product should have a name and positive price"
        );
    }
}

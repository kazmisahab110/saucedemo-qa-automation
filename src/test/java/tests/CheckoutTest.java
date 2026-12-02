
package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;
import pages.CheckoutPage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CheckoutTest extends BaseTest {

    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    private static final String BACKPACK =
        "Sauce Labs Backpack";

    private static final String BIKE_LIGHT =
        "Sauce Labs Bike Light";

    private static final String FIRST_NAME = "John";
    private static final String LAST_NAME = "Smith";
    private static final String POSTAL_CODE = "E2L 4L5";

    private static final BigDecimal TAX_RATE =
        new BigDecimal("0.08");

    @BeforeEach
    public void loginBeforeTest() {

        LoginPage loginPage =
            new LoginPage(driver, explicitWait);

        loginPage.login("standard_user", "secret_sauce");

        assertTrue(loginPage.isLoginSuccessful());

        inventoryPage =
            new InventoryPage(driver, explicitWait);

        cartPage =
            new CartPage(driver, explicitWait);

        checkoutPage =
            new CheckoutPage(driver, explicitWait);
    }

    // Reusable checkout preparation method

    private void startCheckout(String... products) {

        for (String product : products) {

            inventoryPage.addProductToCart(product);
        }

        inventoryPage.openCart();

        cartPage.proceedToCheckout();
    }

    // Reusable valid customer information method

    private void enterValidInformation() {

        checkoutPage.enterCustomerInformation(
            FIRST_NAME,
            LAST_NAME,
            POSTAL_CODE
        );
    }

    @Test
    @DisplayName("TC18 - Checkout with valid customer information")
    public void testValidCheckoutInformation() {

        startCheckout(BACKPACK);

        enterValidInformation();

        checkoutPage.continueCheckout();

        assertTrue(
            checkoutPage.isOverviewDisplayed(),
            "Valid information should open checkout overview"
        );
    }

    @Test
    @DisplayName("TC19 - Checkout without first name")
    public void testMissingFirstName() {

        startCheckout(BACKPACK);

        checkoutPage.enterCustomerInformation(
            "",
            LAST_NAME,
            POSTAL_CODE
        );

        checkoutPage.continueCheckout();

        assertTrue(
            checkoutPage.getErrorMessage()
                .contains("First Name is required"),
            "First name validation message should appear"
        );

        assertTrue(driver.getCurrentUrl()
            .contains("checkout-step-one.html"));
    }

    @Test
    @DisplayName("TC20 - Checkout without last name")
    public void testMissingLastName() {

        startCheckout(BACKPACK);

        checkoutPage.enterCustomerInformation(
            FIRST_NAME,
            "",
            POSTAL_CODE
        );

        checkoutPage.continueCheckout();

        assertTrue(
            checkoutPage.getErrorMessage()
                .contains("Last Name is required"),
            "Last name validation message should appear"
        );

        assertTrue(driver.getCurrentUrl()
            .contains("checkout-step-one.html"));
    }

    @Test
    @DisplayName("TC21 - Checkout without postal code")
    public void testMissingPostalCode() {

        startCheckout(BACKPACK);

        checkoutPage.enterCustomerInformation(
            FIRST_NAME,
            LAST_NAME,
            ""
        );

        checkoutPage.continueCheckout();

        assertTrue(
            checkoutPage.getErrorMessage()
                .contains("Postal Code is required"),
            "Postal code validation message should appear"
        );

        assertTrue(driver.getCurrentUrl()
            .contains("checkout-step-one.html"));
    }

    @Test
    @DisplayName("TC22 - Cancel checkout preserves cart")
    public void testCancelCheckout() {

        startCheckout(BACKPACK);

        checkoutPage.cancelCheckout();

        assertTrue(driver.getCurrentUrl()
            .contains("cart.html"));

        assertEquals(
            List.of(BACKPACK),
            cartPage.getCartProductNames(),
            "Cancelling checkout should preserve cart contents"
        );
    }

    @Test
    @DisplayName("TC23 - Verify checkout subtotal")
    public void testCheckoutSubtotal() {

        BigDecimal backpackPrice =
            inventoryPage.getProductPrice(BACKPACK);

        BigDecimal bikeLightPrice =
            inventoryPage.getProductPrice(BIKE_LIGHT);

        BigDecimal expectedSubtotal =
            backpackPrice.add(bikeLightPrice);

        startCheckout(BACKPACK, BIKE_LIGHT);

        enterValidInformation();

        checkoutPage.continueCheckout();

        assertTrue(checkoutPage.isOverviewDisplayed());

        BigDecimal actualSubtotal =
            checkoutPage.getSubtotal();

        assertEquals(
            0,
            expectedSubtotal.compareTo(actualSubtotal),
            "Subtotal should equal the sum of product prices"
        );
    }

    @Test
    @DisplayName("TC24 - Verify tax and total calculation")
    public void testTaxAndTotalCalculation() {

        BigDecimal expectedSubtotal =
            inventoryPage.getProductPrice(BACKPACK)
                .add(inventoryPage.getProductPrice(BIKE_LIGHT));

        startCheckout(BACKPACK, BIKE_LIGHT);

        enterValidInformation();

        checkoutPage.continueCheckout();

        assertTrue(checkoutPage.isOverviewDisplayed());

        BigDecimal expectedTax =
            expectedSubtotal.multiply(TAX_RATE)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal expectedTotal =
            expectedSubtotal.add(expectedTax);

        BigDecimal actualSubtotal =
            checkoutPage.getSubtotal();

        BigDecimal actualTax =
            checkoutPage.getTax();

        BigDecimal actualTotal =
            checkoutPage.getTotal();

        assertAll(
            "Verify checkout financial calculations",

            () -> assertEquals(
                0,
                expectedSubtotal.compareTo(actualSubtotal),
                "Subtotal calculation is incorrect"
            ),

            () -> assertEquals(
                0,
                expectedTax.compareTo(actualTax),
                "Tax calculation is incorrect"
            ),

            () -> assertEquals(
                0,
                expectedTotal.compareTo(actualTotal),
                "Total calculation is incorrect"
            )
        );
    }
}

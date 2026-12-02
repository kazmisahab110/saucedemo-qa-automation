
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

public class EndToEndTest extends BaseTest {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private CartPage cartPage;
    private CheckoutPage checkoutPage;

    private static final String BACKPACK =
        "Sauce Labs Backpack";

    private static final String BIKE_LIGHT =
        "Sauce Labs Bike Light";

    private static final String T_SHIRT =
        "Sauce Labs Bolt T-Shirt";

    private static final BigDecimal TAX_RATE =
        new BigDecimal("0.08");

    @BeforeEach
    public void initializePages() {

        loginPage =
            new LoginPage(driver, explicitWait);

        inventoryPage =
            new InventoryPage(driver, explicitWait);

        cartPage =
            new CartPage(driver, explicitWait);

        checkoutPage =
            new CheckoutPage(driver, explicitWait);
    }

    // Reusable login method

    private void loginAsStandardUser() {

        loginPage.login(
            "standard_user",
            "secret_sauce"
        );

        assertTrue(
            loginPage.isLoginSuccessful(),
            "User should successfully log in"
        );
    }

    // Reusable customer information method

    private void enterCustomerInformation() {

        checkoutPage.enterCustomerInformation(
            "John",
            "Smith",
            "E2L 4L5"
        );

        checkoutPage.continueCheckout();

        assertTrue(
            checkoutPage.isOverviewDisplayed(),
            "Checkout overview should be displayed"
        );
    }

    // Reusable financial verification method

    private void verifyFinancialCalculations(
            BigDecimal expectedSubtotal) {

        BigDecimal expectedTax =
            expectedSubtotal.multiply(TAX_RATE)
                .setScale(2, RoundingMode.HALF_UP);

        BigDecimal expectedTotal =
            expectedSubtotal.add(expectedTax);

        assertAll(
            "Verify order financial calculations",

            () -> assertEquals(
                0,
                expectedSubtotal.compareTo(
                    checkoutPage.getSubtotal()),
                "Incorrect subtotal"
            ),

            () -> assertEquals(
                0,
                expectedTax.compareTo(
                    checkoutPage.getTax()),
                "Incorrect tax"
            ),

            () -> assertEquals(
                0,
                expectedTotal.compareTo(
                    checkoutPage.getTotal()),
                "Incorrect order total"
            )
        );
    }

    // Reusable order completion verification

    private void verifyOrderCompletion() {

        checkoutPage.finishOrder();

        assertTrue(
            checkoutPage.isOrderComplete(),
            "Order should be completed successfully"
        );

        assertEquals(
            "Thank you for your order!",
            checkoutPage.getConfirmationHeader(),
            "Order confirmation header is incorrect"
        );

        assertFalse(
            checkoutPage.getConfirmationMessage()
                .isBlank(),
            "Order confirmation message should be displayed"
        );

        checkoutPage.backToHome();

        assertTrue(
            driver.getCurrentUrl()
                .contains("inventory.html"),
            "User should return to the inventory page"
        );

        assertEquals(
            0,
            inventoryPage.getCartCount(),
            "Cart should be empty after purchase"
        );

        inventoryPage.openCart();

        assertTrue(
            cartPage.isCartEmpty(),
            "No products should remain in the cart"
        );
    }

    @Test
    @DisplayName("TC25 - Complete single product purchase")
    public void testSingleProductPurchase() {

        // Step 1: Login

        loginAsStandardUser();

        // Step 2: Retrieve product price

        BigDecimal expectedPrice =
            inventoryPage.getProductPrice(BACKPACK);

        // Step 3: Add product to cart

        inventoryPage.addProductToCart(BACKPACK);

        assertEquals(
            1,
            inventoryPage.getCartCount()
        );

        // Step 4: Verify cart contents

        inventoryPage.openCart();

        assertAll(
            "Verify shopping cart",

            () -> assertEquals(
                1,
                cartPage.getItemCount()
            ),

            () -> assertEquals(
                List.of(BACKPACK),
                cartPage.getCartProductNames()
            ),

            () -> assertEquals(
                0,
                expectedPrice.compareTo(
                    cartPage.getCartProductPrice(BACKPACK))
            ),

            () -> assertEquals(
                1,
                cartPage.getProductQuantity(BACKPACK)
            )
        );

        // Step 5: Enter checkout information

        cartPage.proceedToCheckout();

        enterCustomerInformation();

        // Step 6: Verify financial calculations

        verifyFinancialCalculations(expectedPrice);

        // Step 7: Complete purchase

        verifyOrderCompletion();
    }

    @Test
    @DisplayName("TC26 - Complete multiple product purchase")
    public void testMultipleProductPurchase() {

        // Step 1: Login

        loginAsStandardUser();

        // Step 2: Define products

        List<String> products = List.of(
            BACKPACK,
            BIKE_LIGHT,
            T_SHIRT
        );

        BigDecimal expectedSubtotal =
            BigDecimal.ZERO;

        // Step 3: Calculate subtotal and add products

        for (String product : products) {

            expectedSubtotal =
                expectedSubtotal.add(
                    inventoryPage.getProductPrice(product));

            inventoryPage.addProductToCart(product);
        }

        assertEquals(
            products.size(),
            inventoryPage.getCartCount(),
            "Cart badge should match selected products"
        );

        // Step 4: Verify cart contents

        inventoryPage.openCart();

        assertEquals(
            products.size(),
            cartPage.getItemCount()
        );

        assertTrue(
            cartPage.getCartProductNames()
                .containsAll(products),
            "All selected products should appear in cart"
        );

        for (String product : products) {

            assertEquals(
                1,
                cartPage.getProductQuantity(product),
                "Incorrect quantity for " + product
            );
        }

        // Step 5: Enter checkout information

        cartPage.proceedToCheckout();

        enterCustomerInformation();

        // Step 6: Verify financial calculations

        verifyFinancialCalculations(expectedSubtotal);

        // Step 7: Complete purchase

        verifyOrderCompletion();
    }
}

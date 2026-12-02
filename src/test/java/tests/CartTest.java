
package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.InventoryPage;
import pages.CartPage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class CartTest extends BaseTest {

    private InventoryPage inventoryPage;
    private CartPage cartPage;

    private static final String BACKPACK =
        "Sauce Labs Backpack";

    private static final String BIKE_LIGHT =
        "Sauce Labs Bike Light";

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
    }

    @Test
    @DisplayName("TC12 - Add one product to cart")
    public void testAddSingleProduct() {

        inventoryPage.addProductToCart(BACKPACK);

        assertEquals(
            1,
            inventoryPage.getCartCount(),
            "Cart badge should display one item"
        );
    }

    @Test
    @DisplayName("TC13 - Add multiple products to cart")
    public void testAddMultipleProducts() {

        inventoryPage.addProductToCart(BACKPACK);
        inventoryPage.addProductToCart(BIKE_LIGHT);

        assertEquals(
            2,
            inventoryPage.getCartCount(),
            "Cart badge should display two items"
        );

        inventoryPage.openCart();

        assertEquals(2, cartPage.getItemCount());

        assertTrue(cartPage.getCartProductNames()
            .containsAll(List.of(BACKPACK, BIKE_LIGHT)));
    }

    @Test
    @DisplayName("TC14 - Remove product from inventory")
    public void testRemoveProductFromInventory() {

        inventoryPage.addProductToCart(BACKPACK);

        assertEquals(1, inventoryPage.getCartCount());

        inventoryPage.removeProductFromCart(BACKPACK);

        assertEquals(
            0,
            inventoryPage.getCartCount(),
            "Cart badge should disappear"
        );

        inventoryPage.openCart();

        assertTrue(cartPage.isCartEmpty());
    }

    @Test
    @DisplayName("TC15 - Verify cart product information")
    public void testCartProductInformation() {

        BigDecimal expectedPrice =
            inventoryPage.getProductPrice(BACKPACK);

        inventoryPage.addProductToCart(BACKPACK);

        inventoryPage.openCart();

        assertAll(
            "Verify cart product information",

            () -> assertEquals(
                List.of(BACKPACK),
                cartPage.getCartProductNames()
            ),

            () -> assertEquals(
                expectedPrice,
                cartPage.getCartProductPrice(BACKPACK)
            ),

            () -> assertEquals(
                1,
                cartPage.getProductQuantity(BACKPACK)
            )
        );
    }

    @Test
    @DisplayName("TC16 - Remove product from cart")
    public void testRemoveProductFromCart() {

        inventoryPage.addProductToCart(BACKPACK);
        inventoryPage.addProductToCart(BIKE_LIGHT);

        inventoryPage.openCart();

        cartPage.removeProduct(BACKPACK);

        assertEquals(
            List.of(BIKE_LIGHT),
            cartPage.getCartProductNames(),
            "Only the bike light should remain"
        );

        cartPage.removeProduct(BIKE_LIGHT);

        assertTrue(
            cartPage.isCartEmpty(),
            "Shopping cart should be empty"
        );
    }

    @Test
    @DisplayName("TC17 - Continue shopping preserves cart")
    public void testContinueShopping() {

        inventoryPage.addProductToCart(BACKPACK);

        inventoryPage.openCart();

        cartPage.continueShopping();

        assertTrue(
            driver.getCurrentUrl()
                .contains("inventory.html")
        );

        assertEquals(
            1,
            inventoryPage.getCartCount(),
            "Cart should preserve the existing product"
        );

        inventoryPage.openCart();

        assertEquals(
            List.of(BACKPACK),
            cartPage.getCartProductNames()
        );
    }
}

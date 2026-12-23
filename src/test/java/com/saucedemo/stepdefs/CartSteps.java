package com.saucedemo.stepdefs;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.InventoryPage;
import com.saucedemo.utils.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Connects English sentences in cart.feature to InventoryPage and CartPage.
 */
public class CartSteps {

    private final InventoryPage inventoryPage = new InventoryPage(DriverManager.getDriver());
    private final CartPage cartPage = new CartPage(DriverManager.getDriver());

    @When("I add {string} to the cart")
    public void iAddToTheCart(String productName) {
        inventoryPage.addProductToCart(productName);
    }

    @Then("the cart badge should show {string}")
    public void theCartBadgeShouldShow(String expectedCount) {
        assertEquals(expectedCount, inventoryPage.getCartBadgeCount(),
                "Cart badge count did not match");
    }

    @When("I open the shopping cart")
    public void iOpenTheShoppingCart() {
        inventoryPage.openCart();
    }

    @Then("the cart should contain {string}")
    public void theCartShouldContain(String productName) {
        assertTrue(cartPage.containsProduct(productName),
                "Expected cart to contain: " + productName);
    }

    @When("I remove {string} from the cart")
    public void iRemoveFromTheCart(String productName) {
        cartPage.removeProduct(productName);
    }

    @Then("the cart should not contain {string}")
    public void theCartShouldNotContain(String productName) {
        assertFalse(cartPage.containsProduct(productName),
                "Expected cart NOT to contain: " + productName);
    }
}

package com.saucedemo.stepdefs;

import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.utils.DriverManager;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Connects English sentences in checkout.feature to CartPage and CheckoutPage.
 */
public class CheckoutSteps {

    private final CartPage cartPage = new CartPage(DriverManager.getDriver());
    private final CheckoutPage checkoutPage = new CheckoutPage(DriverManager.getDriver());

    @When("I click the Checkout button")
    public void iClickTheCheckoutButton() {
        cartPage.clickCheckout();
    }

    @When("I enter checkout details first name {string}, last name {string}, and postal code {string}")
    public void iEnterCheckoutDetails(String firstName, String lastName, String postalCode) {
        checkoutPage.enterCustomerDetails(firstName, lastName, postalCode);
    }

    @When("I continue to the checkout overview page")
    public void iContinueToTheCheckoutOverviewPage() {
        checkoutPage.clickContinue();
    }

    @When("I finish the order")
    public void iFinishTheOrder() {
        checkoutPage.clickFinish();
    }

    @Then("I should see the order confirmation message {string}")
    public void iShouldSeeTheOrderConfirmationMessage(String expectedMessage) {
        assertEquals(expectedMessage, checkoutPage.getConfirmationMessage(),
                "Order confirmation message did not match");
    }
}

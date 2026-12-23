package com.saucedemo.stepdefs;

import com.saucedemo.pages.InventoryPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.utils.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Connects English sentences in login.feature to Java calls on Page Objects.
 */
public class LoginSteps {

    private final LoginPage loginPage = new LoginPage(DriverManager.getDriver());
    private final InventoryPage inventoryPage = new InventoryPage(DriverManager.getDriver());

    @Given("I am on the SauceDemo login page")
    public void iAmOnTheSauceDemoLoginPage() {
        loginPage.open();
    }

    @When("I log in with username {string} and password {string}")
    public void iLogInWithUsernameAndPassword(String username, String password) {
        loginPage.login(username, password);
    }

    @Then("I should be redirected to the Products page")
    public void iShouldBeRedirectedToTheProductsPage() {
        assertEquals("Products", inventoryPage.getPageTitle(),
                "Expected to land on the Products page after valid login");
    }

    @Then("I should see the login error message {string}")
    public void iShouldSeeTheLoginErrorMessage(String expectedError) {
        assertEquals(expectedError, loginPage.getErrorMessage(),
                "Login error message did not match");
    }
}

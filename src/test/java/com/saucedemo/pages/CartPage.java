package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

/**
 * Page Object for the Shopping Cart page.
 */
public class CartPage extends BasePage {

    private final By cartItemNames = By.cssSelector("[data-test='inventory-item-name']");
    private final By checkoutButton = By.id("checkout");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public List<String> getItemNames() {
        return driver.findElements(cartItemNames)
                .stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }

    public boolean containsProduct(String productName) {
        return getItemNames().contains(productName);
    }

    public void removeProduct(String productName) {
        // SauceDemo uses data-test IDs like: remove-sauce-labs-backpack
        String slug = productName.toLowerCase().replace(" ", "-");
        By removeButton = By.cssSelector("[data-test='remove-" + slug + "']");
        click(removeButton);
    }

    public void clickCheckout() {
        click(checkoutButton);
    }
}

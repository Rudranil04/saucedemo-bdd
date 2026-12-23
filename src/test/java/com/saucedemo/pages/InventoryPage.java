package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object for the Products (Inventory) page shown after login.
 */
public class InventoryPage extends BasePage {

    private final By pageTitle = By.cssSelector("[data-test='title']");
    private final By cartBadge = By.cssSelector("[data-test='shopping-cart-badge']");
    private final By cartLink = By.cssSelector("[data-test='shopping-cart-link']");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        return getText(pageTitle);
    }

    public void addProductToCart(String productName) {
        // SauceDemo uses data-test IDs like: add-to-cart-sauce-labs-backpack
        String slug = productName.toLowerCase().replace(" ", "-");
        By addButton = By.cssSelector("[data-test='add-to-cart-" + slug + "']");
        click(addButton);
    }

    public String getCartBadgeCount() {
        return getText(cartBadge);
    }

    public void openCart() {
        click(cartLink);
    }
}

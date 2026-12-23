@cart
Feature: Shopping Cart Management
  As a logged-in SauceDemo customer
  I want to add and remove products from my cart
  So that I only purchase the items I want

  Background:
    Given I am on the SauceDemo login page
    And I log in with username "standard_user" and password "secret_sauce"
    And I should be redirected to the Products page

  @smoke
  Scenario: Add two items to the cart and verify the cart badge
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Bike Light" to the cart
    Then the cart badge should show "2"
    When I open the shopping cart
    Then the cart should contain "Sauce Labs Backpack"
    And the cart should contain "Sauce Labs Bike Light"

  @regression
  Scenario: Remove an item from the shopping cart
    When I add "Sauce Labs Backpack" to the cart
    And I add "Sauce Labs Bike Light" to the cart
    And I open the shopping cart
    And I remove "Sauce Labs Backpack" from the cart
    Then the cart badge should show "1"
    And the cart should not contain "Sauce Labs Backpack"
    And the cart should contain "Sauce Labs Bike Light"

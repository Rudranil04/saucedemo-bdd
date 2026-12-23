@checkout
Feature: Checkout Flow
  As a logged-in SauceDemo customer
  I want to complete a purchase from my shopping cart
  So that I can place an order successfully

  Background:
    Given I am on the SauceDemo login page
    And I log in with username "standard_user" and password "secret_sauce"
    And I should be redirected to the Products page

  @smoke @regression
  Scenario: Complete checkout with one product
    When I add "Sauce Labs Backpack" to the cart
    And I open the shopping cart
    And I click the Checkout button
    And I enter checkout details first name "Asha", last name "Patel", and postal code "560001"
    And I continue to the checkout overview page
    And I finish the order
    Then I should see the order confirmation message "Thank you for your order!"

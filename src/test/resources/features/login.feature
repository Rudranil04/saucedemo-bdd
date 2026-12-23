@login
Feature: User Login
  As a SauceDemo customer
  I want to log in with my account credentials
  So that I can browse and buy products

  Background:
    Given I am on the SauceDemo login page

  @smoke
  Scenario: Successful login with valid credentials
    When I log in with username "standard_user" and password "secret_sauce"
    Then I should be redirected to the Products page

  @regression
  Scenario Outline: Unsuccessful login with invalid or locked credentials
    When I log in with username "<username>" and password "<password>"
    Then I should see the login error message "<expected_error>"

    Examples:
      | username        | password     | expected_error                                                            |
      | locked_out_user | secret_sauce | Epic sadface: Sorry, this user has been locked out.                       |
      | standard_user   | wrong_pass   | Epic sadface: Username and password do not match any user in this service |
      |                 | secret_sauce | Epic sadface: Username is required                                        |

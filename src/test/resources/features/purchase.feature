Feature: Complete purchase on SauceDemo

  Scenario: Standard user completes a purchase with two products
    Given the user is on the SauceDemo login page
    When the user logs in with valid credentials
    And the user adds two products to the cart
    And the user navigates to the shopping cart
    And the user proceeds to checkout
    And the user fills the checkout information
    And the user completes the purchase
    Then the user should see the confirmation message "THANK YOU FOR YOUR ORDER"

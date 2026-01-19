Feature: Place an order

  Scenario: Using default payment option
    Given I'm not a customer
    And my billing details are
    |firstname|lastname|country           |address_line1    |city |state|zip  |email              |
    |demo     |user    |United States (US)|6300 spring Creek|plano|Texas|75024|askohmdch@gmail.com|
    And I have product to the cart
    And I'm on the checkout page
    When I provide billing details
    And I place an order
    Then The order should be placed successfully

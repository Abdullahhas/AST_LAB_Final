Feature: Shopping Cart Management
  As a customer shopping online
  I want to add, update, and remove items in my shopping cart
  So that my subtotal, shipping, and total are calculated accurately

  Scenario: Add a single item to the cart
    Given the customer has an empty cart
    When the customer adds 2 of "Pen" to the cart
    Then the cart should contain 2 of "Pen"
    And the cart subtotal should be 4.00

  Scenario: Add the same item twice increases its quantity
    Given the customer has an empty cart
    When the customer adds 2 of "Notebook" to the cart
    And the customer adds 3 of "Notebook" to the cart
    Then the cart should contain 5 of "Notebook"
    And the cart subtotal should be 25.00

  Scenario: Remove an item from the cart
    Given the customer has an empty cart
    When the customer adds 1 of "Backpack" to the cart
    And the customer adds 2 of "Pen" to the cart
    And the customer removes "Backpack" from the cart
    Then the cart should contain 2 of "Pen"
    And the cart subtotal should be 4.00

  Scenario: Empty cart total is zero
    Given the customer has an empty cart
    Then the cart subtotal should be 0.00
    And the shipping cost should be 0.00
    And the final total should be 0.00

  Scenario: Subtotal of mixed items in the cart
    Given the customer has an empty cart
    When the customer adds 2 of "Pen" to the cart
    And the customer adds 3 of "Notebook" to the cart
    And the customer adds 1 of "Backpack" to the cart
    Then the cart subtotal should be 59.00

  Scenario: Shipping is charged when discounted subtotal is under 50 dollars
    Given the customer has an empty cart
    When the customer adds 1 of "Backpack" to the cart
    Then the cart subtotal should be 40.00
    And the shipping cost should be 5.00
    And the final total should be 45.00

  Scenario: Shipping is free when discounted subtotal is 50 dollars or more
    Given the customer has an empty cart
    When the customer adds 1 of "Headphones" to the cart
    Then the cart subtotal should be 60.00
    And the shipping cost should be 0.00
    And the final total should be 60.00

  Scenario: Refuse adding an item with quantity zero
    Given the customer has an empty cart
    When the customer tries to add 0 of "Pen" to the cart
    Then the cart should reject the action with error "Quantity must be at least 1"
    But the cart should remain empty

  Scenario: Refuse adding an eleventh unit of the same item
    Given the customer has an empty cart
    When the customer adds 10 of "Pen" to the cart
    And the customer tries to add 1 of "Pen" to the cart
    Then the cart should reject the action with error "Maximum 10 of any one item allowed"
    And the cart should contain 10 of "Pen"

  Scenario: Removed item must not appear in the cart
    Given the customer has an empty cart
    When the customer adds 1 of "Headphones" to the cart
    And the customer removes "Headphones" from the cart
    Then "Headphones" must not appear in the cart
    But the cart should remain empty
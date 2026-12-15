Feature: Shopping Cart Management
  As a customer shopping online
  I want to add, update, and remove items in my shopping cart
  So that my subtotal, shipping, and total are calculated accurately

  Background:
    Given the customer has an empty cart

  Rule: Customers can add, combine, and remove valid items in the cart

    @smoke @regression
    Scenario: Add a single item to the cart
      When the customer adds 2 of "Pen" to the cart
      Then the cart should contain 2 of "Pen"
      And the cart subtotal should be 4.00

    @regression
    Scenario: Add the same item twice increases its quantity
      When the customer adds 2 of "Notebook" to the cart
      And the customer adds 3 of "Notebook" to the cart
      Then the cart should contain 5 of "Notebook"
      And the cart subtotal should be 25.00

    @smoke @regression
    Scenario: Remove an item from the cart
      When the customer adds 1 of "Backpack" to the cart
      And the customer adds 2 of "Pen" to the cart
      And the customer removes "Backpack" from the cart
      Then the cart should contain 2 of "Pen"
      And the cart subtotal should be 4.00

    @regression
    Scenario: Empty cart total is zero
      Then the cart subtotal should be 0.00
      And the shipping cost should be 0.00
      And the final total should be 0.00

    @regression
    Scenario: Subtotal of mixed items in the cart
      When the customer adds 2 of "Pen" to the cart
      And the customer adds 3 of "Notebook" to the cart
      And the customer adds 1 of "Backpack" to the cart
      Then the cart subtotal should be 59.00

    @smoke @regression
    Scenario: Add multiple items at once using a data table
      When the customer adds the following items to the cart:
        | item       | quantity |
        | Pen        | 3        |
        | Notebook   | 2        |
        | Backpack   | 1        |
        | Headphones | 1        |
      Then the cart should contain 3 of "Pen"
      And the cart should contain 2 of "Notebook"
      And the cart subtotal should be 116.00
      And the shipping cost should be 0.00
      And the final total should be 116.00

  Rule: Shipping fees and discount codes follow threshold rules

    @smoke @regression
    Scenario: Shipping is charged when discounted subtotal is under 50 dollars
      When the customer adds 1 of "Backpack" to the cart
      Then the cart subtotal should be 40.00
      And the shipping cost should be 5.00
      And the final total should be 45.00

    @smoke @regression
    Scenario: Shipping is free when discounted subtotal is 50 dollars or more
      When the customer adds 1 of "Headphones" to the cart
      Then the cart subtotal should be 60.00
      And the shipping cost should be 0.00
      And the final total should be 60.00

    @regression
    Scenario Outline: Discount codes and shipping boundary calculations
      When the customer adds <backpacks> of "Backpack" and <pens> of "Pen" and <notebooks> of "Notebook"
      And the customer applies discount code "<code>"
      Then the outcome should be "<status>" with total <expectedTotal>

      Examples:
        | backpacks | pens | notebooks | code   | status                                     | expectedTotal |
        | 1         | 2    | 1         | NONE   | OK                                         | 54.00         |
        | 0         | 0    | 10        | NONE   | OK                                         | 50.00         |
        | 1         | 5    | 0         | SAVE10 | OK                                         | 50.00         |
        | 2         | 7    | 1         | SAVE20 | SAVE20 requires a subtotal of $100 or more | 99.00         |
        | 2         | 10   | 0         | SAVE20 | OK                                         | 80.00         |
        | 1         | 0    | 0         | FAKE50 | Invalid code                               | 45.00         |

    @regression
    Scenario: Verify formatted money amounts using custom parameter type
      When the customer adds 1 of "Backpack" to the cart
      Then the formatted subtotal should be $40.00
      And the formatted total should be $45.00

  Rule: Invalid quantities, unknown items, and invalid removals are rejected

    @negative @regression
    Scenario: Refuse adding an item with quantity zero
      When the customer tries to add 0 of "Pen" to the cart
      Then the cart should reject the action with error "Quantity must be at least 1"
      But the cart should remain empty

    @negative @regression
    Scenario: Refuse adding an eleventh unit of the same item
      When the customer adds 10 of "Pen" to the cart
      And the customer tries to add 1 of "Pen" to the cart
      Then the cart should reject the action with error "Maximum 10 of any one item allowed"
      And the cart should contain 10 of "Pen"

    @negative @regression
    Scenario: Removed item must not appear in the cart
      When the customer adds 1 of "Headphones" to the cart
      And the customer removes "Headphones" from the cart
      Then "Headphones" must not appear in the cart
      But the cart should remain empty

    @negative @regression
    Scenario: Refuse adding an unknown item to the cart
      When the customer tries to add 1 of "Laptop" to the cart
      Then the cart should reject the action with error "Unknown item: Laptop"
      But the cart should remain empty
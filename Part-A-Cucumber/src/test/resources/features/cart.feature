
@regression
Feature: Shopping Cart Management
  As a customer
  I want to manage products in my shopping cart
  So that I can purchase items with correct prices and shipping

  Background:
    Given an empty cart

  @smoke
  Scenario: Add one item to the cart
    When the customer adds 1 of "Pen"
    Then the quantity of "Pen" should be 1
    And the cart should contain "Pen"
    And the subtotal should be 2.0

  @smoke
  Scenario: Add the same item twice
    When the customer adds 2 of "Pen"
    And the customer adds 3 of "Pen"
    Then the quantity of "Pen" should be 5
    And the cart should contain "Pen"
    And the subtotal should be 10.0

  Scenario: Remove an item from the cart
    When the customer adds 1 of "Notebook"
    And the customer removes "Notebook"
    Then the quantity of "Notebook" should be 0
    And the total should be 0.0
    But the cart should not contain "Notebook"

  @smoke
  Scenario: Calculate empty cart total
    Then the subtotal should be 0.0
    And the shipping should be 0.0
    And the total should be 0.0

  Scenario: Calculate subtotal of mixed items
    When the customer adds 2 of "Pen"
    And the customer adds 3 of "Notebook"
    Then the subtotal should be 19.0

  Scenario: Charge shipping below 50 dollars
    When the customer adds 1 of "Backpack"
    Then the shipping should be 5.0
    And the total should be 45.0

  Scenario: Provide free shipping above 50 dollars
    When the customer adds 1 of "Headphones"
    Then the shipping should be 0.0
    And the total should be 60.0

  @negative
  Scenario: Reject zero quantity
    When the customer tries to add 0 of "Pen"
    Then the error message should be "Quantity must be at least 1"
    And the cart should not contain "Pen"

  @negative
  Scenario: Reject adding an eleventh unit
    When the customer adds 10 of "Notebook"
    And the customer tries to add 1 of "Notebook"
    Then the error message should be "Maximum quantity is 10 per item"
    And the quantity of "Notebook" should be 10

  @negative
  Scenario: Removed item must not exist in the cart
    When the customer adds 1 of "Pen"
    And the customer adds 1 of "Notebook"
    And the customer removes "Pen"
    Then the cart should contain "Notebook"
    But the cart should not contain "Pen"

  Scenario Outline: Verify discounts and shipping boundaries
    Given a cart containing <pens> pens, <notebooks> notebooks, <backpacks> backpacks and <headphones> headphones
    When the customer chooses discount "<code>"
    Then the discount result should be "<result>"
    And the discounted subtotal should be <discounted>
    And the shipping charge should be <shipping>

    Examples:
      | pens | notebooks | backpacks | headphones | code    | result       | discounted | shipping |
      | 0    | 0         | 0         | 1          | SAVE10  | No error     | $54.00     | $0.00    |
      | 2    | 7         | 0         | 1          | SAVE20  | No error     | $99.00     | $0.00    |
      | 0    | 0         | 1         | 1          | SAVE20  | No error     | $80.00     | $0.00    |
      | 0    | 0         | 1         | 0          | WRONG   | Invalid code | $40.00     | $5.00    |
      | 2    | 1         | 1         | 0          | NONE    | No error     | $49.00     | $5.00    |
      | 0    | 2         | 1         | 0          | NONE    | No error     | $50.00     | $0.00    |
      | 5    | 1         | 1         | 0          | SAVE10  | No error     | $49.50     | $5.00    |
      | 3    | 2         | 1         | 0          | SAVE10  | No error     | $50.40     | $0.00    |

  Scenario: Add multiple items using a data table
    When the customer adds these items
      | item       | quantity |
      | Pen        | 2        |
      | Notebook   | 3        |
      | Backpack   | 1        |
    Then the quantity of "Pen" should be 2
    And the quantity of "Notebook" should be 3
    And the quantity of "Backpack" should be 1
    And the subtotal should be 59.0
    And the shipping should be 0.0
    And the total should be 59.0

  @negative
  Scenario: Reject an invalid discount code
    When the customer adds 1 of "Backpack"
    And the customer chooses discount "INVALID"
    Then the error message should be "Invalid code"
    And the total should be 45.0

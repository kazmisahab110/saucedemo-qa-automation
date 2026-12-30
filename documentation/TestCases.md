# Automated Test Case Specifications — SauceDemo

## 1. Document Information

| Field                      | Details                           |
| -------------------------- | --------------------------------- |
| Project                    | SauceDemo QA Automation Portfolio |
| Application                | Swag Labs / SauceDemo             |
| Application URL            | https://www.saucedemo.com/        |
| Tester                     | Syed Owais Haider Kazmi           |
| Document Version           | 1.0                               |
| Testing Period             | December 2026                     |
| Testing Framework          | Selenium WebDriver and JUnit 5    |
| Programming Language       | Java 21                           |
| Design Pattern             | Page Object Model                 |
| Total Automated Test Cases | 26                                |

## 2. Purpose

This document defines the automated functional and
regression test cases implemented for the SauceDemo
QA Automation Portfolio project.

Each test case includes a unique identifier, objective,
priority, preconditions, test data, execution steps
and expected results.

The test cases cover authentication, inventory,
product sorting, shopping cart operations, checkout
validation, financial calculations and complete
end-to-end purchase workflows.

Manual exploratory test cases and defect-specific
investigations are documented separately in
ExploratoryTesting.md and BugReports.md.

## 3. Test Environment

| Component           | Configuration                        |
| ------------------- | ------------------------------------ |
| Operating System    | Windows 11                           |
| Browsers            | Chrome, Firefox and Edge             |
| Browser Execution   | Headed and headless                  |
| Desktop Window Size | 1920 x 1080                          |
| Java                | Java 21                              |
| Automation Tool     | Selenium WebDriver                   |
| Test Framework      | JUnit 5                              |
| Build Tool          | Apache Maven                         |
| Configuration       | src/test/resources/config.properties |

## 4. Common Test Data

### 4.1 Authentication

| Field           | Value           |
| --------------- | --------------- |
| Valid Username  | standard_user   |
| Locked Username | locked_out_user |
| Valid Password  | secret_sauce    |

Invalid credentials are supplied where required
by negative authentication scenarios.

All valid credentials are publicly available
SauceDemo demonstration credentials.

### 4.2 Product Reference Data

| Product                           | Reference Price |
| --------------------------------- | --------------: |
| Sauce Labs Backpack               |          $29.99 |
| Sauce Labs Bike Light             |           $9.99 |
| Sauce Labs Bolt T-Shirt           |          $15.99 |
| Sauce Labs Fleece Jacket          |          $49.99 |
| Sauce Labs Onesie                 |           $7.99 |
| Test.allTheThings() T-Shirt (Red) |          $15.99 |

### 4.3 Checkout Information

| Field       | Value   |
| ----------- | ------- |
| First Name  | John    |
| Last Name   | Smith   |
| Postal Code | E2L 4L5 |

The checkout information represents fictional
demonstration test data.

### 4.4 Financial Calculations

The observed SauceDemo tax rate is 8%.

Expected financial calculations:

- Subtotal = Sum of product prices multiplied by quantities.
- Tax = Subtotal multiplied by 0.08, rounded to two decimal places.
- Total = Subtotal plus rounded tax.

The tax rate is based on observed application
behaviour rather than a formal business requirement
or real-world tax regulation.

## 5. Common Preconditions

Unless otherwise specified:

- SauceDemo is accessible.
- The configured browser is available.
- Java and Maven are correctly configured.
- WebDriver initialization is successful.
- A fresh browser session is established.
- The application begins in the expected initial state.
- The standard_user account is used for authenticated tests.

Authentication tests begin on the login page.

Inventory, shopping cart, checkout and end-to-end
tests authenticate using valid demonstration credentials
as part of their setup or execution.

Browser resources are released after test execution.

## 6. Test Case Register

| Test ID | Test Case                         | Module         | Priority |
| ------- | --------------------------------- | -------------- | -------- |
| TC-01   | Valid login                       | Authentication | P1       |
| TC-02   | Incorrect password                | Authentication | P1       |
| TC-03   | Invalid username                  | Authentication | P1       |
| TC-04   | Empty login credentials           | Authentication | P1       |
| TC-05   | Locked account login              | Authentication | P1       |
| TC-06   | Verify inventory product count    | Inventory      | P1       |
| TC-07   | Sort prices low to high           | Inventory      | P2       |
| TC-08   | Sort prices high to low           | Inventory      | P2       |
| TC-09   | Sort names A to Z                 | Inventory      | P2       |
| TC-10   | Sort names Z to A                 | Inventory      | P2       |
| TC-11   | Verify product names and prices   | Inventory      | P2       |
| TC-12   | Add a single product              | Shopping Cart  | P1       |
| TC-13   | Add multiple products             | Shopping Cart  | P1       |
| TC-14   | Remove product from inventory     | Shopping Cart  | P2       |
| TC-15   | Verify cart product information   | Shopping Cart  | P1       |
| TC-16   | Remove product from cart          | Shopping Cart  | P1       |
| TC-17   | Continue shopping and retain cart | Shopping Cart  | P2       |
| TC-18   | Submit valid checkout information | Checkout       | P1       |
| TC-19   | Missing First Name validation     | Checkout       | P1       |
| TC-20   | Missing Last Name validation      | Checkout       | P1       |
| TC-21   | Missing Postal Code validation    | Checkout       | P1       |
| TC-22   | Cancel checkout                   | Checkout       | P2       |
| TC-23   | Verify checkout subtotal          | Checkout       | P1       |
| TC-24   | Verify checkout tax and total     | Checkout       | P1       |
| TC-25   | Complete single-product purchase  | End-to-End     | P1       |
| TC-26   | Complete multi-product purchase   | End-to-End     | P1       |

Priority classifications are proposed test
execution priorities based on workflow importance.

---

## 7. Authentication Test Cases

Automation class:

`src/test/java/tests/LoginTest.java`

### TC-01: Verify Successful Login

- **Module:** Authentication
- **Priority:** P1
- **Test Type:** Positive / Functional
- **Automation Status:** Implemented

#### Objective

Verify that a user with valid credentials can
successfully access the inventory page.

#### Test Data

- Username: standard_user
- Password: secret_sauce

#### Steps

1. Open SauceDemo.
2. Enter the valid username.
3. Enter the valid password.
4. Click Login.

#### Expected Result

Authentication succeeds and the inventory page
is displayed.

---

### TC-02: Verify Login with Incorrect Password

- **Module:** Authentication
- **Priority:** P1
- **Test Type:** Negative / Functional
- **Automation Status:** Implemented

#### Objective

Verify that authentication is rejected when a
valid username is supplied with an incorrect password.

#### Test Data

- Username: standard_user
- Password: Incorrect password

#### Steps

1. Open the login page.
2. Enter the valid username.
3. Enter an incorrect password.
4. Click Login.

#### Expected Result

Authentication fails and an appropriate
invalid credentials error is displayed.

The user does not gain access to the inventory page.

---

### TC-03: Verify Login with Invalid Username

- **Module:** Authentication
- **Priority:** P1
- **Test Type:** Negative / Functional
- **Automation Status:** Implemented

#### Objective

Verify that an unrecognized username cannot
successfully authenticate.

#### Test Data

- Username: Invalid username
- Password: secret_sauce

#### Steps

1. Open the login page.
2. Enter an invalid username.
3. Enter the demonstration password.
4. Click Login.

#### Expected Result

Authentication fails and an appropriate
invalid credentials error is displayed.

---

### TC-04: Verify Login with Empty Credentials

- **Module:** Authentication
- **Priority:** P1
- **Test Type:** Negative / Validation
- **Automation Status:** Implemented

#### Objective

Verify that mandatory login information
is validated.

#### Test Data

- Username: Empty
- Password: Empty

#### Steps

1. Open the login page.
2. Leave both credential fields empty.
3. Click Login.

#### Expected Result

Authentication is rejected.

A required username validation message
is displayed.

---

### TC-05: Verify Locked Account Login

- **Module:** Authentication
- **Priority:** P1
- **Test Type:** Negative / Functional
- **Automation Status:** Implemented

#### Objective

Verify that a locked account cannot
access the inventory page.

#### Test Data

- Username: locked_out_user
- Password: secret_sauce

#### Steps

1. Open the login page.
2. Enter the locked account username.
3. Enter the valid demonstration password.
4. Click Login.

#### Expected Result

Authentication is rejected and an error
indicating that the user is locked out
is displayed.

---

## 8. Inventory Test Cases

Automation class:

`src/test/java/tests/InventoryTest.java`

### TC-06: Verify Inventory Product Count

- **Module:** Inventory
- **Priority:** P1
- **Test Type:** Positive / Functional
- **Automation Status:** Implemented

#### Objective

Verify that the expected number of products
is available on the inventory page.

#### Preconditions

Successfully authenticated as standard_user.

#### Steps

1. Navigate to the inventory page.
2. Retrieve the displayed inventory products.
3. Count the available product entries.

#### Expected Result

Exactly six inventory products are displayed.

---

### TC-07: Verify Price Sorting Low to High

- **Module:** Inventory
- **Priority:** P2
- **Test Type:** Functional / Sorting
- **Automation Status:** Implemented

#### Objective

Verify that products can be sorted by price
in ascending order.

#### Steps

1. Open the inventory page.
2. Select Price (low to high).
3. Retrieve the displayed product prices.
4. Compare the displayed order with ascending
   numerical order.

#### Expected Result

Product prices are displayed in
non-decreasing numerical order.

Expected reference sequence:

$7.99, $9.99, $15.99, $15.99, $29.99, $49.99.

---

### TC-08: Verify Price Sorting High to Low

- **Module:** Inventory
- **Priority:** P2
- **Test Type:** Functional / Sorting
- **Automation Status:** Implemented

#### Objective

Verify that products can be sorted by price
in descending order.

#### Steps

1. Open the inventory page.
2. Select Price (high to low).
3. Retrieve the displayed product prices.
4. Compare the displayed order with descending
   numerical order.

#### Expected Result

Product prices are displayed in
non-increasing numerical order.

Expected reference sequence:

$49.99, $29.99, $15.99, $15.99, $9.99, $7.99.

---

### TC-09: Verify Product Name Sorting A to Z

- **Module:** Inventory
- **Priority:** P2
- **Test Type:** Functional / Sorting
- **Automation Status:** Implemented

#### Objective

Verify that product names are displayed
in ascending alphabetical order.

#### Steps

1. Open the inventory page.
2. Select Name (A to Z).
3. Retrieve the displayed product names.
4. Compare the displayed order with ascending
   alphabetical order.

#### Expected Result

Product names are displayed in ascending
alphabetical order.

#### Coverage Note

The inventory page normally begins in A-to-Z order.

Selecting the default option verifies the resulting
order but may not independently demonstrate a
transition from another sorting option.

A stronger regression scenario would first select
Z-to-A and then return to A-to-Z.

---

### TC-10: Verify Product Name Sorting Z to A

- **Module:** Inventory
- **Priority:** P2
- **Test Type:** Functional / Sorting
- **Automation Status:** Implemented

#### Objective

Verify that product names can be sorted
in descending alphabetical order.

#### Steps

1. Open the inventory page.
2. Select Name (Z to A).
3. Retrieve the displayed product names.
4. Compare the displayed order with descending
   alphabetical order.

#### Expected Result

Product names are displayed in descending
alphabetical order.

---

### TC-11: Verify Product Names and Prices

- **Module:** Inventory
- **Priority:** P2
- **Test Type:** Functional / Data Validation
- **Automation Status:** Implemented

#### Objective

Verify that inventory products contain
basic valid name and price information.

#### Steps

1. Open the inventory page.
2. Retrieve the displayed product names.
3. Retrieve the displayed product prices.
4. Verify that product names are not blank.
5. Verify that product prices are positive.

#### Expected Result

Every tested inventory product has a
non-empty name and a price greater than zero.

#### Coverage Note

This test verifies basic data validity.

It does not independently establish that every
displayed price matches an authoritative
product pricing record.

Detailed price consistency investigations
are documented in BUG-012.

---

## 9. Shopping Cart Test Cases

Automation class:

`src/test/java/tests/CartTest.java`

### TC-12: Verify Adding a Single Product

- **Module:** Shopping Cart
- **Priority:** P1
- **Test Type:** Positive / Functional
- **Automation Status:** Implemented

#### Objective

Verify that an individual inventory product
can be added to the shopping cart.

#### Preconditions

The shopping cart is initially empty.

#### Steps

1. Open the inventory page.
2. Select an available product.
3. Click Add to cart.
4. Verify the updated shopping cart count.

#### Expected Result

The selected product is successfully added.

The shopping cart count indicates one product.

---

### TC-13: Verify Adding Multiple Products

- **Module:** Shopping Cart
- **Priority:** P1
- **Test Type:** Positive / Functional
- **Automation Status:** Implemented

#### Objective

Verify that multiple different products
can be added to the shopping cart.

#### Preconditions

The shopping cart is initially empty.

#### Steps

1. Open the inventory page.
2. Add multiple distinct products.
3. Verify the shopping cart count.
4. Inspect the resulting shopping cart state.

#### Expected Result

The selected products are successfully added.

The shopping cart count matches the number
of products added.

---

### TC-14: Verify Removing a Product from Inventory

- **Module:** Shopping Cart
- **Priority:** P2
- **Test Type:** Functional
- **Automation Status:** Implemented

#### Objective

Verify that an added product can be removed
directly from the inventory page.

#### Steps

1. Open the inventory page.
2. Add a product to the shopping cart.
3. Click the corresponding Remove button.
4. Verify the updated shopping cart count.

#### Expected Result

The selected product is removed.

The shopping cart count decreases accordingly.

When the cart becomes empty, no remaining
product count should be displayed.

---

### TC-15: Verify Shopping Cart Product Information

- **Module:** Shopping Cart
- **Priority:** P1
- **Test Type:** Functional / Data Validation
- **Automation Status:** Implemented

#### Objective

Verify that the shopping cart displays
the correct information for an added product.

#### Steps

1. Open the inventory page.
2. Select a product and record its name and price.
3. Add the product to the shopping cart.
4. Open the shopping cart.
5. Verify the displayed product name.
6. Verify the displayed product price.
7. Verify the displayed quantity.

#### Expected Result

The cart displays the selected product
with the expected name, price and quantity.

For a single addition, the quantity is one.

---

### TC-16: Verify Removing a Product from the Cart

- **Module:** Shopping Cart
- **Priority:** P1
- **Test Type:** Functional
- **Automation Status:** Implemented

#### Objective

Verify that an added product can be removed
from the shopping cart page.

#### Steps

1. Add a product to the shopping cart.
2. Open the shopping cart.
3. Locate the added product.
4. Click Remove.
5. Verify the resulting cart contents.

#### Expected Result

The removed product is no longer present
in the shopping cart.

The cart state reflects the removal.

---

### TC-17: Verify Continue Shopping Retains Cart

- **Module:** Shopping Cart
- **Priority:** P2
- **Test Type:** Functional / Navigation
- **Automation Status:** Implemented

#### Objective

Verify that returning to the inventory page
does not unexpectedly remove cart contents.

#### Steps

1. Add a product to the shopping cart.
2. Open the shopping cart.
3. Click Continue Shopping.
4. Verify that the inventory page is displayed.
5. Verify that the previously added product
   remains associated with the cart.

#### Expected Result

The application returns to the inventory page.

The shopping cart retains its previously
added product.

---

## 10. Checkout Test Cases

Automation class:

`src/test/java/tests/CheckoutTest.java`

### TC-18: Verify Valid Checkout Information

- **Module:** Checkout
- **Priority:** P1
- **Test Type:** Positive / Functional
- **Automation Status:** Implemented

#### Objective

Verify that valid checkout information
allows progression to the checkout overview.

#### Test Data

- First Name: John
- Last Name: Smith
- Postal Code: E2L 4L5

#### Steps

1. Add a product to the shopping cart.
2. Open the shopping cart.
3. Click Checkout.
4. Enter valid First Name.
5. Enter valid Last Name.
6. Enter valid Postal Code.
7. Click Continue.

#### Expected Result

The checkout information is accepted.

The checkout overview page is displayed.

---

### TC-19: Verify Missing First Name Validation

- **Module:** Checkout
- **Priority:** P1
- **Test Type:** Negative / Validation
- **Automation Status:** Implemented

#### Test Data

- First Name: Empty
- Last Name: Smith
- Postal Code: E2L 4L5

#### Steps

1. Add a product to the shopping cart.
2. Navigate to checkout information.
3. Leave First Name empty.
4. Enter Last Name and Postal Code.
5. Click Continue.

#### Expected Result

Checkout progression is rejected.

The application displays a required
First Name validation message.

---

### TC-20: Verify Missing Last Name Validation

- **Module:** Checkout
- **Priority:** P1
- **Test Type:** Negative / Validation
- **Automation Status:** Implemented

#### Test Data

- First Name: John
- Last Name: Empty
- Postal Code: E2L 4L5

#### Steps

1. Add a product to the shopping cart.
2. Navigate to checkout information.
3. Enter First Name.
4. Leave Last Name empty.
5. Enter Postal Code.
6. Click Continue.

#### Expected Result

Checkout progression is rejected.

The application displays a required
Last Name validation message.

#### Related Exploratory Defects

- BUG-006
- BUG-008
- BUG-009

The related defects were observed under
fault-injected accounts rather than the
standard_user regression baseline.

---

### TC-21: Verify Missing Postal Code Validation

- **Module:** Checkout
- **Priority:** P1
- **Test Type:** Negative / Validation
- **Automation Status:** Implemented

#### Test Data

- First Name: John
- Last Name: Smith
- Postal Code: Empty

#### Steps

1. Add a product to the shopping cart.
2. Navigate to checkout information.
3. Enter First Name and Last Name.
4. Leave Postal Code empty.
5. Click Continue.

#### Expected Result

Checkout progression is rejected.

The application displays a required
Postal Code validation message.

---

### TC-22: Verify Checkout Cancellation Preserves Cart

- **Module:** Checkout
- **Priority:** P2
- **Test Type:** Functional / Navigation / State Verification
- **Automation Status:** Implemented

#### Objective

Verify that the customer can cancel the checkout
information workflow without losing previously
added shopping cart products.

#### Preconditions

- Successfully authenticated as standard_user.
- At least one product is available in the inventory.

#### Steps

1. Add a product to the shopping cart.
2. Open the shopping cart.
3. Click Checkout.
4. Click Cancel on the checkout information page.
5. Verify that the shopping cart page is displayed.
6. Verify that the previously added product remains
   in the shopping cart.

#### Expected Result

The checkout information workflow is cancelled.

The application returns to the shopping cart.

Previously added products remain in the cart.

The customer can resume shopping or restart checkout.

---

### TC-23: Verify Checkout Subtotal

- **Module:** Checkout
- **Priority:** P1
- **Test Type:** Functional / Financial Validation
- **Automation Status:** Implemented

#### Objective

Verify that the checkout subtotal matches
the combined prices of the selected products.

#### Steps

1. Add the selected test products.
2. Record the expected product prices.
3. Open the shopping cart.
4. Proceed to checkout.
5. Submit valid checkout information.
6. Retrieve the displayed item subtotal.
7. Compare the subtotal with the calculated
   sum of the selected product prices.

#### Expected Result

The displayed item subtotal matches
the expected combined product price.

#### Example Reference Calculation

For Backpack and Bike Light:

- Backpack: $29.99
- Bike Light: $9.99
- Expected subtotal: $39.98

The example illustrates the expected calculation.
The automated assertion uses the test scenario
defined in CheckoutTest.java.

---

### TC-24: Verify Checkout Tax and Final Total

- **Module:** Checkout
- **Priority:** P1
- **Test Type:** Functional / Financial Validation
- **Automation Status:** Implemented

#### Objective

Verify that checkout tax and final total
are calculated consistently with the observed
SauceDemo pricing behaviour.

#### Steps

1. Add the selected test products.
2. Proceed to checkout.
3. Submit valid checkout information.
4. Retrieve the displayed subtotal.
5. Retrieve the displayed tax.
6. Retrieve the displayed final total.
7. Calculate the expected tax using 8%.
8. Calculate the expected final total.
9. Compare the calculated and displayed values.

#### Expected Result

The displayed tax matches the expected
rounded tax amount.

The displayed final total equals the
subtotal plus tax.

#### Example Reference Calculation

For Backpack and Bike Light:

| Field     | Expected Value |
| --------- | -------------: |
| Subtotal  |         $39.98 |
| Tax at 8% |          $3.20 |
| Total     |         $43.18 |

The example illustrates the financial calculation
rather than specifying an independently verified
hardcoded product combination in the source code.

---

## 11. End-to-End Test Cases

Automation class:

`src/test/java/tests/EndToEndTest.java`

### TC-25: Complete Single-Product Purchase

- **Module:** End-to-End
- **Priority:** P1
- **Test Type:** Positive / End-to-End
- **Automation Status:** Implemented

#### Objective

Verify that a customer can complete a
single-product purchase from authentication
through order confirmation.

#### Test Data

- Username: standard_user
- Password: secret_sauce
- Product quantity: 1
- Valid checkout information

#### Steps

1. Navigate to SauceDemo.
2. Authenticate using valid credentials.
3. Select a product.
4. Add the product to the shopping cart.
5. Open the shopping cart.
6. Verify the selected product information.
7. Click Checkout.
8. Enter valid checkout information.
9. Click Continue.
10. Verify checkout overview information.
11. Verify the expected financial calculations.
12. Click Finish.
13. Verify the order confirmation page.
14. Return to the inventory page.
15. Verify the resulting shopping cart state.

#### Expected Result

The complete purchase workflow succeeds.

The checkout overview contains consistent
product and financial information.

An order confirmation is displayed.

The customer can return to the inventory
page with an empty shopping cart.

---

### TC-26: Complete Multi-Product Purchase

- **Module:** End-to-End
- **Priority:** P1
- **Test Type:** Positive / End-to-End
- **Automation Status:** Implemented

#### Objective

Verify that a customer can complete a
purchase containing multiple distinct products.

#### Test Data

| Product                 | Quantity | Reference Price |
| ----------------------- | -------: | --------------: |
| Sauce Labs Backpack     |        1 |          $29.99 |
| Sauce Labs Bike Light   |        1 |           $9.99 |
| Sauce Labs Bolt T-Shirt |        1 |          $15.99 |

Checkout information:

- First Name: John
- Last Name: Smith
- Postal Code: E2L 4L5

#### Expected Financial Values

| Field         | Expected Value |
| ------------- | -------------: |
| Product count |              3 |
| Subtotal      |         $55.97 |
| Tax           |          $4.48 |
| Final total   |         $60.45 |

#### Steps

1. Navigate to SauceDemo.
2. Authenticate using standard_user.
3. Add Sauce Labs Backpack.
4. Add Sauce Labs Bike Light.
5. Add Sauce Labs Bolt T-Shirt.
6. Verify the shopping cart count.
7. Open the shopping cart.
8. Verify the selected products.
9. Click Checkout.
10. Enter valid checkout information.
11. Click Continue.
12. Verify the checkout overview.
13. Verify the expected subtotal.
14. Verify the expected tax.
15. Verify the expected final total.
16. Click Finish.
17. Verify the order confirmation.
18. Return to the inventory page.
19. Verify that the shopping cart is empty.

#### Expected Result

All three selected products are successfully
included in the purchase workflow.

Checkout financial calculations are correct.

The purchase completes successfully and
an order confirmation is displayed.

Returning to the inventory page shows
an empty shopping cart.

#### Execution History

An earlier execution exhibited an intermittent
shopping cart count synchronization failure.

Additional synchronization was introduced
to wait for the expected shopping cart state.

The isolated test subsequently passed five
consecutive executions.

The final cross-browser regression round
also completed successfully.

The precise underlying cause of the earlier
intermittent failure was not conclusively established.

---

## 12. Automated Test Coverage Summary

| Module         | Test Class         | Test Cases     | Count |
| -------------- | ------------------ | -------------- | ----: |
| Authentication | LoginTest.java     | TC-01 to TC-05 |     5 |
| Inventory      | InventoryTest.java | TC-06 to TC-11 |     6 |
| Shopping Cart  | CartTest.java      | TC-12 to TC-17 |     6 |
| Checkout       | CheckoutTest.java  | TC-18 to TC-24 |     7 |
| End-to-End     | EndToEndTest.java  | TC-25 to TC-26 |     2 |
| Total          | 5 classes          | TC-01 to TC-26 |    26 |

## 13. Test Execution Summary

The final recorded cross-browser regression
round produced the following results:

| Browser | Executed | Passed | Failed | Skipped |
| ------- | -------: | -----: | -----: | ------: |
| Chrome  |       26 |     26 |      0 |       0 |
| Firefox |       26 |     26 |      0 |       0 |
| Edge    |       26 |     26 |      0 |       0 |
| Total   |       78 |     78 |      0 |       0 |

These results represent the final successful
cross-browser regression round.

Earlier development executions included
failures that were investigated during
framework development.

The final regression results do not represent
every historical test execution.

## 14. Test Case and Defect Traceability

| Automated Test Cases | Related Exploratory Defects        |
| -------------------- | ---------------------------------- |
| TC-07 to TC-10       | BUG-004                            |
| TC-12, TC-13         | BUG-002                            |
| TC-14                | BUG-003                            |
| TC-18 to TC-20       | BUG-006, BUG-008, BUG-009          |
| TC-23, TC-24         | BUG-012                            |
| TC-25, TC-26         | BUG-002, BUG-006, BUG-009, BUG-010 |

The relationships identify overlapping
functional areas.

They do not imply that the automated tests
directly reproduce every associated defect.

The automated regression suite primarily
validates standard_user behaviour.

Account-specific defect reproduction is
documented through manual exploratory testing.

Product image accuracy, product description
availability, incorrect product navigation,
visual alignment and mobile layout defects
are not fully covered by the current
automated regression suite.

## 15. Test Execution Commands

### Complete Regression Suite

    mvn clean test

### Chrome Headless

    mvn clean test "-Dbrowser=chrome" "-Dheadless=true"

### Firefox Headless

    mvn clean test "-Dbrowser=firefox" "-Dheadless=true"

### Edge Headless

    mvn clean test "-Dbrowser=edge" "-Dheadless=true"

### Individual Test Classes

    mvn test "-Dtest=LoginTest"

    mvn test "-Dtest=InventoryTest"

    mvn test "-Dtest=CartTest"

    mvn test "-Dtest=CheckoutTest"

    mvn test "-Dtest=EndToEndTest"

## 16. Automated Evidence Collection

Automated execution reports are generated in:

`target/surefire-reports/`

Failure screenshots are generated in:

`screenshots/failures/`

The custom JUnit extension captures screenshots
following automated test method failures
before browser teardown.

Generated evidence assists with failure
investigation and troubleshooting.

## 17. Testing Limitations

- The automated suite targets a demonstration application.
- Formal business requirements were not supplied.
- Expected behaviour is based on observed baseline behaviour.
- The automated suite does not cover every possible input combination.
- Account-specific defects are primarily investigated manually.
- Visual and responsive layout checks are not automated.
- Backend records and application source code are not examined.
- Successful test execution does not establish exhaustive coverage.
- Financial calculations use observed demonstration application behaviour.
- No real purchases or financial transactions are processed.

## 18. Related Documentation

- [Test Plan](TestPlan.md)
- [Detailed Bug Reports](BugReports.md)
- [Exploratory Testing Report](ExploratoryTesting.md)
- [Project README](../README.md)

# SauceDemo Bug Reports

This document contains defects identified during manual
exploratory testing of the SauceDemo application.

SauceDemo is a deliberately fault-injected demonstration
application designed for software testing practice.

---

## BUG-001: Incorrect Product Images Displayed for All Inventory Items

### Defect Information

- **Bug ID:** BUG-001
- **Module:** Product Inventory
- **Test Case:** EXP-01
- **Severity:** Medium
- **Priority:** P2 - High
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Test Account:** problem_user
- **Date Discovered:** December 29, 2026
- **Reproducibility:** 100% (2 out of 2 attempts)

### Preconditions

- SauceDemo is accessible.
- User is on the login page.

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Enter `problem_user` as the username.
3. Enter `secret_sauce` as the password.
4. Click the Login button.
5. Observe the images displayed for all six products.

### Expected Result

Each product should display its corresponding product
image, consistent with the standard_user baseline.

### Actual Result

All six inventory products display the same image of
a dog instead of their respective product images.

### Impact

Customers cannot visually identify or distinguish
products, reducing usability and confidence in the
accuracy of the product catalogue.

### Screenshot Evidence

**Expected Behaviour:**

![Correct product images](../screenshots/baseline/inventory.png)

**Actual Behaviour:**

![Incorrect product images](../screenshots/bugs/BUG-001-incorrect-product-images.png)

---

## BUG-002: Add-to-Cart Functionality Fails for Specific Products

### Defect Information

- **Bug ID:** BUG-002
- **Module:** Product Inventory / Shopping Cart
- **Test Case:** EXP-03
- **Severity:** High
- **Priority:** P1
- **Defect Type:** Functional
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Test Account:** problem_user
- **Date Discovered:** December 29, 2026
- **Reproducibility:** Observed after application reset;
  repeat verification pending.

### Preconditions

- SauceDemo is accessible.
- User is logged in as problem_user.
- Shopping cart is initially empty.

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Log in using problem_user and secret_sauce.
3. Navigate to the inventory page.
4. Attempt to add each of the six available products.
5. Observe the shopping cart and product button states.

### Expected Result

All six available products should be successfully added
to the shopping cart.

### Actual Result

Only three of the six products can be added successfully.

| Product                           | Result |
| --------------------------------- | ------ |
| Sauce Labs Backpack               | Pass   |
| Sauce Labs Bike Light             | Pass   |
| Sauce Labs Bolt T-Shirt           | Fail   |
| Sauce Labs Fleece Jacket          | Fail   |
| Sauce Labs Onesie                 | Pass   |
| Test.allTheThings() T-Shirt (Red) | Fail   |

### Impact

Customers cannot purchase certain available products.
This affects a core e-commerce functionality and may
result in lost sales in a production environment.

### Screenshot Evidence

![Add-to-cart failure](../screenshots/bugs/BUG-002-add-to-cart-failure.png)

---

## BUG-003: Products Cannot Be Removed from the Inventory Page

### Defect Information

- **Bug ID:** BUG-003
- **Module:** Product Inventory / Shopping Cart
- **Test Case:** EXP-04
- **Severity:** Medium
- **Priority:** P2
- **Defect Type:** Functional
- **Status:** Open - Reproduced
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Test Account:** problem_user
- **Date Discovered:** December 29, 2026
- **Workaround Available:** Yes
- **Root Cause:** Not established
- **Reproducibility:** Reproduced in all six controlled
  retesting scenarios. Successful inventory removal was
  observed during an earlier session, suggesting possible
  intermittent or state-dependent behaviour.

### Description

Products successfully added to the shopping cart cannot
consistently be removed using the Remove buttons on the
inventory page when logged in as problem_user.

However, the same products can be removed successfully
by navigating directly to the shopping cart page.

### Preconditions

- SauceDemo is accessible.
- User is logged in as problem_user.
- Shopping cart is initially empty.
- Products are available on the inventory page.

### Test Data

| Field     | Value                 |
| --------- | --------------------- |
| Username  | problem_user          |
| Password  | secret_sauce          |
| Product 1 | Sauce Labs Backpack   |
| Product 2 | Sauce Labs Bike Light |
| Product 3 | Sauce Labs Onesie     |

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Enter problem_user as the username.
3. Enter secret_sauce as the password.
4. Click the Login button.
5. Add Sauce Labs Backpack to the shopping cart.
6. Add Sauce Labs Bike Light to the shopping cart.
7. Add Sauce Labs Onesie to the shopping cart.
8. Verify that the shopping cart counter displays three.
9. Click the Remove button beside Sauce Labs Backpack
   on the inventory page.
10. Observe the product button state and shopping cart
    counter.
11. Repeat the removal attempt for the remaining products.
12. Navigate to the shopping cart page.
13. Click Remove beside one of the selected products.
14. Verify whether the product is successfully removed.

### Expected Result

Users should be able to remove previously added products
from both the inventory page and the shopping cart page.

When a product is removed:

- The product should be removed from the shopping cart.
- The shopping cart counter should decrease accordingly.
- The inventory button should change from Remove to
  Add to cart.
- The remaining products should not be affected.

### Actual Result

During failed inventory removal attempts, products
remain in the shopping cart despite the user's attempt
to remove them.

However, navigating to the shopping cart page and
removing the same products succeeds.

### Initial Test Execution Results

| Product               | Inventory Removal | Cart Removal |
| --------------------- | ----------------- | ------------ |
| Sauce Labs Backpack   | Fail              | Pass         |
| Sauce Labs Bike Light | Fail              | Pass         |
| Sauce Labs Onesie     | Fail              | Pass         |

**Inventory removal results:** 0/3 passed.

**Shopping cart removal results:** 3/3 passed.

### Defect Investigation

During the initial exploratory testing session, removal
failed for all three successfully added products on
the inventory page.

However, while attempting to reproduce the defect for
screenshot evidence, inventory removal temporarily
worked successfully.

The defect was therefore placed under investigation
to determine whether it was intermittent or dependent
on application state.

Six additional controlled retesting scenarios were
executed to investigate the behaviour.

### Controlled Retesting Results

| Test ID | Test Scenario                                                    | Result |
| ------- | ---------------------------------------------------------------- | ------ |
| RT-01   | Add and remove Sauce Labs Backpack individually                  | Fail   |
| RT-02   | Add and remove Sauce Labs Bike Light individually                | Fail   |
| RT-03   | Add and remove Sauce Labs Onesie individually                    | Fail   |
| RT-04   | Add all three working products and attempt removal               | Fail   |
| RT-05   | Attempt removal after unsuccessful product additions             | Fail   |
| RT-06   | Visit the shopping cart, return to inventory and attempt removal | Fail   |

### Retesting Summary

| Metric                                   | Result |
| ---------------------------------------- | ------ |
| Scenarios executed                       | 6      |
| Passed                                   | 0      |
| Failed                                   | 6      |
| Failure rate during controlled retesting | 100%   |

### Investigation Conclusion

The defect was reproduced in all six controlled
retesting scenarios.

However, successful inventory removal was observed
during an earlier session. Therefore, the defect
cannot be classified as consistently reproducible
across all application sessions.

The behaviour may be intermittent or dependent on
application state. The underlying technical cause
has not been established.

### Business and User Impact

Customers cannot reliably modify their product
selections directly from the inventory page.

This introduces unnecessary navigation steps,
reduces usability and creates an inconsistent
shopping experience.

In a production e-commerce application, this behaviour
could cause customer frustration and reduce confidence
in the shopping cart functionality.

### Severity and Priority Justification

**Severity: Medium**

The defect affects an important shopping cart
functionality. However, customers can still remove
unwanted products from the shopping cart page.

**Priority: P2**

The issue should be addressed because it affects
the customer experience, but it does not completely
prevent customers from modifying their carts or
continuing the purchasing process.

### Workaround

1. Navigate to the shopping cart page using the
   shopping cart icon.
2. Locate the product that needs to be removed.
3. Click the Remove button beside the product.
4. Verify that the product disappears from the cart.
5. Verify that the shopping cart counter decreases.

This workaround was successfully verified for all
three affected products during exploratory testing.

### Screenshot Evidence

#### Evidence 1 - Inventory Before Removal

The inventory page before attempting to remove
a previously added product.

![Inventory before removal](../screenshots/bugs/BUG-003-inventory-before-removal.png)

#### Evidence 2 - Inventory After Failed Removal

The inventory page after an unsuccessful attempt
to remove the product.

![Inventory after failed removal](../screenshots/bugs/BUG-003-inventory-after-removal.png)

#### Evidence 3 - Shopping Cart Before Removal

The shopping cart containing the selected products
before applying the workaround.

![Shopping cart before removal](../screenshots/bugs/BUG-003-cart-before-removal.png)

#### Evidence 4 - Successful Cart Removal Workaround

The shopping cart after successfully removing a
product using the Remove button on the cart page.

![Successful cart removal workaround](../screenshots/bugs/BUG-003-cart-removal-workaround.png)

### Recommended Resolution

Investigate the inventory page removal functionality
and its interaction with shopping cart state management.

Ensure that removing a product from either page
consistently updates the shopping cart contents,
product button state and shopping cart counter.

### Recommended Regression Testing

After a fix is implemented, verify the following:

- Individual product removal from the inventory page.
- Multiple product removal from the inventory page.
- Product removal from the shopping cart page.
- Shopping cart counter synchronization.
- Product button state synchronization.
- Removal following unsuccessful add-to-cart attempts.
- Removal after navigating between inventory and cart.
- Consistent behaviour across fresh browser sessions.
- Cross-browser compatibility on Chrome, Firefox and Edge.

### Additional Notes

SauceDemo is a deliberately fault-injected demonstration
application designed for software testing practice.

This defect report documents observed application
behaviour as part of a QA portfolio project. No
application source code changes or production fixes
have been performed.

---

## BUG-004: Product Sorting Dropdown Fails to Apply Selected Sorting Options

### Defect Information

- **Bug ID:** BUG-004
- **Module:** Product Inventory
- **Test Cases:** EXP-05, EXP-06, EXP-07, EXP-08
- **Severity:** Medium
- **Priority:** P2
- **Defect Type:** Functional
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Test Account:** problem_user
- **Date Discovered:** December 29, 2026
- **Root Cause:** Not established
- **Reproducibility:** Observed across three alternative
  sorting options during exploratory testing.
  Repeat-session verification is pending.

### Description

The product sorting dropdown does not apply alternative
sorting options when the user is logged in as problem_user.

When the user attempts to select Name (Z to A),
Price (low to high), or Price (high to low), the dropdown
remains set to Name (A to Z).

The displayed product order also remains unchanged.

### Preconditions

- SauceDemo is accessible.
- User is logged in as problem_user.
- User is on the product inventory page.
- All six inventory products are displayed.
- Default sorting is Name (A to Z).

### Test Data

| Field                    | Value         |
| ------------------------ | ------------- |
| Username                 | problem_user  |
| Password                 | secret_sauce  |
| Default sorting          | Name (A to Z) |
| Total inventory products | 6             |

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Log in using problem_user and secret_sauce.
3. Navigate to the product inventory page.
4. Observe the default product order.
5. Click the product sorting dropdown.
6. Select Name (Z to A).
7. Observe the selected dropdown value and product order.
8. Select Price (low to high).
9. Observe the selected dropdown value and product order.
10. Select Price (high to low).
11. Observe the selected dropdown value and product order.

### Expected Result

The selected sorting option should be displayed in the
dropdown, and all inventory products should be reordered
according to the selected sorting criteria.

- Name (A to Z): Products displayed alphabetically.
- Name (Z to A): Products displayed in reverse
  alphabetical order.
- Price (low to high): Products displayed in ascending
  price order.
- Price (high to low): Products displayed in descending
  price order.

### Actual Result

The sorting dropdown remains set to Name (A to Z)
regardless of the alternative sorting option selected.

The inventory product order remains unchanged.

Three alternative sorting options fail to apply.

### Test Execution Results

| Test ID | Sorting Option      | Expected First Product            | Actual First Product | Result |
| ------- | ------------------- | --------------------------------- | -------------------- | ------ |
| EXP-05  | Name (A to Z)       | Sauce Labs Backpack               | Sauce Labs Backpack  | Pass\* |
| EXP-06  | Name (Z to A)       | Test.allTheThings() T-Shirt (Red) | Sauce Labs Backpack  | Fail   |
| EXP-07  | Price (low to high) | Sauce Labs Onesie                 | Sauce Labs Backpack  | Fail   |
| EXP-08  | Price (high to low) | Sauce Labs Fleece Jacket          | Sauce Labs Backpack  | Fail   |

\*The default alphabetical display order is correct.
However, switching back to Name (A to Z) from another
sorting mode could not be independently verified
because the alternative sorting options failed.

### Test Execution Summary

| Metric                 | Result                         |
| ---------------------- | ------------------------------ |
| Sorting options tested | 4                              |
| Passed                 | 1 (default display order only) |
| Failed                 | 3                              |
| Failure rate           | 75%                            |

### Business and User Impact

Customers cannot organize products according to their
preferred alphabetical or price-based sorting criteria.

This reduces product discoverability and makes it more
difficult for customers to compare available products
based on price.

In a production e-commerce application, this behaviour
could negatively affect the shopping experience and
customer satisfaction.

### Severity and Priority Justification

**Severity: Medium**

The defect affects product browsing and discoverability.
However, customers can still view available products,
and the sorting defect itself does not prevent checkout.

**Priority: P2**

The issue should be addressed because sorting is an
important e-commerce usability feature, but it does not
completely prevent access to the inventory.

### Workaround

Customers can manually browse the available products
and compare their names and prices.

No workaround that restores the sorting functionality
has been established.

### Screenshot Evidence

#### Evidence 1 - Available Sorting Options

![Sorting dropdown options](../screenshots/bugs/BUG-004-sort-dropdown-options.png)

#### Evidence 2 - Name Descending Sorting Failure

![Name descending failure](../screenshots/bugs/BUG-004-name-descending-failure.png)

#### Evidence 3 - Price Ascending Sorting Failure

![Price ascending failure](../screenshots/bugs/BUG-004-price-ascending-failure.png)

#### Evidence 4 - Price Descending Sorting Failure

![Price descending failure](../screenshots/bugs/BUG-004-price-descending-failure.png)

### Recommended Resolution

Investigate the sorting dropdown event handling and
its interaction with the inventory sorting logic.

Ensure that selecting a sorting option updates both
the selected dropdown value and the displayed product
order.

### Recommended Regression Testing

After a fix is implemented, verify:

- Default alphabetical product order.
- Name sorting from A to Z.
- Name sorting from Z to A.
- Price sorting from low to high.
- Price sorting from high to low.
- Repeated switching between sorting options.
- Sorting products with identical prices.
- Sorting after adding products to the shopping cart.
- Sorting after navigating between application pages.
- Cross-browser compatibility on Chrome, Firefox and Edge.

### Additional Notes

SauceDemo is a deliberately fault-injected demonstration
application designed for software testing practice.

This report documents observed application behaviour.
The underlying technical cause has not been confirmed,
and no application source code changes have been made.

---

## BUG-005: Incorrect Product Details and Item Not Found Error When Selecting Inventory Products

### Defect Information

- **Bug ID:** BUG-005
- **Module:** Product Details / Product Navigation
- **Test Case:** EXP-02
- **Severity:** High
- **Priority:** P1
- **Defect Type:** Functional
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Test Account:** problem_user
- **Date Discovered:** December 29, 2026
- **Affected Products:** 6 out of 6
- **Root Cause:** Not established
- **Reproducibility:** Observed across all six inventory
  products during exploratory testing.
  Repeat-session verification is pending.

### Description

When logged in as problem_user, selecting a product
from the inventory page does not navigate to the
corresponding product details page.

Five of the six inventory products navigate to
incorrect product details pages, displaying information
associated with a different product.

Selecting Sauce Labs Fleece Jacket displays an
Item Not Found (404) error instead of the expected
product details page.

### Preconditions

- SauceDemo is accessible.
- User is logged in as problem_user.
- User is on the product inventory page.
- All six inventory products are displayed.

### Test Data

| Field                    | Value        |
| ------------------------ | ------------ |
| Username                 | problem_user |
| Password                 | secret_sauce |
| Total inventory products | 6            |

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Enter problem_user as the username.
3. Enter secret_sauce as the password.
4. Click the Login button.
5. Locate Sauce Labs Backpack on the inventory page.
6. Click the product name.
7. Observe the displayed product name, description,
   image and price.
8. Return to the inventory page.
9. Repeat the procedure for each remaining product.
10. Observe the result when selecting Sauce Labs
    Fleece Jacket.

### Expected Result

Selecting an inventory product should navigate to
the corresponding product details page.

The product details page should display:

- The correct product name.
- The corresponding product description.
- The correct product price.
- The corresponding product image.
- The appropriate product purchase controls.

All six available inventory products should have
accessible product details pages.

### Actual Result

Selecting inventory products opens incorrect product
details pages or displays an Item Not Found error.

For example:

- Selecting Sauce Labs Backpack displays Sauce Labs
  Fleece Jacket with a price of $49.99 instead of
  the expected Backpack priced at $29.99.

- Selecting Sauce Labs Bike Light displays Sauce Labs
  Bolt T-Shirt with a price of $15.99 instead of
  the expected Bike Light priced at $9.99.

- Selecting Sauce Labs Fleece Jacket displays an
  Item Not Found (404) error.

### Product Navigation Test Results

| Selected Product                  | Expected Destination              | Actual Destination                | Result |
| --------------------------------- | --------------------------------- | --------------------------------- | ------ |
| Sauce Labs Backpack               | Sauce Labs Backpack               | Sauce Labs Fleece Jacket          | Fail   |
| Sauce Labs Bike Light             | Sauce Labs Bike Light             | Sauce Labs Bolt T-Shirt           | Fail   |
| Sauce Labs Bolt T-Shirt           | Sauce Labs Bolt T-Shirt           | Sauce Labs Onesie                 | Fail   |
| Sauce Labs Fleece Jacket          | Sauce Labs Fleece Jacket          | Item Not Found (404)              | Fail   |
| Sauce Labs Onesie                 | Sauce Labs Onesie                 | Test.allTheThings() T-Shirt (Red) | Fail   |
| Test.allTheThings() T-Shirt (Red) | Test.allTheThings() T-Shirt (Red) | Sauce Labs Backpack               | Fail   |

### Verified Price Discrepancies

| Selected Product      | Expected Price | Actual Displayed Price | Difference |
| --------------------- | -------------: | ---------------------: | ---------: |
| Sauce Labs Backpack   |         $29.99 |                 $49.99 |    +$20.00 |
| Sauce Labs Bike Light |          $9.99 |                 $15.99 |     +$6.00 |

The above price discrepancies were verified using
captured screenshot evidence.

Prices on the remaining incorrect destination pages
were not independently recorded during this test.

### Test Execution Summary

| Metric                              | Result |
| ----------------------------------- | ------ |
| Products tested                     | 6      |
| Passed                              | 0      |
| Failed                              | 6      |
| Incorrect product destinations      | 5      |
| Item Not Found errors               | 1      |
| Failure rate during this test round | 100%   |

### Additional Investigation - Product Details and Cart Consistency

An additional test was performed to determine whether
incorrect product details navigation also affects
the product added to the shopping cart.

#### Steps to Reproduce

1. Log in as problem_user.
2. Ensure that the shopping cart is empty.
3. Select Sauce Labs Backpack from the inventory page.
4. Observe that Sauce Labs Fleece Jacket is displayed
   on the product details page.
5. Click Add to cart on the displayed details page.
6. Navigate to the shopping cart.
7. Verify the product name and price.

#### Expected Result

The product added to the shopping cart should match
the product name and price displayed on the product
details page.

#### Actual Result

The product details page displays Sauce Labs Fleece
Jacket with a price of $49.99.

However, the shopping cart contains Sauce Labs
Backpack with a price of $29.99.

| Application Stage    | Product                  |  Price |
| -------------------- | ------------------------ | -----: |
| Inventory selection  | Sauce Labs Backpack      | $29.99 |
| Product details page | Sauce Labs Fleece Jacket | $49.99 |
| Shopping cart        | Sauce Labs Backpack      | $29.99 |

**Test Result:** Fail - Product details and shopping
cart contents are inconsistent.

#### Investigation Conclusion

The original inventory product selection is preserved
when adding the product to the shopping cart in this
tested scenario.

However, the product information displayed on the
details page does not correspond to the product
added to the cart.

This creates a discrepancy of $20.00 between the
displayed product price and the shopping cart price.

The underlying technical cause has not been established.

#### Additional Screenshot Evidence

**Product details before adding to cart:**

![Incorrect product details](../screenshots/bugs/BUG-005-details-before-add-to-cart.png)

**Actual product added to the shopping cart:**

![Cart product mismatch](../screenshots/bugs/BUG-005-cart-product-mismatch.png)

### Business and User Impact

Customers cannot reliably access the details of
products they select from the inventory page.

Incorrect product navigation may cause customers
to view inaccurate product information, including
incorrect descriptions, images and prices relative
to their intended selection.

The defect introduces a risk that customers could
attempt to purchase unintended products.

The Item Not Found error also prevents customers
from accessing the Fleece Jacket details page.

In a production e-commerce application, this behaviour
could result in customer confusion, incorrect purchase
decisions, abandoned transactions and reduced trust
in the application.

Additional testing confirmed an inconsistency between
the displayed product details and the product added
to the shopping cart.

The original inventory selection was preserved in the
tested scenario. Final order completion and payment
impact have not been verified.

### Severity and Priority Justification

**Severity: High**

The defect affects a core e-commerce functionality:
accessing accurate product information before making
a purchase decision.

All six tested product navigation scenarios failed.

**Priority: P1**

The defect should receive high remediation priority
because incorrect product navigation affects the
entire tested product catalogue and may interfere
with customer purchasing decisions.

### Workaround

Users may attempt to review product names, descriptions
and prices directly on the inventory page.

However, this does not restore correct product details
navigation, and other documented inventory defects
may limit the usefulness of this approach.

No complete workaround has been established.

### Screenshot Evidence

#### Evidence 1 - Backpack Selected

The inventory page showing the Sauce Labs Backpack
with its expected price of $29.99.

![Backpack selected](../screenshots/bugs/BUG-005-backpack-selected.png)

#### Evidence 2 - Incorrect Fleece Jacket Details

The incorrect destination page displaying Sauce Labs
Fleece Jacket with a price of $49.99.

![Incorrect Fleece Jacket details](../screenshots/bugs/BUG-005-incorrect-fleece-jacket.png)

#### Evidence 3 - Bike Light Selected

The inventory page showing Sauce Labs Bike Light
with its expected price of $9.99.

![Bike Light selected](../screenshots/bugs/BUG-005-bike-light-selected.png)

#### Evidence 4 - Incorrect Bolt T-Shirt Details

The incorrect destination page displaying Sauce Labs
Bolt T-Shirt with a price of $15.99.

![Incorrect Bolt T-Shirt details](../screenshots/bugs/BUG-005-incorrect-bolt-tshirt.png)

#### Evidence 5 - Fleece Jacket Selected

The inventory page showing Sauce Labs Fleece Jacket
before attempting to access its product details.

![Fleece Jacket selected](../screenshots/bugs/BUG-005-fleece-jacket-selected.png)

#### Evidence 6 - Item Not Found Error

The Item Not Found (404) error displayed after
selecting Sauce Labs Fleece Jacket.

![Item Not Found error](../screenshots/bugs/BUG-005-item-not-found-404.png)

### Recommended Resolution

Investigate the relationship between inventory product
links, product identifiers and product details routing.

Verify that each inventory product references its
corresponding product record.

Ensure that valid inventory products navigate to
accessible product details pages and display accurate
product information.

The underlying technical cause has not been confirmed.

### Recommended Regression Testing

After a fix is implemented, verify the following:

- Correct navigation for all six inventory products.
- Product name consistency between inventory and details.
- Product price consistency between inventory and details.
- Product description consistency.
- Correct product images on details pages.
- Navigation using product names and product images.
- Correct product identifiers in destination URLs.
- Handling of invalid product identifiers.
- Back-to-products navigation.
- Correct product addition from product details pages.
- Shopping cart product identity and price accuracy.
- Product navigation after sorting the inventory.
- Cross-browser compatibility on Chrome, Firefox and Edge.

### Additional Notes

SauceDemo is a deliberately fault-injected demonstration
application designed for software testing practice.

This report documents observed application behaviour
as part of a QA portfolio project.

The reported 404 refers to the visible application
error message. The underlying HTTP response status
has not been independently verified.

No application source code changes or production
fixes have been performed.

---

## BUG-006: Last Name Input Incorrectly Modifies First Name and Prevents Checkout Completion

### Defect Information

- **Bug ID:** BUG-006
- **Module:** Checkout Information
- **Test Cases:** EXP-09, EXP-10
- **Severity:** Critical (S1)
- **Priority:** P1
- **Defect Type:** Functional / Data Integrity
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Test Account:** problem_user
- **Date Discovered:** December 29, 2026
- **Workaround Available:** None established
- **Root Cause:** Not established
- **Reproducibility:** Observed during exploratory
  testing. Repeat-session verification is pending.

### Description

When logged in as problem_user, attempting to enter
a value in the Last Name field on the checkout
information page incorrectly modifies the First Name
field instead.

The Last Name field remains empty despite the user's
attempt to provide the required information.

When the user clicks Continue, the application
displays the following validation error:

"Error: Last Name is required"

As a result, the user cannot proceed to the checkout
overview or complete the purchase in the tested
scenario.

### Preconditions

- SauceDemo is accessible.
- User is logged in as problem_user.
- At least one product has been added to the cart.
- User has navigated to the shopping cart.
- User has clicked the Checkout button.

### Test Data

| Field         | Value               |
| ------------- | ------------------- |
| Username      | problem_user        |
| Password      | secret_sauce        |
| Product       | Sauce Labs Backpack |
| Product Price | $29.99              |
| First Name    | John                |
| Last Name     | Smith               |
| Postal Code   | E2L 4L5             |

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Enter problem_user as the username.
3. Enter secret_sauce as the password.
4. Click the Login button.
5. Add Sauce Labs Backpack to the shopping cart.
6. Navigate to the shopping cart page.
7. Click Checkout.
8. Enter John in the First Name field.
9. Enter E2L 4L5 in the Zip/Postal Code field.
10. Click the Last Name field.
11. Attempt to enter a last name.
12. Observe the First Name and Last Name fields.
13. Click Continue.
14. Observe the application response.

### Expected Result

Each checkout information field should independently
accept and retain its corresponding input.

- First Name should retain the value John.
- Last Name should accept the entered surname.
- Postal Code should retain the value E2L 4L5.
- Entering a last name should not modify the
  First Name field.
- Clicking Continue with valid customer information
  should navigate to the checkout overview page.

### Actual Result

The First Name and Postal Code fields initially
accept input correctly.

However, attempting to enter a last name incorrectly
modifies the First Name field.

The Last Name field remains empty.

In the captured screenshot evidence, the First Name
value changes from John to H after an attempted
Last Name input.

When the user clicks Continue, the application
displays:

"Error: Last Name is required"

The checkout overview page is not displayed.

### Input Field Comparison

| Field       | Before Last Name Input | After Last Name Input |
| ----------- | ---------------------- | --------------------- |
| First Name  | John                   | H                     |
| Last Name   | Empty                  | Empty                 |
| Postal Code | E2L 4L5                | E2L 4L5               |

### Checkout Test Execution Results

| Test Scenario                         | Result  |
| ------------------------------------- | ------- |
| First Name accepts input              | Pass    |
| Last Name accepts input               | Fail    |
| Postal Code accepts input             | Pass    |
| First Name retains original value     | Fail    |
| Continue opens checkout overview      | Fail    |
| Correct product displayed in overview | Blocked |
| Correct subtotal, tax and total       | Blocked |
| Finish completes the order            | Blocked |
| Order confirmation displayed          | Blocked |

### Test Execution Summary

| Metric                             | Result |
| ---------------------------------- | ------ |
| Planned checks                     | 9      |
| Executed checks                    | 5      |
| Passed                             | 2      |
| Failed                             | 3      |
| Blocked                            | 4      |
| Failure rate among executed checks | 60%    |

The downstream checkout tests were classified as
Blocked rather than Failed because the application
could not proceed beyond the customer information
page.

### Validation Behaviour

The application correctly identifies that the
mandatory Last Name field is empty.

However, the user cannot satisfy this validation
requirement because the Last Name input does not
populate the intended field.

Therefore, the primary defect is incorrect input
handling rather than incorrect mandatory-field
validation.

### Business and User Impact

The defect prevents customers using the affected
account from successfully submitting their checkout
information in the tested scenario.

It also modifies previously entered customer
information, creating a data integrity issue.

In a production e-commerce application, this
behaviour could result in:

- Abandoned shopping carts.
- Lost sales and revenue.
- Customer frustration.
- Incorrect customer information.
- Increased customer support requests.
- Reduced confidence in the checkout process.

The impact has been observed for problem_user.
The defect has not been established for all accounts.

### Severity and Priority Justification

**Severity: Critical (S1)**

The defect blocks a core purchasing workflow for
the affected account.

The customer cannot proceed beyond the checkout
information page because a mandatory field cannot
be populated correctly.

No successful workaround has been established.

**Priority: P1**

The defect should receive immediate remediation
priority because it prevents order completion in
the tested scenario.

### Workaround

No successful workaround has been established
for the affected account.

### Screenshot Evidence

#### Evidence 1 - Checkout Before Last Name Input

The First Name and Postal Code fields contain
valid values before attempting to enter a last name.

![Checkout before last name input](../screenshots/bugs/BUG-006-before-last-name-input.png)

#### Evidence 2 - Incorrect First Name Modification

Attempting to enter a last name modifies the
First Name field while the Last Name remains empty.

![Incorrect first name update](../screenshots/bugs/BUG-006-incorrect-first-name-update.png)

#### Evidence 3 - Checkout Validation Error

Clicking Continue displays the mandatory Last Name
validation error and prevents checkout progression.

![Checkout validation error](../screenshots/bugs/BUG-006-checkout-validation-error.png)

### Recommended Resolution

Investigate the input event handling and form state
management associated with the Last Name field.

Ensure that each checkout information field updates
only its corresponding data value.

Verify that entering or modifying a last name does
not overwrite the First Name field.

Ensure that valid customer information satisfies
the mandatory-field validation requirements and
allows progression to the checkout overview.

The underlying technical cause has not been
independently confirmed.

### Recommended Regression Testing

After a fix is implemented, verify the following:

- First Name accepts valid input.
- Last Name accepts valid input.
- Postal Code accepts valid input.
- Each field retains its own value independently.
- Editing Last Name does not modify First Name.
- Editing First Name does not modify Last Name.
- Empty First Name validation.
- Empty Last Name validation.
- Empty Postal Code validation.
- Valid customer information allows checkout.
- Checkout overview displays correct products.
- Subtotal, tax and total calculations are correct.
- Order completion succeeds.
- Order confirmation is displayed.
- Behaviour is consistent across fresh sessions.
- Cross-browser compatibility on Chrome, Firefox
  and Edge.

### Additional Notes

SauceDemo is a deliberately fault-injected
demonstration application designed for software
testing practice.

This report documents observed application behaviour
as part of a QA portfolio project.

No application source code changes or production
fixes have been performed.

---

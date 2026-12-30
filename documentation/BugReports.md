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

### Additional Affected Account - error_user

During additional exploratory testing, similar
add-to-cart failures were observed when logged
in as error_user.

#### Test Environment

- Operating System: Windows 11
- Browser: Google Chrome
- Account: error_user
- Test Cases: ERR-03, ERR-04, ERR-05

#### Steps to Reproduce

1. Log in using error_user.
2. Navigate to the inventory page.
3. Attempt to add Sauce Labs Backpack.
4. Attempt to add Sauce Labs Bolt T-Shirt.
5. Attempt to add Sauce Labs Fleece Jacket.
6. Observe whether each product is successfully
   added to the shopping cart.

#### Cross-Account Test Results

| Product                           | problem_user | error_user |
| --------------------------------- | ------------ | ---------- |
| Sauce Labs Backpack               | Pass         | Pass       |
| Sauce Labs Bike Light             | Pass         | Not tested |
| Sauce Labs Bolt T-Shirt           | Fail         | Fail       |
| Sauce Labs Fleece Jacket          | Fail         | Fail       |
| Sauce Labs Onesie                 | Pass         | Not tested |
| Test.allTheThings() T-Shirt (Red) | Fail         | Not tested |

#### Investigation Findings

The Backpack can be added successfully using
both affected accounts.

The Bolt T-Shirt and Fleece Jacket cannot be
added successfully using either account.

These observations demonstrate similar
product-specific functional failures across
the two accounts.

A shared underlying technical cause has not
been independently established.

#### Updated Defect Status

- Affected accounts: problem_user, error_user
- Severity: High (S2)
- Priority: P1
- Status: Open

The existing severity and priority classifications
remain unchanged.

The error_user results are based on manual
exploratory test execution. Separate screenshot
evidence was not captured for this additional
account.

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

### Additional Affected Account - error_user

Additional exploratory testing identified a
similar inventory removal failure when logged
in as error_user.

#### Test Environment

- Operating System: Windows 11
- Browser: Google Chrome
- Account: error_user
- Test Cases: ERR-06, ERR-07

#### Steps to Reproduce

1. Log in using error_user.
2. Add a working product to the shopping cart.
3. Attempt to remove the product directly from
   the inventory page.
4. Observe the removal behaviour.
5. Navigate to the shopping cart page.
6. Attempt to remove the product from the cart.
7. Observe whether the product is removed.

#### Cross-Account Behaviour Comparison

| Test Scenario                     | problem_user | error_user |
| --------------------------------- | ------------ | ---------- |
| Remove product from inventory     | Fail         | Fail       |
| Remove product from shopping cart | Pass         | Pass       |
| Cart-page removal workaround      | Available    | Available  |

#### Investigation Findings

The inventory removal functionality fails for
both tested accounts.

However, removing a product directly from the
shopping cart page succeeds.

The previously identified cart-page workaround
is therefore also applicable to error_user.

The observed behaviour is similar across both
accounts, but a shared technical cause has not
been independently established.

#### Updated Defect Status

- Affected accounts: problem_user, error_user
- Severity: Medium (S3)
- Priority: P2
- Status: Open

The existing severity classification remains
unchanged because a functional removal
workaround is available.

The error_user results are based on manual
exploratory test execution. Separate screenshot
evidence was not captured for this additional
account.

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

### Additional Affected Account - error_user

During additional exploratory testing, the sorting
functionality was also observed to fail when logged
in as error_user.

#### Test Environment

- Browser: Google Chrome
- Operating System: Windows 11
- Account: error_user
- Test Case: ERR-08
- Date: December 29, 2026

#### Steps to Reproduce

1. Log in using error_user.
2. Navigate to the inventory page.
3. Open the product sorting dropdown.
4. Select a price-based sorting option.
5. Observe the application response.

#### Expected Result

Products should be reordered according to the
selected sorting option.

#### Actual Result

The sorting operation fails and the browser
displays the following alert:

"Sorting is broken! This error has been reported
to Backtrace."

The inventory remains in its original order.

#### Cross-Account Behaviour Comparison

| Behaviour                    | problem_user   | error_user     |
| ---------------------------- | -------------- | -------------- |
| Sorting functionality fails  | Yes            | Yes            |
| Sorting applied successfully | No             | No             |
| Browser alert observed       | No             | Yes            |
| Error feedback               | Silent failure | Explicit alert |

The accounts exhibit similar functional failures
but different error-handling behaviour.

A shared underlying technical cause has not been
established.

The alert states that the error was reported to
Backtrace. Successful transmission of an error
report was not independently verified.

#### Additional Screenshot Evidence

![Sorting error alert for error_user](../screenshots/bugs/BUG-004-error-user-sorting-alert.png)

#### Result

- Test execution: Failed
- Additional affected account: error_user
- Defect status: Open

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

## BUG-007: Product Descriptions Missing from All Product Details Pages

### Defect Information

- **Bug ID:** BUG-007
- **Module:** Product Details
- **Test Case:** ERR-09 (Extended Content Verification)
- **Severity:** Medium (S3)
- **Priority:** P2
- **Defect Type:** Functional / Missing Content
- **Status:** Open - Confirmed
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Affected Account:** error_user
- **Baseline Account:** standard_user
- **Date Discovered:** December 29, 2026
- **Root Cause:** Not established
- **Reproducibility:** Observed across all six products
  during the exploratory testing session.

### Description

When logged in as error_user, product descriptions
are missing from the individual product details pages.

The product details page displays the product name,
image, price and Add to cart button. However, the
associated product description is not displayed.

The product description remains visible on the
inventory page.

Additional exploratory testing confirmed that this
behaviour affects all six products in the inventory.

A baseline comparison using standard_user confirmed
that the Sauce Labs Backpack description is displayed
correctly on its product details page.

### Preconditions

- SauceDemo is accessible.
- User is logged in as error_user.
- The inventory page is displayed.
- Products are available for selection.

### Test Data

| Field             | Value                      |
| ----------------- | -------------------------- |
| Affected username | error_user                 |
| Baseline username | standard_user              |
| Password          | secret_sauce               |
| Products tested   | All six inventory products |

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Enter error_user as the username.
3. Enter secret_sauce as the password.
4. Click Login.
5. Locate Sauce Labs Backpack on the inventory page.
6. Observe the product description on the inventory page.
7. Click the product name.
8. Observe the individual product details page.
9. Verify whether the product description is displayed.
10. Click Back to products.
11. Repeat the verification for the remaining five
    inventory products.

### Expected Result

The individual product details page should display
the appropriate product information, including:

- Product name.
- Product image.
- Product description.
- Product price.
- Add to cart or Remove button, depending on cart state.

The description should correspond to the selected
product and remain consistent with the information
displayed on the inventory page.

### Actual Result

The product details page does not display the
product description when using error_user.

The description is missing across all six tested
products.

For Sauce Labs Backpack, the product name, image,
price of $29.99 and Add to cart button are displayed,
but the description is absent.

### Product-Level Test Execution Results

| Product                           | Expected Description | Actual Description | Result |
| --------------------------------- | -------------------- | ------------------ | ------ |
| Sauce Labs Backpack               | Present              | Missing            | Fail   |
| Sauce Labs Bike Light             | Present              | Missing            | Fail   |
| Sauce Labs Bolt T-Shirt           | Present              | Missing            | Fail   |
| Sauce Labs Fleece Jacket          | Present              | Missing            | Fail   |
| Sauce Labs Onesie                 | Present              | Missing            | Fail   |
| Test.allTheThings() T-Shirt (Red) | Present              | Missing            | Fail   |

### Test Execution Summary

| Metric          | Result |
| --------------- | ------ |
| Products tested | 6      |
| Passed          | 0      |
| Failed          | 6      |
| Blocked         | 0      |
| Failure rate    | 100%   |

The failure rate applies specifically to product
description verification using error_user.

### Baseline Comparison

A comparison test was performed using standard_user
to establish the expected product details behaviour.

| Account       | Product             | Description | Result |
| ------------- | ------------------- | ----------- | ------ |
| standard_user | Sauce Labs Backpack | Present     | Pass   |
| error_user    | Sauce Labs Backpack | Missing     | Fail   |

The comparison establishes that the missing Backpack
description is inconsistent with the baseline
application behaviour.

The remaining five products were verified using
error_user. Their individual standard_user baseline
comparisons were not performed during this investigation.

### Business and User Impact

Customers rely on product descriptions to understand
product features and make informed purchasing
decisions.

Missing descriptions could result in:

- Insufficient product information.
- Reduced customer confidence.
- Difficulty comparing products.
- Additional navigation between product pages.
- Increased customer frustration.
- Potentially reduced purchase conversion rates.

These are potential business impacts in a production
e-commerce environment, not measured business losses.

### Severity and Priority Justification

**Severity: Medium (S3)**

The defect affects the presentation of important
product information across all six tested products.

However, the product description remains accessible
from the inventory page, and this defect does not
independently establish that purchasing functionality
is blocked.

**Priority: P2**

The issue should be addressed because product
information is an important part of the customer
shopping experience.

### Workaround

Customers can return to the inventory page to read
the product description.

This workaround requires additional navigation and
does not restore the missing information on the
individual product details page.

### Screenshot Evidence

#### Evidence 1 - Backpack Description Missing

![Backpack description missing for error_user](../screenshots/bugs/BUG-007-error-user-backpack-description-missing.png)

#### Evidence 2 - Bike Light Description Missing

![Bike Light description missing for error_user](../screenshots/bugs/BUG-007-error-user-bike-light-description-missing.png)

#### Evidence 3 - Fleece Jacket Description Missing

![Fleece Jacket description missing for error_user](../screenshots/bugs/BUG-007-error-user-fleece-jacket-description-missing.png)

#### Evidence 4 - Standard User Baseline

![Backpack description displayed correctly for standard_user](../screenshots/bugs/BUG-007-standard-user-backpack-description-present.png)

### Recommended Resolution

Investigate the retrieval and rendering of product
description data on the individual product details
page.

Verify that the description associated with the
selected product is available and displayed correctly.

Ensure that the product details page presents
consistent information across supported user accounts.

The underlying technical cause has not been
independently established.

### Recommended Regression Testing

After a fix is implemented, verify:

- Product descriptions appear for all six products.
- Descriptions correspond to the selected products.
- Inventory and product details descriptions match.
- Product names, images and prices remain correct.
- Product details navigation continues to work.
- Add to cart functionality is not affected by the fix.
- Product information remains consistent across
  supported accounts.
- Descriptions display correctly across desktop
  and mobile viewports.
- Behaviour is consistent across Chrome, Firefox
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

## BUG-008: Last Name Input Is Ignored During Checkout

### Defect Information

- **Bug ID:** BUG-008
- **Module:** Checkout Information
- **Test Case:** ERR-10
- **Severity:** Medium (S3)
- **Priority:** P2
- **Defect Type:** Functional / Data Entry
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Affected Account:** error_user
- **Root Cause:** Not established
- **Related Defects:** BUG-006, BUG-009

### Description

When logged in as error_user, the Last Name field
on the checkout information page does not retain
the user's input.

The First Name and Postal Code fields accept input
correctly, but attempting to enter a last name
leaves the Last Name field empty.

Unlike BUG-006, the attempted Last Name input does
not modify the First Name field.

### Preconditions

- User is logged in as error_user.
- Sauce Labs Backpack has been added to the cart.
- The checkout information page is displayed.

### Test Data

| Field       | Value        |
| ----------- | ------------ |
| Username    | error_user   |
| Password    | secret_sauce |
| First Name  | John         |
| Last Name   | Smith        |
| Postal Code | E2L 1A1      |

### Steps to Reproduce

1. Log in using error_user.
2. Add Sauce Labs Backpack to the shopping cart.
3. Open the shopping cart.
4. Click Checkout.
5. Enter John in the First Name field.
6. Attempt to enter Smith in the Last Name field.
7. Enter E2L 1A1 in the Postal Code field.
8. Observe the values retained by each field.

### Expected Result

Each checkout information field should accept
and retain its corresponding input independently.

The Last Name field should retain the entered
surname.

### Actual Result

The First Name and Postal Code fields accept input.

The Last Name field ignores the attempted input
and remains empty.

### Test Execution Results

| Field       | Expected Behaviour | Actual Behaviour | Result |
| ----------- | ------------------ | ---------------- | ------ |
| First Name  | Accepts input      | Accepts input    | Pass   |
| Last Name   | Accepts input      | Input ignored    | Fail   |
| Postal Code | Accepts input      | Accepts input    | Pass   |

### Comparison with BUG-006

| Behaviour                       | problem_user | error_user |
| ------------------------------- | ------------ | ---------- |
| Last Name accepts input         | No           | No         |
| First Name incorrectly modified | Yes          | No         |
| Checkout overview accessible    | No           | Yes        |

The two accounts exhibit different input-handling
behaviour. A common technical cause has not been
established.

### Business and User Impact

Customers cannot provide complete personal
information during checkout.

In a production application, this could result in
incomplete customer records, fulfilment difficulties
and increased customer support requirements.

### Severity and Priority Justification

Medium severity is assigned because the defect
prevents entry of required customer information
but does not independently prevent progression
to the checkout overview.

Priority P2 is assigned because customer
information accuracy is important to the
purchase workflow.

### Workaround

No successful workaround for entering the Last
Name has been established.

### Screenshot Evidence

![Checkout before Last Name input](../screenshots/bugs/BUG-008-before-last-name-input.png)

![Last Name remains empty after attempted input](../screenshots/bugs/BUG-008-after-last-name-input.png)

### Recommended Resolution

Investigate the input handling and form state
associated with the Last Name field.

Ensure that valid input is retained and associated
with the correct customer information field.

### Recommended Regression Testing

- Enter valid values in all checkout fields.
- Verify that each field retains its own value.
- Edit and clear the Last Name field.
- Verify that First Name remains unchanged.
- Verify mandatory field validation.
- Verify checkout progression with valid data.
- Repeat across supported browsers and accounts.

### Additional Notes

This defect was observed in a deliberately
fault-injected demonstration application.

The underlying technical cause has not been
independently established.

---

## BUG-009: Checkout Allows Progression with an Empty Mandatory Last Name Field

### Defect Information

- **Bug ID:** BUG-009
- **Module:** Checkout Validation
- **Test Case:** ERR-11 (Negative Validation)
- **Severity:** High (S2)
- **Priority:** P1
- **Defect Type:** Functional / Input Validation
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Affected Account:** error_user
- **Root Cause:** Not established
- **Related Defect:** BUG-008

### Description

The checkout information page allows error_user
to proceed to the checkout overview without
providing a Last Name.

The Last Name field is expected to be mandatory,
based on the validation behaviour observed during
standard_user testing.

A controlled negative test was performed by
intentionally leaving the Last Name field empty
without attempting to populate it.

The application permitted checkout progression
despite the missing mandatory information.

### Preconditions

- User is logged in as error_user.
- Sauce Labs Backpack is present in the cart.
- The checkout information page is displayed.

### Test Data

| Field       | Value               |
| ----------- | ------------------- |
| First Name  | John                |
| Last Name   | Intentionally empty |
| Postal Code | E2L 1A1             |
| Product     | Sauce Labs Backpack |
| Quantity    | 1                   |

### Steps to Reproduce

1. Log in using error_user.
2. Add Sauce Labs Backpack to the cart.
3. Navigate to the shopping cart.
4. Click Checkout.
5. Enter John in the First Name field.
6. Leave the Last Name field intentionally empty.
7. Enter E2L 1A1 in the Postal Code field.
8. Click Continue.
9. Observe the resulting application behaviour.

### Expected Result

The application should prevent progression to
the checkout overview and display:

"Error: Last Name is required"

The customer should remain on the checkout
information page until all mandatory fields
contain valid information.

### Actual Result

The application allows progression to the
checkout overview despite the empty Last Name.

The mandatory Last Name validation does not
prevent navigation.

### Validation Comparison

| Account       | Last Name | Expected Behaviour | Actual Behaviour | Result |
| ------------- | --------- | ------------------ | ---------------- | ------ |
| standard_user | Empty     | Block progression  | Validation error | Pass   |
| problem_user  | Empty     | Block progression  | Validation error | Pass   |
| error_user    | Empty     | Block progression  | Overview opens   | Fail   |

### Investigation Notes

The negative validation test was performed
independently of the attempted Last Name input.

This demonstrates that the application permits
progression even when the field is deliberately
left empty.

The investigation establishes a failure in
observable application validation behaviour.

Server-side validation and data persistence
were not independently examined.

### Business and User Impact

Missing mandatory customer information may
result in incomplete order records.

Potential consequences in a production
application include:

- Inaccurate customer information.
- Order fulfilment difficulties.
- Customer identification problems.
- Increased manual data correction.
- Inconsistent validation across user accounts.

No completed order containing incomplete
customer information was verified.

### Severity and Priority Justification

High severity is assigned because mandatory
customer information validation is not enforced
during a core purchasing workflow.

Priority P1 is assigned because incomplete
customer information may affect downstream
order processing and data integrity.

### Screenshot Evidence

![Checkout with intentionally empty Last Name](../screenshots/bugs/BUG-009-empty-last-name.png)

![Checkout overview accessible with missing Last Name](../screenshots/bugs/BUG-009-checkout-overview.png)

### Recommended Resolution

Ensure that mandatory checkout information
is validated consistently before progression.

The application should reject incomplete
customer information and display an appropriate
validation message.

Where applicable, mandatory information should
also be validated by the backend.

### Recommended Regression Testing

- Empty First Name validation.
- Empty Last Name validation.
- Empty Postal Code validation.
- All mandatory fields empty.
- Whitespace-only input.
- Valid customer information.
- Correct validation message display.
- Consistent validation across user accounts.
- Prevention of progression with incomplete data.

### Additional Notes

This report documents observed behaviour in
a deliberately fault-injected QA demonstration
application.

The technical cause has not been independently
established.

---

## BUG-010: Finish Button Fails to Complete the Purchase

### Defect Information

- **Bug ID:** BUG-010
- **Module:** Checkout Overview / Order Completion
- **Test Case:** ERR-13
- **Severity:** Critical (S1)
- **Priority:** P1
- **Defect Type:** Functional / Transaction Workflow
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Affected Account:** error_user
- **Root Cause:** Not established
- **Related Defects:** BUG-008, BUG-009
- **Reproducibility:** Observed during exploratory
  testing. Fresh-session retest pending.

### Description

When logged in as error_user, clicking the Finish
button on the checkout overview page does not
complete the purchase.

The checkout overview displays the expected
product and correct financial calculations.

However, clicking Finish produces no observable
progression to the order confirmation page.

### Preconditions

- User is logged in as error_user.
- Sauce Labs Backpack is present in the cart.
- The checkout information page has been submitted.
- The checkout overview page is displayed.

### Test Data

| Field          | Value               |
| -------------- | ------------------- |
| Username       | error_user          |
| Product        | Sauce Labs Backpack |
| Quantity       | 1                   |
| First Name     | John                |
| Last Name      | Empty               |
| Postal Code    | E2L 1A1             |
| Item subtotal  | $29.99              |
| Expected tax   | $2.40               |
| Expected total | $32.39              |

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Log in using error_user.
3. Add Sauce Labs Backpack to the cart.
4. Navigate to the shopping cart.
5. Click Checkout.
6. Enter the First Name and Postal Code.
7. Leave the Last Name field empty.
8. Click Continue.
9. Verify that the checkout overview is displayed.
10. Verify the selected product and financial values.
11. Click Finish.
12. Observe whether the order confirmation page opens.

### Expected Result

For a valid checkout, clicking Finish should
complete the purchase and navigate to the order
confirmation page.

If the order cannot be completed because of
invalid or missing customer information, the
application should display an appropriate error
and provide a recovery path.

### Actual Result

The Finish button does not produce an observable
response.

The checkout overview remains displayed.

The order confirmation page does not appear.

No successful purchase completion is observed.

### Financial Calculation Verification

| Calculation   | Expected | Actual | Result |
| ------------- | -------- | ------ | ------ |
| Item subtotal | $29.99   | $29.99 | Pass   |
| Tax           | $2.40    | $2.40  | Pass   |
| Order total   | $32.39   | $32.39 | Pass   |

The expected tax was calculated using the 8%
rate observed during baseline application testing.

This rate is not presented as a formal business
requirement or real-world tax rate.

### Checkout Execution Results

| Test Scenario                | Result  |
| ---------------------------- | ------- |
| Checkout overview displayed  | Pass    |
| Correct product displayed    | Pass    |
| Correct subtotal             | Pass    |
| Correct tax                  | Pass    |
| Correct total                | Pass    |
| Finish completes purchase    | Fail    |
| Order confirmation displayed | Blocked |

### Investigation Limitations

The checkout information submitted during this
test contained an empty Last Name because of
the observed input and validation defects.

It has not been established whether the Finish
button failure is independent of the missing
customer information.

No backend transaction, payment processing or
order persistence was independently verified.

### Business and User Impact

The observed behaviour prevents the customer
from completing the purchase.

In a production e-commerce application, similar
behaviour could result in:

- Abandoned purchases.
- Lost sales opportunities.
- Customer uncertainty regarding order status.
- Repeated order submission attempts.
- Increased customer support requests.

These are potential impacts rather than measured
production losses.

### Severity and Priority Justification

Critical severity is assigned because the
observed scenario blocks the final stage of
a core purchasing workflow.

Priority P1 is assigned because customers
cannot complete the tested purchase.

The classification applies to the affected
account and tested scenario, not all users.

### Workaround

No successful workaround has been established
for the affected account.

### Screenshot Evidence

#### Evidence 1 - Checkout Before Finish

![Checkout overview before clicking Finish](../screenshots/bugs/BUG-010-checkout-before-finish.png)

#### Evidence 2 - Checkout After Finish

![Checkout overview remains after clicking Finish](../screenshots/bugs/BUG-010-checkout-after-finish.png)

### Recommended Resolution

Investigate the order submission event handling
associated with the Finish button.

Determine whether the failure is related to
incomplete customer information or another
application error.

Ensure that valid orders can be completed
successfully.

If an order cannot be completed, provide a
clear error message and recovery instructions.

### Recommended Regression Testing

- Complete checkout with valid customer data.
- Verify mandatory customer information.
- Complete a single-product purchase.
- Complete a multiple-product purchase.
- Verify subtotal, tax and total calculations.
- Verify Finish button functionality.
- Verify order confirmation navigation.
- Verify cart state after successful completion.
- Verify handling of incomplete customer data.
- Repeat across supported browsers and accounts.

### Additional Notes

SauceDemo is a deliberately fault-injected
demonstration application.

This report documents observed application
behaviour for a QA portfolio project.

No application source code changes or production
fixes have been performed.

---

## BUG-011: Incorrect Backpack Image Displayed on Inventory Page

### Defect Information

- **Bug ID:** BUG-011
- **Module:** Inventory / Product Images
- **Test Case:** VIS-01
- **Severity:** Medium (S3)
- **Priority:** P2
- **Defect Type:** Visual / Data Consistency
- **Status:** Open
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Affected Account:** visual_user
- **Baseline Account:** standard_user
- **Affected Product:** Sauce Labs Backpack
- **Root Cause:** Not established
- **Related Defect:** BUG-001

### Description

When logged in as visual_user, the Sauce Labs
Backpack displays an incorrect product image
on the inventory page.

However, when the customer selects the Backpack
and navigates to its individual product details
page, the correct Backpack image is displayed.

This creates an inconsistency between the
inventory page and the product details page.

The observed defect may cause customers to
misidentify the product while browsing the
inventory.

### Preconditions

- SauceDemo is accessible.
- User is logged in as visual_user.
- The inventory page is displayed.
- Sauce Labs Backpack is available.

### Test Data

| Field             | Value               |
| ----------------- | ------------------- |
| Affected username | visual_user         |
| Baseline username | standard_user       |
| Password          | secret_sauce        |
| Product           | Sauce Labs Backpack |

### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Enter visual_user as the username.
3. Enter secret_sauce as the password.
4. Click Login.
5. Locate Sauce Labs Backpack on the inventory page.
6. Observe the displayed product image.
7. Click the Sauce Labs Backpack product name.
8. Observe the image on the product details page.
9. Compare the images displayed on both pages.

### Expected Result

The Sauce Labs Backpack should display the
correct corresponding product image on both
the inventory and product details pages.

Product images should remain consistent with
the selected product name and description.

Navigating between application pages should
not introduce an incorrect product image.

### Actual Result

The Sauce Labs Backpack displays an incorrect
image on the inventory page.

After navigating to the individual product
details page, the correct Backpack image
is displayed.

The product image is therefore inconsistent
across the two application pages.

### Test Execution Results

| Verification                   | Expected Result      | Actual Result        | Status |
| ------------------------------ | -------------------- | -------------------- | ------ |
| Backpack inventory image       | Correct image        | Incorrect image      | Fail   |
| Backpack details image         | Correct image        | Correct image        | Pass   |
| Product details navigation     | Correct product page | Correct product page | Pass   |
| Image consistency across pages | Consistent           | Inconsistent         | Fail   |

### Comparison with Related Defect BUG-001

| Behaviour                      | BUG-001          | BUG-011             |
| ------------------------------ | ---------------- | ------------------- |
| Affected account               | problem_user     | visual_user         |
| Reported inventory image scope | All six products | Sauce Labs Backpack |
| Incorrect inventory image      | Yes              | Yes                 |
| Correct Backpack details image | Not established  | Yes                 |

Although both defects involve incorrect
product images, the observed scope and
application behaviour differ.

A shared underlying technical cause has
not been independently established.

### Business and User Impact

Product images help customers identify
products and make informed purchasing
decisions.

Incorrect product images could result in:

- Product misidentification.
- Customer confusion.
- Reduced confidence in product information.
- Difficulty comparing products.
- Additional navigation to verify products.
- Potentially reduced purchase conversion rates.

These are potential impacts in a production
e-commerce environment rather than measured
business losses.

### Severity and Priority Justification

**Severity: Medium (S3)**

The defect affects the accuracy of product
information displayed to customers.

However, the correct image remains accessible
on the individual product details page.

No independent purchase-blocking behaviour
was established for this image defect.

**Priority: P2**

The issue should be addressed because accurate
product images are important to the customer
shopping experience.

### Workaround

Customers can open the Sauce Labs Backpack
product details page to view the correct image.

This workaround requires additional navigation
and does not correct the inventory image.

### Screenshot Evidence

#### Evidence 1 - Incorrect Inventory Image

![Incorrect Backpack image for visual_user](../screenshots/bugs/BUG-011-incorrect-backpack-inventory-image.png)

#### Evidence 2 - Correct Product Details Image

![Correct Backpack details image for visual_user](../screenshots/bugs/BUG-011-correct-backpack-details-image.png)

#### Evidence 3 - Standard User Baseline

![Correct Backpack inventory image for standard_user](../screenshots/bugs/BUG-011-standard-user-backpack-image.png)

### Recommended Resolution

Investigate the association between product
records and their corresponding image
resources on the inventory page.

Verify that the correct image is retrieved
and displayed for Sauce Labs Backpack.

Ensure that inventory and product details
pages display consistent product images.

The underlying technical cause has not been
independently established.

### Recommended Regression Testing

After a fix is implemented, verify:

- Correct Backpack image on the inventory page.
- Correct Backpack image on the details page.
- Correct images for all six inventory products.
- Image consistency between application pages.
- Image consistency after page reload.
- Image consistency after back navigation.
- Image accuracy after product sorting.
- Image accuracy across supported user accounts.
- Image rendering across desktop and mobile viewports.
- Image accuracy across Chrome, Firefox and Edge.

### Investigation Limitations

The incorrect Backpack inventory image was
reported during manual exploratory testing.

The remaining products have not been individually
documented in this defect investigation.

Image behaviour across repeated fresh sessions
has not been independently established.

### Additional Notes

SauceDemo is a deliberately fault-injected
demonstration application designed for
software testing practice.

This report documents observed application
behaviour as part of a QA portfolio project.

No application source code changes or
production fixes have been performed.

---

## BUG-012: Inconsistent and Unstable Product Pricing Across Application Pages

### Defect Information

- **Bug ID:** BUG-012
- **Module:** Inventory / Product Details / Pricing
- **Test Case:** VIS-07
- **Severity:** High (S2)
- **Priority:** P1
- **Defect Type:** Functional / Data Consistency
- **Status:** Open - Confirmed
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Affected Account:** visual_user
- **Baseline Account:** standard_user
- **Affected Products:** All six tested inventory products
- **Root Cause:** Not established

### Description

When logged in as visual_user, product prices
displayed on the inventory page are inconsistent
with the prices displayed on individual product
details pages.

Additional exploratory testing revealed that
inventory prices change unexpectedly whenever
the inventory page is reloaded or revisited
through back navigation.

All six tested products displayed price
discrepancies during the initial investigation.

An unexpected Bolt T-Shirt details price of
$1.99 was initially recorded. However, subsequent
testing displayed the correct product details
price. The initial discrepancy was not reproduced.

A separate shopping cart investigation using
Sauce Labs Backpack demonstrated that its
shopping cart price remained correct despite
the incorrect inventory price.

During subsequent checkout testing, the
application returned to the shopping cart
instead of displaying the checkout overview.

This checkout navigation failure is being
investigated separately from the pricing defect.

### Preconditions

- SauceDemo is accessible.
- User is logged in as visual_user.
- The inventory page is displayed.
- All six inventory products are available.
- The shopping cart is empty before the
  single-product cart verification.

### Test Data

| Field                     | Value                      |
| ------------------------- | -------------------------- |
| Affected username         | visual_user                |
| Baseline username         | standard_user              |
| Password                  | secret_sauce               |
| Products tested           | All six inventory products |
| Cart verification product | Sauce Labs Backpack        |
| Product quantity          | 1                          |
| Backpack reference price  | $29.99                     |

### Scenario 1 - Inconsistent Prices Across Application Pages

#### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Enter visual_user as the username.
3. Enter secret_sauce as the password.
4. Click Login.
5. Locate Sauce Labs Backpack on the inventory page.
6. Record the displayed inventory price.
7. Click the product name.
8. Record the price on the product details page.
9. Compare the inventory and details prices.
10. Return to the inventory page.
11. Repeat the process for the remaining five products.

#### Expected Result

The price displayed on the inventory page
should match the price displayed on the
corresponding product details page unless
a legitimate pricing adjustment applies
and is clearly communicated.

Customers should receive consistent pricing
information when navigating between
application pages.

#### Actual Result

The inventory and product details pages
displayed different prices for all six
tested products during the initial
exploratory testing session.

### Initial Product-Level Price Verification

| Product                           | Inventory Price | Details Price | Difference | Result |
| --------------------------------- | --------------: | ------------: | ---------: | ------ |
| Sauce Labs Backpack               |          $99.94 |        $29.99 |    +$69.95 | Fail   |
| Sauce Labs Bike Light             |          $52.00 |         $9.99 |    +$42.01 | Fail   |
| Sauce Labs Bolt T-Shirt           |           $3.49 |         $1.99 |     +$1.50 | Fail   |
| Sauce Labs Fleece Jacket          |          $87.41 |        $49.99 |    +$37.42 | Fail   |
| Sauce Labs Onesie                 |          $23.30 |         $7.99 |    +$15.31 | Fail   |
| Test.allTheThings() T-Shirt (Red) |           $1.81 |        $15.99 |    -$14.18 | Fail   |

The recorded values represent observations
from the initial exploratory testing session.

The exact inventory prices may differ
during subsequent test executions because
the displayed values change after page
reloads and navigation.

The initially recorded Bolt T-Shirt details
price was not reproduced during subsequent
testing. Its details page displayed the
correct price during the retest.

### Scenario 2 - Inventory Prices Change After Page Reload

#### Steps to Reproduce

1. Log in using visual_user.
2. Navigate to the inventory page.
3. Record the displayed product prices.
4. Reload the page using Ctrl + R.
5. Observe the newly displayed product prices.
6. Compare them with the previously recorded values.
7. Repeat the reload operation.

#### Expected Result

Product prices should remain consistent
across page reloads unless a legitimate
pricing update has occurred.

Reloading the inventory page should not
introduce unexplained changes to product
prices.

#### Actual Result

The displayed inventory prices change
after the page is reloaded.

Repeated reload operations were reported
to produce different displayed prices.

This prevents customers from consistently
identifying product prices while browsing
the inventory.

The exact number of reload attempts was
not recorded during the initial
exploratory testing session.

### Scenario 3 - Inventory Prices Change After Back Navigation

#### Steps to Reproduce

1. Log in using visual_user.
2. Navigate to the inventory page.
3. Record the displayed product prices.
4. Open an individual product details page.
5. Return to the inventory page using back navigation.
6. Record the newly displayed inventory prices.
7. Compare them with the previously recorded values.

#### Expected Result

Navigating between the inventory and
product details pages should not
unexpectedly change product prices.

Customers should be able to return to the
inventory page without encountering
unexplained pricing changes.

#### Actual Result

The displayed inventory prices change
after returning to the inventory page.

The pricing information is therefore
unstable across application navigation.

### Scenario 4 - Product Details Price Retesting

During the initial investigation, the Sauce
Labs Bolt T-Shirt displayed a recorded details
price of $1.99 instead of the previously
recorded reference price of $15.99.

During subsequent testing, the correct
product details price was displayed.

#### Retest Results

| Verification               | Initial Result | Retest Result |
| -------------------------- | -------------- | ------------- |
| Bolt T-Shirt details price | Fail           | Pass          |

The initial discrepancy was not reproduced
during retesting.

Further investigation would be required to
determine whether the initial observation
represented intermittent application behaviour
or a recording error.

The confirmed pricing defect primarily
concerns the inconsistent and unstable
prices displayed on the inventory page.

### Scenario 5 - Shopping Cart Price Verification

A separate investigation was performed
to determine whether the incorrect
inventory pricing affected the shopping
cart price.

#### Steps to Reproduce

1. Log in using visual_user.
2. Ensure the shopping cart is empty.
3. Locate Sauce Labs Backpack.
4. Observe its inventory price.
5. Add Sauce Labs Backpack to the shopping cart.
6. Open the shopping cart.
7. Record the displayed product price.
8. Compare the shopping cart price with the
   reference product price.

#### Expected Result

The shopping cart should display the
correct product price.

The Sauce Labs Backpack should retain
its reference price of $29.99.

#### Actual Result

The shopping cart displayed the correct
Sauce Labs Backpack price of $29.99.

The incorrect inventory price did not
carry over into the tested shopping cart.

#### Shopping Cart Verification Results

| Verification                 | Expected | Actual | Result |
| ---------------------------- | -------: | -----: | ------ |
| Backpack shopping cart price |   $29.99 | $29.99 | Pass   |

Shopping cart pricing for the remaining
five products was not independently
verified during this investigation.

### Scenario 6 - Checkout Financial Verification

An additional investigation was performed
to determine whether the inconsistent
inventory prices affected checkout
financial calculations.

During the initial investigation, correct
checkout financial values were recorded.

However, during subsequent testing, the
application returned to the shopping cart
instead of displaying the checkout overview.

As a result, the checkout financial
verification could not be completed
during the latest retest.

#### Expected Financial Calculations

| Field         | Expected Value |
| ------------- | -------------: |
| Product price |         $29.99 |
| Quantity      |              1 |
| Item subtotal |         $29.99 |
| Tax           |          $2.40 |
| Final total   |         $32.39 |

#### Calculation Verification

- Product price: $29.99
- Quantity: 1
- Expected subtotal: $29.99
- Observed application tax rate: 8%
- Calculated tax: $29.99 x 0.08 = $2.3992
- Rounded tax: $2.40
- Expected total: $29.99 + $2.40 = $32.39

The 8% tax rate is based on previously
observed SauceDemo application behaviour
rather than a formal business requirement
or real-world tax rate.

#### Financial Verification Results

| Verification        | Initial Recorded Result | Latest Retest |
| ------------------- | ----------------------- | ------------- |
| Backpack cart price | $29.99 - Pass           | $29.99 - Pass |
| Checkout subtotal   | $29.99 - Pass           | Blocked       |
| Checkout tax        | $2.40 - Pass            | Blocked       |
| Checkout total      | $32.39 - Pass           | Blocked       |

The latest checkout financial verification
could not be completed because the application
did not reach the checkout overview page.

The previously recorded checkout values
could not be reconfirmed during the
latest retest.

The checkout navigation failure is being
investigated separately.

A relationship between the pricing defect
and the checkout navigation failure has
not been established.

### Test Execution Summary

| Verification                               | Result  |
| ------------------------------------------ | ------- |
| Products tested for price consistency      | 6       |
| Products with consistent initial prices    | 0       |
| Products with inconsistent initial prices  | 6       |
| Initial product price mismatch rate        | 100%    |
| Inventory price stability after reload     | Fail    |
| Inventory price stability after navigation | Fail    |
| Bolt T-Shirt details price retest          | Pass    |
| Backpack shopping cart price               | Pass    |
| Checkout overview navigation retest        | Fail    |
| Checkout subtotal retest                   | Blocked |
| Checkout tax retest                        | Blocked |
| Checkout total retest                      | Blocked |

### Investigation Findings

The investigation identified the following
pricing-related behaviours:

- All six tested products displayed
  inconsistent inventory and details prices
  during the initial investigation.

- Inventory prices changed after page reloads.

- Inventory prices changed after returning
  to the inventory page.

- The initially recorded Bolt T-Shirt
  details price discrepancy was not
  reproduced during retesting.

- The tested Backpack shopping cart price
  remained correct.

- Checkout financial verification was
  blocked during the latest retest due
  to an unexpected navigation failure.

The observed inventory pricing symptoms
have been grouped under a single pricing
consistency defect.

A shared underlying technical cause has
not been independently established.

### Business and User Impact

Accurate pricing information is a core
requirement of an e-commerce application.

Customers rely on displayed prices when
comparing products, evaluating affordability
and making purchasing decisions.

In a production environment, similar
behaviour could result in:

- Misleading product pricing.
- Incorrect purchasing decisions.
- Difficulty comparing products.
- Unexpected differences between inventory
  and shopping cart prices.
- Reduced customer confidence.
- Pricing disputes.
- Shopping cart abandonment.
- Increased customer support requests.
- Potential revenue loss.

Customers may decide not to purchase
products because their displayed inventory
prices are significantly higher than
their correct reference prices.

Alternatively, customers may expect lower
prices based on incorrect inventory
information and encounter higher prices
later in the purchasing workflow.

Actual financial losses, incorrect charges
or incorrect completed transactions were
not established during this investigation.

### Severity and Priority Justification

**Severity: High (S2)**

The defect affects important pricing
information across all six tested
inventory products.

Prices are inconsistent between pages
and change unexpectedly during normal
application navigation.

Although the tested Backpack shopping
cart price remained correct, customers
cannot reliably use inventory prices
to make purchasing decisions.

The defect is not classified as Critical
because incorrect completed transactions
or a complete purchase blockage caused
specifically by the pricing defect have
not been demonstrated.

**Priority: P1**

Accurate and consistent product pricing
is essential to an e-commerce application.

The defect should receive high remediation
priority before production release because
it affects the reliability of product
information presented to customers.

### Workaround

Customers can navigate to individual
product details pages to verify displayed
product prices.

For the tested Sauce Labs Backpack,
the product details page and shopping
cart displayed the correct reference price.

The Bolt T-Shirt also displayed its
correct details price during retesting.

However, price consistency across all
products and subsequent navigation events
has not been fully established.

Therefore, viewing the product details
page or shopping cart may provide a
temporary workaround, but its reliability
across all affected products has not
been confirmed.

### Screenshot Evidence

#### Evidence 1 - Inventory Prices Before Reload

The following screenshot captures the
inventory prices displayed before
reloading the page.

![Initial inventory prices](../screenshots/bugs/BUG-012-inventory-before-reload.png)

#### Evidence 2 - Inventory Prices After Reload

The following screenshot demonstrates
the changed inventory prices after
reloading the page.

![Changed inventory prices after reload](../screenshots/bugs/BUG-012-inventory-after-reload.png)

#### Evidence 3 - Inventory Prices After Back Navigation

The following screenshot captures the
inventory prices after returning from
a product details page.

![Changed inventory prices after navigation](../screenshots/bugs/BUG-012-inventory-after-back-navigation.png)

#### Evidence 4 - Correct Backpack Details Price

The following screenshot demonstrates
the Backpack details page displaying
the correct reference price.

![Backpack details price](../screenshots/bugs/BUG-012-backpack-details-price.png)

#### Evidence 5 - Correct Backpack Shopping Cart Price

The following screenshot demonstrates
that the Backpack shopping cart price
remains correct despite the incorrect
inventory pricing.

![Backpack shopping cart price](../screenshots/bugs/BUG-012-cart-price.png)

#### Evidence 6 - Standard User Baseline Prices

The following screenshot provides the
standard_user inventory pricing baseline
for comparison with the affected account.

![Standard user inventory prices](../screenshots/bugs/BUG-012-standard-user-inventory-prices.png)

### Recommended Resolution

Investigate the source and rendering
of product pricing information across
the inventory, product details and
shopping cart pages.

Ensure that all application pages use
consistent and authoritative pricing
information.

Investigate why inventory prices change
after page reloads and back navigation.

Verify that product prices are not
unexpectedly modified during application
navigation or rendering.

Ensure that displayed prices remain
consistent throughout the purchasing
workflow.

Investigate the checkout navigation
failure separately before completing
checkout financial regression testing.

The underlying technical cause of the
pricing defect has not been independently
established.

### Recommended Regression Testing

After a fix is implemented, verify:

- Correct inventory prices for all six products.
- Correct individual product details prices.
- Price consistency between application pages.
- Price stability after repeated page reloads.
- Price stability after back navigation.
- Price consistency after product sorting.
- Price consistency after adding products.
- Price consistency after removing products.
- Correct shopping cart prices for all products.
- Correct single-product checkout subtotals.
- Correct multi-product checkout subtotals.
- Correct tax calculations.
- Correct checkout totals.
- Price consistency across supported accounts.
- Price consistency across fresh browser sessions.
- Price consistency across desktop viewports.
- Price consistency across mobile viewports.
- Price consistency across Chrome, Firefox and Edge.

Checkout-related regression tests should
be completed once the checkout overview
is accessible.

### Investigation Limitations

The initial inventory and product details
prices represent observations recorded
during the exploratory testing session.

The exact number of reload and navigation
attempts was not recorded.

The initially recorded Bolt T-Shirt
details price discrepancy was not
reproduced during subsequent testing.

Shopping cart pricing was independently
verified only for Sauce Labs Backpack.

Shopping cart pricing for the remaining
five products was not verified.

Checkout financial calculations could not
be reconfirmed during the latest retest
because the checkout overview was
inaccessible.

The stability of individual product
details prices across repeated reloads
has not been fully established.

No backend pricing records, application
source code or completed financial
transactions were independently examined.

### Additional Notes

SauceDemo is a deliberately fault-injected
demonstration application designed for
software testing practice.

This report documents observed application
behaviour as part of a QA portfolio project.

The severity and priority classifications
represent proposed QA assessments based
on potential user and business impact.

No application source code changes,
production transactions or production
fixes were performed.

### Subsequent Checkout Retest

A subsequent controlled checkout investigation
was performed after resetting the application
state, closing all browser windows and
starting a fresh session.

All 11 targeted checkout workflow
verification checks passed.

The checkout overview was successfully
displayed, the purchase was completed,
and the order confirmation page appeared.

The previously observed checkout navigation
failure was not reproduced.

Refer to INV-001 in ExploratoryTesting.md
for the complete investigation results.

The successful checkout retest does not
invalidate the independently observed
inventory pricing inconsistencies.

BUG-012 remains open with High severity
(S2) and P1 priority.

---

## BUG-013: Misaligned Shopping Cart and Checkout Controls

### Defect Information

- **Bug ID:** BUG-013
- **Module:** User Interface / Layout
- **Test Cases:** VIS-03, VIS-05
- **Severity:** Low (S4)
- **Priority:** P3
- **Defect Type:** Visual / UI Alignment
- **Status:** Open - Confirmed
- **Environment:** Windows 11, Google Chrome
- **Application:** https://www.saucedemo.com/
- **Affected Account:** visual_user
- **Baseline Account:** standard_user
- **Affected Components:** Shopping cart icon and Checkout button
- **Root Cause:** Not established

### Description

When logged in as visual_user, certain user
interface controls are displayed in incorrect
positions compared with the standard_user
application layout.

The shopping cart icon is positioned too low
within the application header.

Additionally, the Checkout button on the
shopping cart page is positioned too high
compared with its expected location.

Both affected controls remain clickable
and functional during the tested interactions.

The defect therefore affects visual
consistency and interface presentation
rather than directly preventing interaction
with the affected controls.

### Preconditions

- SauceDemo is accessible.
- Both standard_user and visual_user
  accounts are available.
- Google Chrome is running.
- The inventory page is accessible.
- At least one product is available
  to add to the shopping cart.

### Test Data

| Field                | Value               |
| -------------------- | ------------------- |
| Affected username    | visual_user         |
| Baseline username    | standard_user       |
| Password             | secret_sauce        |
| Test product         | Sauce Labs Backpack |
| Affected component 1 | Shopping cart icon  |
| Affected component 2 | Checkout button     |

### Scenario 1 - Shopping Cart Icon Misalignment

#### Steps to Reproduce

1. Navigate to https://www.saucedemo.com/.
2. Log in using standard_user.
3. Observe the shopping cart icon position
   within the application header.
4. Record the expected icon placement.
5. Log out of the application.
6. Log in using visual_user.
7. Observe the shopping cart icon position.
8. Compare its placement with the
   standard_user baseline.
9. Click the shopping cart icon.
10. Verify whether the shopping cart opens.

#### Expected Result

The shopping cart icon should be correctly
aligned within the application header.

Its placement should remain visually
consistent across supported user accounts.

The icon should remain accessible and
functional.

#### Actual Result

The shopping cart icon is positioned
too low when logged in as visual_user.

Its placement differs from the expected
position observed under standard_user.

Despite the incorrect alignment, clicking
the shopping cart icon successfully opens
the shopping cart page.

### Scenario 2 - Checkout Button Misalignment

#### Steps to Reproduce

1. Log in using standard_user.
2. Add Sauce Labs Backpack to the cart.
3. Open the shopping cart.
4. Observe the Checkout button position.
5. Record the expected button placement.
6. Log out and start a clean session.
7. Log in using visual_user.
8. Add Sauce Labs Backpack to the cart.
9. Open the shopping cart.
10. Observe the Checkout button position.
11. Compare its placement with the
    standard_user baseline.
12. Click the Checkout button.
13. Verify whether the checkout information
    page opens successfully.

#### Expected Result

The Checkout button should be correctly
positioned within the shopping cart layout.

Its placement should remain consistent
with the expected application design.

Clicking the button should navigate
to the checkout information page.

#### Actual Result

The Checkout button is positioned too high
when logged in as visual_user.

Its placement differs from the expected
position observed under standard_user.

Despite the incorrect positioning, clicking
the Checkout button successfully opens
the checkout information page.

### Test Execution Results

| Verification                     | Expected Result             | Actual Result          | Status |
| -------------------------------- | --------------------------- | ---------------------- | ------ |
| Shopping cart icon alignment     | Correct header alignment    | Positioned too low     | Fail   |
| Shopping cart icon functionality | Shopping cart opens         | Shopping cart opens    | Pass   |
| Checkout button alignment        | Correct cart page alignment | Positioned too high    | Fail   |
| Checkout button functionality    | Information page opens      | Information page opens | Pass   |

### Test Execution Summary

| Metric                        | Result |
| ----------------------------- | -----: |
| Verification checks performed |      4 |
| Passed                        |      2 |
| Failed                        |      2 |
| Blocked                       |      0 |
| Pass rate                     |    50% |
| Failure rate                  |    50% |

These results represent the four targeted
verification checks performed for this
specific defect investigation.

They do not represent the overall
visual_user exploratory testing pass rate.

### Cross-Account Comparison

| Component                        | standard_user | visual_user         |
| -------------------------------- | ------------- | ------------------- |
| Shopping cart icon alignment     | Correct       | Positioned too low  |
| Checkout button alignment        | Correct       | Positioned too high |
| Shopping cart icon functionality | Functional    | Functional          |
| Checkout button functionality    | Functional    | Functional          |

The visual inconsistencies were identified
under visual_user when compared with the
standard_user baseline.

A shared underlying technical cause for
the two alignment issues has not been
independently established.

The issues have been grouped under one
report because both concern incorrect
positioning of shopping-related controls.

### Business and User Impact

Consistent interface layouts help customers
navigate an e-commerce application
efficiently and confidently.

Incorrectly positioned controls may
negatively affect the overall user
experience.

Potential impacts include:

- Reduced visual consistency.
- Reduced interface professionalism.
- Customer confusion.
- Difficulty locating familiar controls.
- Reduced confidence in application quality.
- Potential usability issues at smaller
  screen resolutions.

No direct purchase blockage was established
as a result of the alignment issues.

Both affected controls remained functional
during the tested interactions.

Potential accessibility and mobile
responsiveness impacts have not yet been
independently established.

### Severity and Priority Justification

**Severity: Low (S4)**

The defect affects the visual presentation
and positioning of application controls.

However, both affected controls remain
accessible and functional.

The shopping cart icon successfully opens
the shopping cart page.

The Checkout button successfully opens
the checkout information page.

No functional blockage caused specifically
by the incorrect alignment was established.

**Priority: P3**

The defect should be addressed to improve
interface consistency, usability and
overall application quality.

However, functional defects affecting
product pricing, checkout validation and
purchase completion should receive
higher remediation priority.

### Workaround

No functional workaround is required
for the tested desktop interactions.

Customers can continue using the
shopping cart icon and Checkout button
despite their incorrect positioning.

The visual inconsistency remains present.

### Screenshot Evidence

#### Evidence 1 - Standard User Header Baseline

The following screenshot captures the
expected shopping cart icon placement
under standard_user.

![Correct shopping cart icon alignment](../screenshots/bugs/BUG-013-standard-user-header.png)

#### Evidence 2 - Visual User Header Misalignment

The following screenshot captures the
incorrect shopping cart icon placement
under visual_user.

![Incorrect shopping cart icon alignment](../screenshots/bugs/BUG-013-visual-user-header.png)

#### Evidence 3 - Standard User Checkout Button Baseline

The following screenshot captures the
expected Checkout button placement
under standard_user.

![Correct Checkout button alignment](../screenshots/bugs/BUG-013-standard-user-checkout-button.png)

#### Evidence 4 - Visual User Checkout Button Misalignment

The following screenshot captures the
incorrect Checkout button placement
under visual_user.

![Incorrect Checkout button alignment](../screenshots/bugs/BUG-013-visual-user-checkout-button.png)

### Recommended Resolution

Investigate the layout and positioning
rules applied to the shopping cart icon
and Checkout button.

Review relevant CSS styling, spacing,
alignment and container positioning.

Ensure that both controls are displayed
consistently across supported user
accounts.

Verify that correcting the visual
alignment does not introduce functional
regressions.

The underlying technical cause has not
been independently established.

### Recommended Regression Testing

After a fix is implemented, verify:

- Correct shopping cart icon alignment.
- Correct Checkout button alignment.
- Consistent header layout.
- Consistent shopping cart layout.
- Shopping cart icon functionality.
- Checkout button functionality.
- Correct shopping cart item count display.
- Alignment with an empty shopping cart.
- Alignment with a single-product cart.
- Alignment with a multi-product cart.
- Alignment after page reload.
- Alignment after application navigation.
- Layout consistency across supported accounts.
- Layout consistency across desktop viewports.
- Layout consistency across tablet viewports.
- Layout consistency across mobile viewports.
- Absence of overlapping interface elements.
- Absence of clipped interface controls.
- Compatibility across Chrome, Firefox and Edge.

### Related Observations

A separate checkout navigation issue
was reported during visual_user testing.

Although the Checkout button successfully
opens the checkout information page,
subsequent checkout navigation may return
the customer to the shopping cart instead
of opening the checkout overview.

That behaviour requires a separate
functional investigation.

No causal relationship between the
checkout navigation issue and the visual
alignment defects has been established.

### Investigation Limitations

The defect was identified during manual
desktop exploratory testing.

Exact pixel-level positioning differences
were not measured.

Cross-browser reproduction of these
specific alignment issues has not
been established.

The underlying CSS or application source
code was not independently examined.

### Additional Notes

SauceDemo is a deliberately fault-injected
demonstration application designed for
software testing practice.

This report documents observed application
behaviour as part of a QA portfolio project.

The severity and priority classifications
represent proposed QA assessments based
on observed functionality and potential
user impact.

No application source code changes or
production fixes were performed.

### Additional Investigation - Mobile Responsiveness

#### Test Environment

- **Operating System:** Windows 11
- **Browser:** Google Chrome
- **Testing Method:** Chrome DevTools device emulation
- **Viewport Width:** 390 px
- **Viewport Height:** 844 px
- **Orientation:** Portrait
- **Baseline Account:** standard_user
- **Affected Account:** visual_user
- **Test Cases:** MOB-01 through MOB-08

#### Objective

The objective of this investigation was to
determine whether the previously identified
desktop alignment issues also affected
the application at a mobile viewport size.

Both accounts were tested using identical
viewport dimensions to provide a consistent
comparison.

#### Steps to Reproduce

1. Open Google Chrome.
2. Navigate to https://www.saucedemo.com/.
3. Open Chrome Developer Tools using F12.
4. Enable device emulation using Ctrl + Shift + M.
5. Select Responsive mode.
6. Configure the viewport to 390 x 844 pixels.
7. Log in using standard_user.
8. Inspect the inventory page.
9. Inspect the product details page.
10. Add Sauce Labs Backpack to the shopping cart.
11. Inspect the shopping cart layout.
12. Navigate to the checkout information page.
13. Inspect input fields and navigation controls.
14. Record the baseline results.
15. Repeat the same checks using visual_user.
16. Compare the application layouts.

#### Expected Result

The application should adapt to the
configured mobile viewport without
unexpected horizontal scrolling,
incorrect alignment, overlapping
elements or clipped controls.

Product images, descriptions, input
fields and interactive controls should
remain readable and accessible.

#### Actual Result

The standard_user account passed all
eight mobile responsiveness checks.

The visual_user account passed six
checks and failed two checks.

The shopping cart icon remained
incorrectly positioned.

The verification check for absence of
unexpected overlapping or clipped
elements also failed.

The precise affected elements and
extent of the overlap or clipping
were not separately recorded.

The tested Add to cart and Checkout
controls remained accessible and
functional.

Checkout information fields remained
within the configured viewport.

#### Mobile Verification Results

| Test ID | Verification                                       | standard_user | visual_user |
| ------- | -------------------------------------------------- | ------------- | ----------- |
| MOB-01  | No unexpected horizontal scrolling                 | Pass          | Pass        |
| MOB-02  | Product images fit containers                      | Pass          | Pass        |
| MOB-03  | Product descriptions are readable                  | Pass          | Pass        |
| MOB-04  | Add to cart controls are accessible and functional | Pass          | Pass        |
| MOB-05  | Shopping cart icon is correctly positioned         | Pass          | Fail        |
| MOB-06  | Checkout controls are accessible and functional    | Pass          | Pass        |
| MOB-07  | Checkout input fields fit viewport                 | Pass          | Pass        |
| MOB-08  | No unexpected overlapping or clipped elements      | Pass          | Fail        |

#### Mobile Execution Summary

| Metric           | standard_user | visual_user | Combined |
| ---------------- | ------------: | ----------: | -------: |
| Checks performed |             8 |           8 |       16 |
| Passed           |             8 |           6 |       14 |
| Failed           |             0 |           2 |        2 |
| Blocked          |             0 |           0 |        0 |
| Pass rate        |          100% |         75% |    87.5% |

#### Mobile Screenshot Evidence

##### Standard User - Inventory

![Standard user mobile inventory](../screenshots/mobile/standard-user-mobile-inventory.png)

##### Visual User - Inventory

![Visual user mobile inventory](../screenshots/mobile/visual-user-mobile-inventory.png)

##### Standard User - Shopping Cart

![Standard user mobile shopping cart](../screenshots/mobile/standard-user-mobile-cart.png)

##### Visual User - Shopping Cart

![Visual user mobile shopping cart](../screenshots/mobile/visual-user-mobile-cart.png)

Additional mobile evidence for the product
details and checkout information pages
is available in the screenshots/mobile
directory.

#### Investigation Findings

The shopping cart icon alignment defect
was observed at both desktop and mobile
viewport sizes.

The visual_user account also failed
the mobile check for unexpected
overlapping or clipped elements.

However, the tested interactive controls
remained accessible and functional.

The observed mobile layout findings
have been included in BUG-013 rather
than reported as a separate confirmed
defect.

A shared underlying technical cause
has not been established.

#### Updated Severity Assessment

The defect remains classified as:

- **Severity:** Low (S4)
- **Priority:** P3

The tested shopping and checkout
controls remain functional despite
the observed visual inconsistencies.

The severity should be reassessed if
further investigation establishes
that overlapping or clipped elements
prevent access to important controls
or information.

#### Mobile Testing Limitations

Testing was performed using Chrome
DevTools device emulation rather
than a physical mobile device.

Only one mobile viewport size and
portrait orientation were evaluated.

Native mobile browser behaviour,
touch hardware, tablet layouts and
additional mobile screen sizes were
not independently verified.

The exact positioning differences
were not measured in pixels.

The underlying CSS or application
source code was not examined.

---

### Additional Investigation - Unexpected Checkout Navigation

#### Investigation Information

- **Investigation ID:** INV-001
- **Module:** Checkout / Navigation
- **Affected Account:** visual_user
- **Environment:** Windows 11, Google Chrome
- **Initial Observation:** Unexpected return to shopping cart
- **Retest Status:** Passed
- **Reproducibility:** Not established
- **Disposition:** Not reproduced during controlled retest
- **Root Cause:** Unknown

#### Initial Observation

During exploratory testing of visual_user,
the application unexpectedly returned to
the shopping cart instead of displaying
the checkout overview.

This prevented checkout financial verification
during that particular test execution.

A separate investigation was performed
to determine whether the behaviour
represented a reproducible functional defect.

#### Controlled Retest Preparation

Before repeating the checkout workflow,
the following actions were performed:

1. Reset the application state.
2. Close all browser windows.
3. Start a fresh browser session.
4. Navigate to SauceDemo.
5. Log in using visual_user.
6. Add Sauce Labs Backpack to the shopping cart.
7. Repeat the complete checkout workflow.

#### Retest Results

| Verification                     | Result |
| -------------------------------- | ------ |
| Login successful                 | Pass   |
| Add Backpack to cart             | Pass   |
| Open shopping cart               | Pass   |
| Checkout opens information page  | Pass   |
| First Name accepts input         | Pass   |
| Last Name accepts input          | Pass   |
| Postal Code accepts input        | Pass   |
| Continue opens checkout overview | Pass   |
| Checkout totals displayed        | Pass   |
| Finish completes purchase        | Pass   |
| Order confirmation displayed     | Pass   |

#### Retest Execution Summary

| Metric                        | Result |
| ----------------------------- | -----: |
| Verification checks performed |     11 |
| Passed                        |     11 |
| Failed                        |      0 |
| Blocked                       |      0 |
| Pass rate                     |   100% |

#### Investigation Findings

The complete checkout workflow executed
successfully after resetting the application
state and starting a fresh browser session.

The previously observed unexpected return
to the shopping cart was not reproduced.

The application successfully displayed
the checkout overview and allowed the
customer to complete the purchase.

The order confirmation page was displayed.

#### Root Cause Considerations

The successful retest suggests that
application state or browser session state
may have contributed to the initial
observation.

However, multiple conditions were changed
before the retest.

The underlying cause has therefore not
been independently established.

No application source code changes or
defect fixes were performed.

#### Final Disposition

The initial observation is retained as
an exploratory testing finding.

A separate confirmed defect report has
not been created because the behaviour
was not reproduced during the controlled
retest.

The checkout workflow should continue
to be monitored during future regression
and exploratory testing.

If the unexpected navigation behaviour
recurs, additional investigation should
be performed to isolate the conditions
required to reproduce it.

This investigation is excluded from the
confirmed defect count.

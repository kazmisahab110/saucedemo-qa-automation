# Exploratory Testing Report

## 1. Project Overview

| Field            | Details                               |
| ---------------- | ------------------------------------- |
| Project          | SauceDemo QA Automation Portfolio     |
| Application      | Swag Labs / SauceDemo                 |
| Application URL  | https://www.saucedemo.com/            |
| Testing Type     | Manual Exploratory Testing            |
| Operating System | Windows 11                            |
| Browser          | Google Chrome                         |
| Testing Period   | December 2026                         |
| Tester           | Syed Owais Haider Kazmi               |
| Report Status    | Planned Exploratory Testing Completed |

## 2. Executive Summary

This exploratory testing initiative was
conducted as part of a comprehensive
software quality assurance portfolio
project for SauceDemo.

The objective was to evaluate application
behaviour beyond the automated regression
test suite and identify functional,
visual, usability and data consistency
defects through structured manual testing.

Testing was performed using four
application accounts:

- standard_user
- problem_user
- error_user
- visual_user

The standard_user account was used
to establish expected application
behaviour and provide a baseline for
cross-account comparisons.

The remaining accounts were evaluated
to identify unexpected application
behaviour and account-specific defects.

The investigation produced 13 defect
reports supported by screenshot evidence,
reproduction procedures, expected and
actual results, severity assessments
and recommended regression tests.

Additional controlled retesting and
mobile viewport testing were performed
to evaluate reproducibility and layout
consistency.

One additional checkout navigation
observation was not reproduced during
a controlled retest and was therefore
excluded from the confirmed defect count.

## 3. Testing Objectives

The exploratory testing objectives were:

- Establish expected application behaviour.
- Identify functional defects.
- Evaluate product information accuracy.
- Verify product navigation.
- Evaluate shopping cart functionality.
- Investigate sorting behaviour.
- Evaluate checkout form validation.
- Verify checkout financial calculations.
- Evaluate purchase completion.
- Identify visual inconsistencies.
- Evaluate basic mobile responsiveness.
- Compare behaviour across user accounts.
- Document reproducible defects.
- Capture supporting screenshot evidence.
- Assess defect severity and priority.
- Investigate potentially intermittent behaviour.
- Recommend targeted regression testing.

## 4. Testing Scope

### 4.1 In Scope

The following application areas were
included in exploratory testing:

| Module                  | Testing Coverage                               |
| ----------------------- | ---------------------------------------------- |
| Authentication          | Login and account access                       |
| Inventory               | Product images, names, descriptions and prices |
| Product Details         | Product navigation and information accuracy    |
| Sorting                 | Name and price sorting                         |
| Shopping Cart           | Adding and removing products                   |
| Checkout Information    | Input handling and mandatory field validation  |
| Checkout Overview       | Product pricing and financial calculations     |
| Purchase Completion     | Finish button and order confirmation           |
| User Interface          | Layout and control positioning                 |
| Mobile Responsiveness   | Readability, layout and control accessibility  |
| Cross-Account Behaviour | Comparison of account-specific defects         |

### 4.2 Out of Scope

The following areas were excluded from
the planned exploratory testing scope:

- Production payment processing.
- Backend database validation.
- Application source code inspection.
- Security penetration testing.
- Load and stress testing.
- Formal accessibility compliance auditing.
- Native mobile application testing.
- Physical mobile device testing.
- Comprehensive tablet testing.
- Exhaustive testing of every application account.
- Production deployment and defect remediation.

The performance_glitch_user account was
not included in the planned exploratory
testing scope.

## 5. Test Environment

### 5.1 Desktop Environment

| Component          | Configuration                           |
| ------------------ | --------------------------------------- |
| Operating System   | Windows 11                              |
| Browser            | Google Chrome                           |
| Session Management | Standard and incognito browser sessions |
| Application        | SauceDemo                               |
| Testing Method     | Manual exploratory testing              |
| Evidence Format    | PNG screenshots                         |

### 5.2 Mobile Environment

| Component       | Configuration                 |
| --------------- | ----------------------------- |
| Browser         | Google Chrome                 |
| Tool            | Chrome DevTools               |
| Testing Method  | Device viewport emulation     |
| Viewport Width  | 390 px                        |
| Viewport Height | 844 px                        |
| Orientation     | Portrait                      |
| Accounts        | standard_user and visual_user |

Mobile testing was performed using
browser-based viewport emulation.

No physical mobile device or native
mobile browser was used.

## 6. Test Accounts

| Account       | Testing Purpose                                        |
| ------------- | ------------------------------------------------------ |
| standard_user | Establish expected application behaviour               |
| problem_user  | Investigate functional and product information defects |
| error_user    | Investigate application errors and checkout failures   |
| visual_user   | Investigate visual and pricing inconsistencies         |

All accounts used the publicly provided
SauceDemo demonstration password:

`secret_sauce`

These credentials are publicly available
test credentials rather than private
production account information.

## 7. Testing Methodology

### 7.1 Baseline Testing

The standard_user account was tested
first to establish expected behaviour
for the application's core workflows.

Baseline observations were used when
evaluating unexpected behaviour under
other application accounts.

### 7.2 Structured Exploratory Testing

Testing was organized around application
modules and predefined verification
objectives.

The tester explored application behaviour,
recorded unexpected results and expanded
investigations where additional testing
was necessary.

### 7.3 Cross-Account Comparison

Observed defects were compared across
multiple user accounts where applicable.

Similar symptoms were documented within
existing defect reports when appropriate.

A shared technical root cause was not
assumed solely because different accounts
exhibited similar symptoms.

### 7.4 Controlled Retesting

Additional test executions were performed
to investigate unexpected or potentially
intermittent behaviour.

Where appropriate, application state
was reset and fresh browser sessions
were established.

Successful retests were documented
without assuming that the underlying
defect had been permanently resolved.

### 7.5 Evidence Collection

Screenshots were captured to document:

- Expected application behaviour.
- Unexpected application behaviour.
- Product information inconsistencies.
- Validation errors.
- Navigation failures.
- Visual alignment differences.
- Available workarounds.
- Mobile viewport behaviour.

Screenshot references are included in
the relevant defect reports.

### 7.6 Result Classification

| Status         | Definition                                                   |
| -------------- | ------------------------------------------------------------ |
| Pass           | Observed behaviour matches the expected result               |
| Fail           | Observed behaviour differs from the expected result          |
| Blocked        | Verification cannot be completed due to a preceding failure  |
| Not Tested     | Verification was not performed                               |
| Not Reproduced | Previously observed behaviour did not recur during retesting |

A blocked verification was not counted
as an independently failed test.

## 8. Exploratory Testing Sessions

### 8.1 Session 1 - Standard User Baseline

#### Objective

Establish expected application behaviour
for comparison with other accounts.

#### Coverage

- Successful login.
- Inventory accessibility.
- Product image accuracy.
- Product information accuracy.
- Product pricing.
- Product sorting.
- Shopping cart operations.
- Checkout information entry.
- Checkout overview.
- Purchase completion.
- Order confirmation.

#### Execution Summary

| Metric                    | Result |
| ------------------------- | -----: |
| Baseline checks performed |     15 |
| Passed                    |     15 |
| Failed                    |      0 |
| Blocked                   |      0 |
| Pass rate                 |   100% |

#### Findings

The standard_user account successfully
completed the planned baseline checks.

The observed behaviour was used as
the reference when evaluating other
application accounts.

#### Baseline Screenshot Evidence

##### Inventory

![Standard user inventory](../screenshots/baseline/inventory.png)

##### Shopping Cart

![Standard user shopping cart](../screenshots/baseline/cart.png)

##### Checkout

![Standard user checkout](../screenshots/baseline/checkout.png)

##### Order Confirmation

![Standard user order confirmation](../screenshots/baseline/order-confirmation.png)

### 8.2 Session 2 - Problem User

#### Objective

Identify functional defects and
inconsistent product information
under problem_user.

#### Exploratory Coverage

| Test ID | Verification Area          |
| ------- | -------------------------- |
| EXP-01  | Product image accuracy     |
| EXP-02  | Product details navigation |
| EXP-03  | Add-to-cart functionality  |
| EXP-04  | Product removal            |
| EXP-05  | Name sorting A to Z        |
| EXP-06  | Name sorting Z to A        |
| EXP-07  | Price sorting low to high  |
| EXP-08  | Price sorting high to low  |
| EXP-09  | Checkout information entry |
| EXP-10  | Purchase completion        |

#### Findings

The problem_user account exhibited
multiple functional and product
information defects.

The following defect reports were
created during this session:

| Bug ID  | Defect                                                  | Severity |
| ------- | ------------------------------------------------------- | -------- |
| BUG-001 | Incorrect images for all inventory products             | Medium   |
| BUG-002 | Add-to-cart failure for specific products               | High     |
| BUG-003 | Inventory product removal failure                       | Medium   |
| BUG-004 | Sorting options fail to apply                           | Medium   |
| BUG-005 | Incorrect product details navigation                    | High     |
| BUG-006 | Last Name input modifies First Name and blocks checkout | Critical |

#### Additional Investigation

Product removal behaviour was evaluated
through six controlled retest scenarios.

The inventory removal failure was
reproduced in all six targeted retests.

Removing affected products from the
shopping cart page remained an
available workaround.

Product details navigation was evaluated
for all six inventory products.

Five products navigated to incorrect
product details, while one produced
an Item Not Found message.

Checkout information entry was also
investigated.

The Last Name input incorrectly modified
the First Name field, preventing
successful completion of the checkout
information form.

Downstream checkout checks were blocked
during that execution.

Detailed verification results and
reproduction procedures are documented
in BugReports.md.

### 8.3 Session 3 - Error User

#### Objective

Investigate application errors,
functional failures and checkout
validation behaviour under error_user.

#### Execution Results

| Test ID | Verification                       | Result  |
| ------- | ---------------------------------- | ------- |
| ERR-01  | Successful login                   | Pass    |
| ERR-02  | Product images                     | Pass    |
| ERR-03  | Add Backpack to cart               | Pass    |
| ERR-04  | Add Bolt T-Shirt to cart           | Fail    |
| ERR-05  | Add Fleece Jacket to cart          | Fail    |
| ERR-06  | Remove product from inventory      | Fail    |
| ERR-07  | Remove product from shopping cart  | Pass    |
| ERR-08  | Apply price sorting                | Fail    |
| ERR-09  | Correct product details navigation | Pass    |
| ERR-10  | Checkout information entry         | Fail    |
| ERR-11  | Navigate to checkout overview      | Pass    |
| ERR-12  | Checkout financial calculations    | Pass    |
| ERR-13  | Finish purchase                    | Fail    |
| ERR-14  | Order confirmation                 | Blocked |

#### Execution Summary

| Metric                          | Result |
| ------------------------------- | -----: |
| Planned checks                  |     14 |
| Executed checks                 |     13 |
| Passed                          |      7 |
| Failed                          |      6 |
| Blocked                         |      1 |
| Pass rate among executed checks | 53.85% |

Additional targeted investigations
were conducted separately and are
not included in the original
14-check execution summary.

#### New Defects Identified

| Bug ID  | Defect                                   | Severity |
| ------- | ---------------------------------------- | -------- |
| BUG-007 | Missing product details descriptions     | Medium   |
| BUG-008 | Last Name input ignored                  | Medium   |
| BUG-009 | Mandatory Last Name validation bypass    | High     |
| BUG-010 | Finish button fails to complete purchase | Critical |

#### Cross-Account Findings

The following previously reported
defects also exhibited similar symptoms
under error_user:

- BUG-002: Add-to-cart failure.
- BUG-003: Inventory removal failure.
- BUG-004: Sorting failure.

The sorting failure displayed an
explicit application alert under
error_user, unlike the silent sorting
failure observed under problem_user.

The alert stated that sorting was
broken and that the error had been
reported to Backtrace.

Actual external error reporting was
not independently verified.

#### Product Description Investigation

All six product details pages were
checked under error_user.

| Metric                         | Result |
| ------------------------------ | -----: |
| Products tested                |      6 |
| Correct descriptions displayed |      0 |
| Missing descriptions           |      6 |

A standard_user Backpack details
page was used to establish that
the expected description was present.

#### Checkout Investigation

The Last Name input ignored user input.

The application also permitted
navigation to the checkout overview
despite the mandatory Last Name
field remaining empty.

The Backpack checkout financial
calculations were correct during
the tested execution.

However, clicking Finish did not
complete the purchase.

The order confirmation verification
was therefore classified as blocked.

### 8.4 Session 4 - Visual User

#### Objective

Investigate visual presentation,
product information accuracy,
pricing consistency and layout
behaviour under visual_user.

#### Exploratory Coverage

| Test ID | Verification                       | Result         |
| ------- | ---------------------------------- | -------------- |
| VIS-01  | Product image accuracy             | Fail           |
| VIS-02  | Product card alignment             | Pass           |
| VIS-03  | Header and shopping cart alignment | Fail           |
| VIS-04  | Product details layout             | Pass           |
| VIS-05  | Shopping cart and checkout layout  | Fail           |
| VIS-06  | Mobile responsiveness              | See Section 10 |
| VIS-07  | Product pricing consistency        | Fail           |

Mobile responsiveness was evaluated
as a separate set of verification
checks rather than counted as a
single pass or fail in this table.

#### New Defects Identified

| Bug ID  | Defect                                         | Severity |
| ------- | ---------------------------------------------- | -------- |
| BUG-011 | Incorrect Backpack inventory image             | Medium   |
| BUG-012 | Inconsistent and unstable product pricing      | High     |
| BUG-013 | Misaligned shopping cart and Checkout controls | Low      |

#### Product Image Findings

The Sauce Labs Backpack displayed
an incorrect image on the inventory
page.

The correct image was displayed on
its individual product details page.

#### Pricing Findings

All six tested products displayed
different inventory and product
details prices during the initial
investigation.

Inventory prices also changed after
page reloads and back navigation.

The initially recorded Bolt T-Shirt
details price discrepancy was not
reproduced during subsequent testing.

The Backpack shopping cart displayed
the correct reference price of $29.99.

A complete checkout workflow was
successfully executed during a
subsequent controlled retest.

#### Visual Layout Findings

The shopping cart icon was positioned
too low within the application header.

The Checkout button was positioned
too high within the shopping cart
layout.

Both controls remained functional
during the tested interactions.

Additional mobile viewport testing
identified further layout inconsistencies
under visual_user.

## 9. Additional Investigation - Unexpected Checkout Navigation

### 9.1 Investigation Information

| Field               | Details                                 |
| ------------------- | --------------------------------------- |
| Investigation ID    | INV-001                                 |
| Module              | Checkout / Navigation                   |
| Account             | visual_user                             |
| Initial Observation | Unexpected return to shopping cart      |
| Retest Status       | Passed                                  |
| Reproducibility     | Not established                         |
| Root Cause          | Unknown                                 |
| Disposition         | Not reproduced during controlled retest |

### 9.2 Initial Observation

During exploratory testing, the
application unexpectedly returned
to the shopping cart instead of
displaying the checkout overview.

This prevented checkout financial
verification during that particular
execution.

### 9.3 Controlled Retest Preparation

The following actions were performed:

1. Reset the application state.
2. Close all browser windows.
3. Start a fresh browser session.
4. Navigate to SauceDemo.
5. Log in using visual_user.
6. Add Sauce Labs Backpack to the cart.
7. Repeat the complete checkout workflow.

### 9.4 Retest Results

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

### 9.5 Execution Summary

| Metric           | Result |
| ---------------- | -----: |
| Checks performed |     11 |
| Passed           |     11 |
| Failed           |      0 |
| Blocked          |      0 |
| Pass rate        |   100% |

### 9.6 Final Disposition

The initial unexpected navigation
behaviour was not reproduced during
the controlled retest.

Application state or browser session
state may have contributed to the
initial observation.

However, multiple conditions were
changed before retesting.

A specific technical root cause
has not been established.

No application fix was implemented.

The observation is retained for
future monitoring but is excluded
from the confirmed defect count.

## 10. Mobile Responsiveness Testing

### 10.1 Objective

Evaluate application layout,
readability and control accessibility
at a representative mobile viewport.

### 10.2 Environment

- Google Chrome DevTools.
- Responsive device emulation.
- Viewport: 390 x 844 pixels.
- Portrait orientation.
- Accounts: standard_user and visual_user.

### 10.3 Test Results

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

### 10.4 Execution Summary

| Metric           | standard_user | visual_user | Combined |
| ---------------- | ------------: | ----------: | -------: |
| Checks performed |             8 |           8 |       16 |
| Passed           |             8 |           6 |       14 |
| Failed           |             0 |           2 |        2 |
| Blocked          |             0 |           0 |        0 |
| Pass rate        |          100% |         75% |    87.5% |

### 10.5 Findings

The standard_user account passed
all planned mobile viewport checks.

The visual_user account failed the
shopping cart icon alignment check
and the check for absence of
unexpected overlapping or clipped
elements.

The precise affected elements and
extent of the overlap or clipping
were not separately recorded.

The tested Add to cart and Checkout
controls remained accessible and
functional.

The mobile layout findings were
added to BUG-013 rather than
creating a duplicate defect report.

### 10.6 Mobile Screenshot Evidence

#### Inventory Comparison

**Standard User**

![Standard user mobile inventory](../screenshots/mobile/standard-user-mobile-inventory.png)

**Visual User**

![Visual user mobile inventory](../screenshots/mobile/visual-user-mobile-inventory.png)

#### Product Details Comparison

**Standard User**

![Standard user mobile product details](../screenshots/mobile/standard-user-mobile-product-details.png)

**Visual User**

![Visual user mobile product details](../screenshots/mobile/visual-user-mobile-product-details.png)

#### Shopping Cart Comparison

**Standard User**

![Standard user mobile cart](../screenshots/mobile/standard-user-mobile-cart.png)

**Visual User**

![Visual user mobile cart](../screenshots/mobile/visual-user-mobile-cart.png)

#### Checkout Information Comparison

**Standard User**

![Standard user mobile checkout](../screenshots/mobile/standard-user-mobile-checkout.png)

**Visual User**

![Visual user mobile checkout](../screenshots/mobile/visual-user-mobile-checkout.png)

### 10.7 Mobile Testing Limitations

Testing was limited to one emulated
mobile viewport in portrait orientation.

Physical mobile devices, native
mobile browsers, touch hardware,
tablet layouts and additional
screen resolutions were not tested.

The results represent targeted
responsive layout verification
rather than comprehensive mobile
compatibility certification.

## 11. Consolidated Defect Register

| Bug ID  | Defect Summary                                    | Severity | Priority | Affected Account(s)      |
| ------- | ------------------------------------------------- | -------- | -------- | ------------------------ |
| BUG-001 | Incorrect inventory images                        | Medium   | P2       | problem_user             |
| BUG-002 | Add-to-cart failure                               | High     | P1       | problem_user, error_user |
| BUG-003 | Inventory removal failure                         | Medium   | P2       | problem_user, error_user |
| BUG-004 | Sorting failure                                   | Medium   | P2       | problem_user, error_user |
| BUG-005 | Incorrect product navigation                      | High     | P1       | problem_user             |
| BUG-006 | Last Name modifies First Name and blocks checkout | Critical | P1       | problem_user             |
| BUG-007 | Missing product descriptions                      | Medium   | P2       | error_user               |
| BUG-008 | Last Name input ignored                           | Medium   | P2       | error_user               |
| BUG-009 | Mandatory validation bypass                       | High     | P1       | error_user               |
| BUG-010 | Finish button failure                             | Critical | P1       | error_user               |
| BUG-011 | Incorrect Backpack inventory image                | Medium   | P2       | visual_user              |
| BUG-012 | Inconsistent and unstable pricing                 | High     | P1       | visual_user              |
| BUG-013 | Misaligned interface controls                     | Low      | P3       | visual_user              |

All 13 defect reports remain open.

No application remediation was
performed as part of this project.

For complete reproduction procedures,
expected and actual results, evidence
and regression recommendations, refer
to [BugReports.md](BugReports.md).

## 12. Defect Severity Distribution

| Severity      | Count | Percentage |
| ------------- | ----: | ---------: |
| Critical (S1) |     2 |     15.38% |
| High (S2)     |     4 |     30.77% |
| Medium (S3)   |     6 |     46.15% |
| Low (S4)      |     1 |      7.69% |
| Total         |    13 |       100% |

### 12.1 Severity Definitions

| Severity      | Definition                                                                                   |
| ------------- | -------------------------------------------------------------------------------------------- |
| Critical (S1) | Core functionality is blocked in the affected scenario with no established workaround        |
| High (S2)     | Important functionality or business information is significantly affected                    |
| Medium (S3)   | Functionality or information quality is affected, but the core workflow may remain available |
| Low (S4)      | Visual or minor usability issue without an established core functional blockage              |

### 12.2 Priority Definitions

| Priority | Definition                  |
| -------- | --------------------------- |
| P1       | High remediation priority   |
| P2       | Normal remediation priority |
| P3       | Lower remediation priority  |

Severity and priority classifications
represent proposed QA assessments
for the observed demonstration
application behaviour.

## 13. Defect Management Approach

Each defect report includes relevant
information from the following areas:

- Unique defect identifier.
- Defect title.
- Affected application module.
- Associated test case.
- Testing environment.
- Affected user account.
- Preconditions.
- Test data.
- Steps to reproduce.
- Expected result.
- Actual result.
- Verification results.
- Severity and priority.
- Potential business impact.
- Screenshot evidence.
- Available workarounds.
- Recommended resolution.
- Recommended regression testing.
- Investigation limitations.

Related symptoms were grouped when
appropriate to avoid unnecessary
duplicate defect reports.

A common underlying technical cause
was not assumed without supporting
technical evidence.

## 14. Test Execution Summary

The following table presents
independently recorded testing
sessions and targeted investigations.

| Session                         | Checks | Passed | Failed | Blocked | Pass Rate |
| ------------------------------- | -----: | -----: | -----: | ------: | --------: |
| Standard user baseline          |     15 |     15 |      0 |       0 |      100% |
| Error user initial execution    |     14 |      7 |      6 |       1 |    53.85% |
| Error user product descriptions |      6 |      0 |      6 |       0 |        0% |
| Visual user checkout retest     |     11 |     11 |      0 |       0 |      100% |
| Mobile standard_user            |      8 |      8 |      0 |       0 |      100% |
| Mobile visual_user              |      8 |      6 |      2 |       0 |       75% |

Pass rates exclude blocked checks
from the denominator.

Problem_user and visual_user also
underwent additional defect-specific
investigations documented in their
respective defect reports.

A single overall exploratory testing
pass rate is not reported because
the sessions contain different
verification scopes, targeted retests
and potentially overlapping checks.

The individual session metrics
provide a more accurate representation
of the recorded testing activities.

## 15. Relationship to Automated Testing

The exploratory testing activities
complement the automated regression
test suite developed using:

- Java.
- Selenium WebDriver.
- JUnit 5.
- Maven.
- Page Object Model.

The automated regression suite
contains 26 test cases covering
authentication, inventory, shopping
cart, checkout and end-to-end
purchase workflows.

The final cross-browser regression
round recorded 78 successful
test executions across:

- Google Chrome.
- Mozilla Firefox.
- Microsoft Edge.

The automated regression results
are separate from the manual
exploratory testing results.

Successful automated regression
execution does not imply that
the deliberately fault-injected
application accounts are defect-free.

## 16. Evidence Organization

Screenshot evidence is organized
within the project repository:

| Directory             | Purpose                                 |
| --------------------- | --------------------------------------- |
| screenshots/baseline/ | Expected application behaviour          |
| screenshots/bugs/     | Defect-specific evidence                |
| screenshots/mobile/   | Mobile viewport comparisons             |
| screenshots/failures/ | Generated automated failure screenshots |

The recorded curated evidence includes:

- 4 baseline screenshot files.
- 45 defect screenshot files.
- 8 mobile screenshot files.

Generated automated failure screenshots
are maintained separately from the
curated manual testing evidence.

## 17. Recommended Regression Priorities

### Priority 1 - Critical Workflows

- Checkout information input handling.
- Mandatory field validation.
- Purchase completion.
- Product navigation accuracy.
- Add-to-cart functionality.
- Product pricing consistency.

### Priority 2 - Functional and Information Quality

- Product image accuracy.
- Product description availability.
- Inventory removal functionality.
- Product sorting.
- Consistency across application pages.

### Priority 3 - Visual Quality

- Shopping cart icon alignment.
- Checkout button alignment.
- Responsive layout consistency.
- Overlapping and clipped elements.
- Desktop and mobile control positioning.

These regression priorities represent
recommendations for a hypothetical
remediation process.

No fixes were implemented or verified
within this portfolio project.

## 18. Testing Limitations

The following limitations apply:

- SauceDemo is a deliberately
  fault-injected demonstration
  application.

- Manual exploratory testing was
  performed primarily using
  Google Chrome.

- Not every manual defect was
  reproduced across Firefox and Edge.

- Some observations were not
  independently repeated in fresh
  browser sessions.

- Application source code and
  backend records were not examined.

- Technical root causes were
  not independently established.

- Business impact assessments
  represent potential consequences
  in a production environment.

- No actual financial transactions
  or measured business losses
  were established.

- Mobile testing was limited
  to one emulated viewport.

- Formal accessibility compliance
  was not evaluated.

- The exploratory testing scope
  was targeted rather than exhaustive.

## 19. Conclusion

The planned exploratory testing
activities were completed across
four SauceDemo application accounts.

The investigation identified and
documented 13 functional, visual
and data consistency defects.

Testing included baseline verification,
cross-account comparison, controlled
retesting, defect investigation and
mobile viewport evaluation.

The results demonstrate the importance
of combining automated regression
testing with manual exploratory
testing.

Automated testing provides repeatable
verification of established workflows,
while exploratory testing helps
identify unexpected behaviour and
application inconsistencies.

The project demonstrates practical
experience in:

- Manual software testing.
- Exploratory testing.
- Functional testing.
- Regression testing.
- Usability evaluation.
- Responsive layout testing.
- Defect identification.
- Defect reporting.
- Defect severity assessment.
- Screenshot evidence collection.
- Cross-account analysis.
- Controlled defect retesting.
- Test documentation.

The planned exploratory testing
scope is complete.

The documented defects remain open
because application remediation is
outside the scope of this portfolio
project.

## 20. Related Documentation

- [Test Plan](TestPlan.md)
- [Test Cases](TestCases.md)
- [Detailed Bug Reports](BugReports.md)
- [Project README](../README.md)

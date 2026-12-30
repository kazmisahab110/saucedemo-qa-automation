# Software Test Plan — SauceDemo

## 1. Project Information

| Field            | Details                           |
| ---------------- | --------------------------------- |
| Project          | SauceDemo QA Automation Portfolio |
| Application      | Swag Labs / SauceDemo             |
| Application URL  | https://www.saucedemo.com/        |
| Tester           | Syed Owais Haider Kazmi           |
| Testing Period   | December 2026                     |
| Document Version | 1.0                               |
| Document Status  | Final                             |
| Testing Approach | Automated and Manual Testing      |

## 2. Introduction

This test plan defines the testing strategy, scope, objectives,
environment, procedures and completion criteria for the
SauceDemo QA Automation Portfolio project.

The project combines automated functional and regression
testing with structured manual exploratory testing to
evaluate application functionality, reliability, usability,
data consistency and responsive layout behaviour.

SauceDemo is a deliberately fault-injected demonstration
application designed for software testing practice.

The project focuses on demonstrating practical software
quality assurance skills rather than modifying or
remediating the application itself.

## 3. Testing Objectives

The primary objectives of this project are to:

- Verify core e-commerce application functionality.
- Validate successful and unsuccessful authentication.
- Verify product information and sorting functionality.
- Validate shopping cart operations.
- Evaluate checkout input handling and validation.
- Verify checkout financial calculations.
- Validate complete end-to-end purchase workflows.
- Develop a maintainable automated regression test suite.
- Evaluate compatibility across multiple desktop browsers.
- Identify functional, visual and data consistency defects.
- Investigate potentially intermittent application behaviour.
- Evaluate basic mobile responsiveness.
- Document defects with reproducible steps and evidence.
- Implement automatic screenshot capture for test failures.
- Support repeatable test execution through continuous integration.

## 4. Testing Scope

### 4.1 In Scope

| Module                | Testing Coverage                                                      |
| --------------------- | --------------------------------------------------------------------- |
| Authentication        | Valid login, invalid credentials, empty fields and locked accounts    |
| Inventory             | Product availability, names, images, descriptions and prices          |
| Product Sorting       | Name ascending, name descending, price ascending and price descending |
| Product Details       | Navigation and product information accuracy                           |
| Shopping Cart         | Adding, removing and retaining products                               |
| Checkout Information  | Valid input and mandatory field validation                            |
| Checkout Overview     | Product information, subtotal, tax and total                          |
| Purchase Completion   | Successful purchase and order confirmation                            |
| End-to-End Workflows  | Single-product and multi-product purchases                            |
| Browser Compatibility | Chrome, Firefox and Edge automated regression                         |
| User Interface        | Control alignment and visual consistency                              |
| Mobile Responsiveness | Layout, readability and control accessibility                         |
| Exploratory Testing   | Account-specific and unexpected application behaviour                 |

### 4.2 Out of Scope

The following activities are outside the project scope:

- Backend database validation.
- API-level testing.
- Application source code inspection.
- Production payment processing.
- Security penetration testing.
- Load, stress and endurance testing.
- Formal accessibility compliance auditing.
- Native mobile application testing.
- Physical mobile device testing.
- Comprehensive tablet compatibility testing.
- Exhaustive testing of every available SauceDemo account.
- Application defect remediation.
- Production deployment.

## 5. Testing Strategy

### 5.1 Functional Testing

Functional testing verifies whether individual application
features behave according to their expected functionality.

The automated functional test suite covers authentication,
inventory, shopping cart and checkout operations.

Both positive and negative scenarios are included.

### 5.2 Regression Testing

Regression testing verifies that previously validated
application functionality continues to operate correctly.

The automated regression suite contains 26 test cases.

The complete suite can be executed following changes to
the automation framework, configuration or test scripts.

### 5.3 Smoke Testing

A focused subset of core functional tests can be used
to establish whether the application is sufficiently
stable for further testing.

Recommended smoke testing coverage includes:

- Successful login.
- Inventory accessibility.
- Adding a product to the shopping cart.
- Checkout information entry.
- Successful purchase completion.

Smoke testing is supported by existing automated tests.
A separate smoke test suite has not been implemented.

### 5.4 Positive Testing

Positive testing verifies application behaviour when
valid inputs and expected user interactions are provided.

Examples include:

- Login using valid credentials.
- Adding available products to the shopping cart.
- Completing checkout using valid information.
- Completing single-product and multi-product purchases.

### 5.5 Negative Testing

Negative testing verifies application behaviour when
invalid inputs or unsupported conditions are encountered.

Examples include:

- Incorrect login credentials.
- Empty login fields.
- Locked user accounts.
- Missing mandatory checkout information.

Expected validation messages and application responses
are verified where applicable.

### 5.6 End-to-End Testing

End-to-end testing validates complete customer workflows
across multiple application modules.

The implemented scenarios include:

1. Single-product purchase.
2. Multi-product purchase.

These scenarios cover authentication, product selection,
shopping cart verification, checkout information,
financial calculations and order confirmation.

### 5.7 Cross-Browser Compatibility Testing

The automated regression suite supports:

- Google Chrome.
- Mozilla Firefox.
- Microsoft Edge.

The same 26 automated test cases are executed across
the three supported browsers.

The final recorded cross-browser regression round
produced 78 successful test executions.

This represents 26 test executions per browser rather
than 78 unique automated test cases.

Manual exploratory defects were not exhaustively
retested across all three browsers.

### 5.8 Exploratory Testing

Structured manual exploratory testing evaluates
application behaviour beyond the automated regression suite.

Testing is organized around application modules,
verification objectives and observed defects.

Four application accounts are included:

- standard_user
- problem_user
- error_user
- visual_user

Exploratory testing includes:

- Baseline verification.
- Cross-account comparison.
- Product information verification.
- Functional defect investigation.
- Visual defect investigation.
- Controlled retesting.
- Screenshot evidence collection.
- Defect severity and priority assessment.

Detailed findings are documented in
[ExploratoryTesting.md](ExploratoryTesting.md).

### 5.9 Usability Testing

Targeted usability checks evaluate:

- Readability of product information.
- Visibility of interactive controls.
- Navigation consistency.
- Shopping cart accessibility.
- Checkout form presentation.
- Interface alignment.

These checks represent practical interface evaluation
rather than formal usability research involving
external participants.

### 5.10 Mobile Responsiveness Testing

Mobile responsiveness is evaluated using Chrome
DevTools device emulation.

The selected viewport is 390 x 844 pixels in
portrait orientation.

Eight verification checks are performed for each
of the following accounts:

- standard_user
- visual_user

The checks evaluate horizontal scrolling, image sizing,
description readability, control accessibility,
shopping cart alignment, checkout form layout and
overlapping or clipped elements.

The recorded mobile testing results are:

| Account       | Passed | Failed | Total |
| ------------- | -----: | -----: | ----: |
| standard_user |      8 |      0 |     8 |
| visual_user   |      6 |      2 |     8 |
| Combined      |     14 |      2 |    16 |

Mobile testing is limited to browser-based viewport
emulation and does not establish compatibility with
physical mobile devices.

## 6. Test Environment

### 6.1 Hardware and Operating System

| Component                 | Configuration      |
| ------------------------- | ------------------ |
| Operating System          | Windows 11         |
| Desktop Automation Window | 1920 x 1080        |
| Mobile Viewport           | 390 x 844          |
| Development Environment   | Visual Studio Code |
| Terminal                  | Windows PowerShell |

### 6.2 Automation Tools

| Tool                      | Purpose                                   |
| ------------------------- | ----------------------------------------- |
| Java 21                   | Automation programming language           |
| Selenium WebDriver 4.54.0 | Browser automation                        |
| JUnit 5.11.4              | Test execution and assertions             |
| Apache Maven 3.10.2       | Dependency management and build execution |
| Maven Surefire 3.5.2      | Automated test execution and reporting    |
| Selenium Manager          | Browser driver management                 |
| Git                       | Version control                           |
| GitHub Actions            | Planned continuous integration execution  |
| Chrome DevTools           | Mobile viewport emulation                 |
| Windows Snipping Tool     | Manual screenshot evidence                |

### 6.3 Browser Configuration

The automation framework supports both headed and
headless browser execution.

Browser selection and headless execution can be
configured through Maven system properties.

The default browser is Google Chrome.

### 6.4 Application Configuration

Application configuration is maintained in:

`src/test/resources/config.properties`

The configuration includes:

- Application base URL.
- Default browser.
- Headless execution setting.
- Explicit wait timeout.

## 7. Test Data

### 7.1 Application Accounts

| Account         | Purpose                                         |
| --------------- | ----------------------------------------------- |
| standard_user   | Automated regression and baseline testing       |
| locked_out_user | Negative authentication testing                 |
| problem_user    | Functional exploratory testing                  |
| error_user      | Error handling and checkout exploratory testing |
| visual_user     | Visual and pricing exploratory testing          |

The publicly provided SauceDemo demonstration
password is:

`secret_sauce`

These are public test credentials and do not
represent private production account information.

### 7.2 Checkout Test Data

| Field       | Test Value |
| ----------- | ---------- |
| First Name  | John       |
| Last Name   | Smith      |
| Postal Code | E2L 4L5    |

Negative checkout scenarios use empty mandatory fields
where appropriate.

All checkout information is demonstration test data.

### 7.3 Product Test Data

| Product                           | Reference Price |
| --------------------------------- | --------------: |
| Sauce Labs Backpack               |          $29.99 |
| Sauce Labs Bike Light             |           $9.99 |
| Sauce Labs Bolt T-Shirt           |          $15.99 |
| Sauce Labs Fleece Jacket          |          $49.99 |
| Sauce Labs Onesie                 |           $7.99 |
| Test.allTheThings() T-Shirt (Red) |          $15.99 |

Reference prices are based on observed standard_user
application behaviour.

### 7.4 Financial Calculation Test Data

The expected checkout calculations are:

- Subtotal = Sum of product prices multiplied by quantities.
- Tax = Subtotal multiplied by the observed application tax rate.
- Total = Subtotal plus rounded tax.

The observed SauceDemo tax rate is 8%.

This rate represents observed demonstration application
behaviour rather than a formal business requirement
or real-world tax regulation.

## 8. Automation Framework Architecture

### 8.1 Design Pattern

The automation framework uses the Page Object Model
design pattern.

Page-specific locators and interactions are separated
from test execution logic.

This separation supports maintainability, readability
and reuse of application interactions.

### 8.2 Framework Components

| Component                 | Responsibility                                        |
| ------------------------- | ----------------------------------------------------- |
| BaseTest.java             | Browser initialization, configuration and teardown    |
| DriverFactory.java        | Browser-specific WebDriver creation                   |
| LoginPage.java            | Authentication page interactions                      |
| InventoryPage.java        | Product selection, sorting and inventory interactions |
| CartPage.java             | Shopping cart interactions and verification           |
| CheckoutPage.java         | Checkout workflow interactions                        |
| ScreenshotUtils.java      | Automated screenshot capture                          |
| TestFailureExtension.java | Screenshot capture following test method failures     |
| config.properties         | Centralized execution configuration                   |
| pom.xml                   | Dependencies and Maven build configuration            |

### 8.3 Automated Test Classes

| Test Class         | Coverage                             | Test Count |
| ------------------ | ------------------------------------ | ---------: |
| LoginTest.java     | Authentication                       |          5 |
| InventoryTest.java | Inventory and sorting                |          6 |
| CartTest.java      | Shopping cart operations             |          6 |
| CheckoutTest.java  | Checkout validation and calculations |          7 |
| EndToEndTest.java  | Complete purchase workflows          |          2 |
| Total              |                                      |         26 |

### 8.4 Synchronization Strategy

Explicit waits are used to synchronize browser
interactions with application state.

The framework waits for relevant conditions such as:

- Element visibility.
- Element clickability.
- Shopping cart count updates.
- Product removal from the shopping cart.
- Expected application page states.

Synchronization improvements were implemented
following observed test execution failures.

### 8.5 Failure Evidence Collection

A custom JUnit extension captures screenshots when
automated test methods fail.

Screenshots are captured before browser teardown
and stored in:

`screenshots/failures/`

Unique filenames help prevent screenshots from
being overwritten.

The screenshot mechanism was verified using an
intentional test failure.

The temporary verification test was removed
after successful validation.

The mechanism is designed for test method failures.
Coverage of all setup and teardown failures has
not been established.

## 9. Test Execution Procedures

### 9.1 Execution Prerequisites

Before executing automated tests:

1. Ensure Java 21 is installed.
2. Ensure Apache Maven is installed.
3. Ensure the required browser is available.
4. Confirm that SauceDemo is accessible.
5. Confirm the project dependencies are available.
6. Verify the configured browser settings.
7. Confirm the appropriate Java version is active.

Verify the environment using:

    java -version
    mvn -version

### 9.2 Execute the Complete Regression Suite

    mvn clean test

### 9.3 Execute Chrome Headless Tests

    mvn clean test "-Dbrowser=chrome" "-Dheadless=true"

### 9.4 Execute Firefox Headless Tests

    mvn clean test "-Dbrowser=firefox" "-Dheadless=true"

### 9.5 Execute Edge Headless Tests

    mvn clean test "-Dbrowser=edge" "-Dheadless=true"

### 9.6 Execute an Individual Test Class

    mvn test "-Dtest=LoginTest"

Other test classes can be selected using the
same Maven system property.

### 9.7 Execute End-to-End Tests

    mvn test "-Dtest=EndToEndTest" "-Dbrowser=chrome" "-Dheadless=false"

### 9.8 Test Execution Reports

Maven Surefire generates automated execution
reports in:

`target/surefire-reports/`

Reports provide information about executed tests,
failures, errors, skipped tests and execution time.

Generated reports may be retained separately
for historical execution evidence.

## 10. Test Entry Criteria

Testing may begin when:

- The application is accessible.
- Public test accounts are available.
- Required browsers are installed.
- Java and Maven are correctly configured.
- Automation dependencies are available.
- Test objectives and expected results are defined.
- Required test data is available.
- The testing environment is operational.

## 11. Test Exit Criteria

The planned testing phase is considered complete when:

- All 26 planned automated test cases are implemented.
- The final standard_user regression suite passes.
- All 26 tests execute successfully across Chrome,
  Firefox and Edge in the final regression round.
- Planned exploratory testing sessions are completed.
- Observed defects are documented with supporting evidence.
- Controlled retest results are recorded.
- Planned mobile viewport checks are completed.
- Testing limitations are documented.

Open defects do not prevent portfolio testing completion
because the demonstration application is intentionally
fault-injected and remediation is outside the project scope.

Meeting these criteria does not represent approval
for production release.

## 12. Test Result Classification

| Status         | Definition                                                   |
| -------------- | ------------------------------------------------------------ |
| Pass           | Actual behaviour matches the expected result                 |
| Fail           | Actual behaviour differs from the expected result            |
| Blocked        | Verification cannot proceed because of a preceding failure   |
| Not Tested     | Verification was not performed                               |
| Not Reproduced | Previously observed behaviour did not recur during retesting |

Blocked checks are reported separately rather than
classified as independent failures.

Pass rates are calculated using executed checks,
excluding blocked and unexecuted checks.

## 13. Defect Management

### 13.1 Defect Reporting Process

When unexpected application behaviour is identified:

1. Record the observed behaviour.
2. Identify the affected application module.
3. Compare the behaviour with the expected baseline.
4. Record the relevant test account and test data.
5. Attempt reproduction where appropriate.
6. Capture supporting screenshot evidence.
7. Assess severity and priority.
8. Document reproduction procedures.
9. Identify available workarounds.
10. Record investigation limitations.
11. Recommend targeted regression testing.

Similar symptoms may be grouped within an existing
defect report to avoid unnecessary duplication.

A shared technical root cause is not assumed without
supporting evidence.

### 13.2 Severity Classification

| Severity      | Definition                                                                                   |
| ------------- | -------------------------------------------------------------------------------------------- |
| Critical (S1) | Core functionality is blocked in the affected scenario without an established workaround     |
| High (S2)     | Important functionality or business information is significantly affected                    |
| Medium (S3)   | Functionality or information quality is affected, but the core workflow may remain available |
| Low (S4)      | Visual or minor usability issue without an established core functional blockage              |

### 13.3 Priority Classification

| Priority | Definition                  |
| -------- | --------------------------- |
| P1       | High remediation priority   |
| P2       | Normal remediation priority |
| P3       | Lower remediation priority  |

Severity and priority classifications represent
proposed assessments based on observed behaviour
and potential user or business impact.

### 13.4 Defect Status

The documented defects remain open because
application remediation is outside the project scope.

An observation that is not reproduced during
retesting may be retained as an investigation
without creating an additional confirmed defect.

### 13.5 Defect Documentation

Detailed defect reports are maintained in:

[BugReports.md](BugReports.md)

The consolidated defect register and exploratory
testing results are maintained in:

[ExploratoryTesting.md](ExploratoryTesting.md)

## 14. Testing Risks and Mitigation

| Risk                            | Potential Impact                                   | Mitigation                                                         |
| ------------------------------- | -------------------------------------------------- | ------------------------------------------------------------------ |
| Application availability        | Tests cannot execute                               | Verify application accessibility before execution                  |
| Browser updates                 | Driver compatibility issues                        | Use Selenium Manager and compatible dependencies                   |
| Timing inconsistencies          | Intermittent automation failures                   | Use explicit waits and targeted synchronization                    |
| Residual application state      | Inconsistent test results                          | Use independent browser sessions and reset state where appropriate |
| Incorrect Java version          | Maven compilation or execution failure             | Verify Java and Maven versions before testing                      |
| Application changes             | Invalid locators or expectations                   | Maintain Page Object Model classes and update affected tests       |
| Fault-injected accounts         | Expected workflow failures                         | Separate baseline regression from exploratory testing              |
| Incomplete defect reproduction  | Uncertain reproducibility                          | Perform controlled retests and document limitations                |
| Limited mobile coverage         | Undetected device-specific issues                  | Clearly document viewport and emulation limitations                |
| Incorrect financial assumptions | Misleading assertions                              | Use observed application pricing and tax behaviour                 |
| Generated evidence exposure     | Unnecessary or sensitive information in repository | Review and curate evidence before publication                      |

## 15. Test Deliverables

| Deliverable             | Description                                 |
| ----------------------- | ------------------------------------------- |
| TestPlan.md             | Testing strategy, scope and procedures      |
| TestCases.md            | Detailed automated test case specifications |
| BugReports.md           | Individual defect reports and evidence      |
| ExploratoryTesting.md   | Consolidated manual testing results         |
| TestExecutionSummary.md | Automated regression execution results      |
| Automation Source Code  | Selenium and JUnit test framework           |
| Screenshot Evidence     | Baseline, defect and mobile screenshots     |
| Maven Configuration     | Dependencies and execution configuration    |
| GitHub Actions Workflow | Continuous integration configuration        |
| README.md               | Project overview and execution instructions |

## 16. Recorded Testing Outcomes

| Metric                                           | Recorded Result |
| ------------------------------------------------ | --------------: |
| Unique automated test cases                      |              26 |
| Browsers in final regression round               |               3 |
| Successful final cross-browser executions        |              78 |
| Exploratory testing accounts                     |               4 |
| Documented defects                               |              13 |
| Critical defects                                 |               2 |
| High severity defects                            |               4 |
| Medium severity defects                          |               6 |
| Low severity defects                             |               1 |
| Mobile verification checks                       |              16 |
| Mobile checks passed                             |              14 |
| Mobile checks failed                             |               2 |
| Additional non-reproduced checkout investigation |               1 |

The automated regression and manual exploratory
testing results represent separate testing activities.

The final successful regression round does not
invalidate earlier execution failures or defects
observed under other application accounts.

## 17. Continuous Integration Strategy

GitHub Actions is intended to support repeatable
automated regression execution.

The planned workflow includes:

- Repository checkout.
- Java 21 environment configuration.
- Maven dependency management.
- Headless browser execution.
- Automated regression test execution.
- Test report artifact collection.
- Failure screenshot artifact collection.

The workflow must be validated through a successful
GitHub Actions execution before continuous integration
is considered fully verified.

## 18. Testing Limitations

- Testing is performed against a demonstration application.
- Formal application requirements were not supplied.
- Expected behaviour is based on baseline observations
  and reasonable e-commerce functionality expectations.
- Manual defects were not exhaustively reproduced
  across every supported browser.
- Some exploratory observations were not independently
  repeated in fresh browser sessions.
- Technical root causes were not established through
  source code or backend inspection.
- Mobile testing covers one emulated portrait viewport.
- No formal accessibility compliance certification
  was performed.
- No real financial transactions were processed.
- Potential business impacts are hypothetical.
- Successful testing does not guarantee that the
  application is free from additional defects.

## 19. Conclusion

This test plan establishes a structured approach
to evaluating the SauceDemo demonstration application.

The project combines automated functional testing,
regression testing, cross-browser compatibility,
end-to-end workflows, manual exploratory testing,
defect reporting and mobile responsiveness evaluation.

The testing framework and supporting documentation
demonstrate practical software quality assurance
skills while maintaining clear distinctions between
observed results, expected behaviour, proposed
severity assessments and investigation limitations.

The project is intended as a professional QA
portfolio demonstrating repeatable testing,
maintainable automation and evidence-based
defect management.

## 20. Related Documentation

- [Test Cases](TestCases.md)
- [Bug Reports](BugReports.md)
- [Exploratory Testing Report](ExploratoryTesting.md)
- [Project README](../README.md)

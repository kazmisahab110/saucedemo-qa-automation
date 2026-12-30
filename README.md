# SauceDemo QA Automation & Software Testing Portfolio

![Java](https://img.shields.io/badge/Java-21-orange)
![Selenium](https://img.shields.io/badge/Selenium-WebDriver-green)
![JUnit](https://img.shields.io/badge/JUnit-5-red)
![Maven](https://img.shields.io/badge/Maven-Build%20Tool-blue)
![GitHub Actions](https://img.shields.io/badge/GitHub%20Actions-CI-blue)

## Project Overview

A comprehensive software quality assurance project designed to
demonstrate practical experience in manual testing, automated
testing, defect reporting, regression testing, cross-browser
compatibility testing, and continuous integration.

The project tests [SauceDemo](https://www.saucedemo.com/), a
demonstration e-commerce application, covering critical user
workflows from authentication and product selection to shopping
cart management and order completion.

The automation framework was developed using Java, Selenium
WebDriver, JUnit 5, and Maven, following the Page Object Model
design pattern.

Manual exploratory testing was also conducted using multiple
test accounts to identify functional, visual, validation,
and usability defects.

## Project Highlights

| Metric                             |       Result |
| ---------------------------------- | -----------: |
| Unique automated test cases        |           26 |
| Automated test classes             |            5 |
| Browsers tested                    |            3 |
| Recorded automated test executions |          339 |
| Successful recorded executions     |          333 |
| Recorded execution errors          |            6 |
| Latest full Chrome regression      | 26/26 passed |
| Documented exploratory defects     |           13 |
| Curated evidence screenshots       |           57 |
| Mobile responsiveness checks       |           16 |
| QA documentation files             |            5 |

The recorded execution totals represent the documented historical
regression results and subsequent regression investigation.
They do not represent every execution performed during development.

## Technology Stack

| Technology         | Purpose                                   |
| ------------------ | ----------------------------------------- |
| Java 21            | Automation programming language           |
| Selenium WebDriver | Browser automation                        |
| JUnit 5            | Test execution and assertions             |
| Apache Maven       | Dependency management and build execution |
| Page Object Model  | Maintainable automation architecture      |
| Git                | Version control                           |
| GitHub Actions     | Continuous integration                    |
| Maven Surefire     | Automated test reporting                  |
| Chrome DevTools    | Responsive layout testing                 |
| Markdown           | QA documentation                          |

## Testing Scope

### Automated Testing

- Functional testing
- Regression testing
- Positive and negative testing
- Authentication testing
- Input validation testing
- Product sorting verification
- Shopping cart testing
- Checkout testing
- Financial calculation verification
- End-to-end workflow testing
- Cross-browser compatibility testing

### Manual Testing

- Exploratory testing
- Usability testing
- Visual testing
- Product data consistency testing
- Negative testing
- Defect reproduction and retesting
- Mobile responsiveness testing
- Screenshot-based defect documentation

## Automated Test Coverage

| Module               | Test Class    | Test Cases |
| -------------------- | ------------- | ---------: |
| Authentication       | LoginTest     |          5 |
| Product inventory    | InventoryTest |          6 |
| Shopping cart        | CartTest      |          6 |
| Checkout             | CheckoutTest  |          7 |
| End-to-end workflows | EndToEndTest  |          2 |
| **Total**            |               |     **26** |

### Authentication

- Successful login with valid credentials
- Invalid password handling
- Invalid username handling
- Empty credential validation
- Locked-out account validation

### Product Inventory

- Product availability and count
- Price sorting from low to high
- Price sorting from high to low
- Alphabetical sorting from A to Z
- Alphabetical sorting from Z to A
- Product name and price validation

### Shopping Cart

- Adding individual products
- Adding multiple products
- Removing products from inventory
- Verifying product names, prices, and quantities
- Removing products directly from the cart
- Preserving cart contents when continuing shopping

### Checkout

- Valid customer information
- Missing first name validation
- Missing last name validation
- Missing postal code validation
- Checkout cancellation
- Subtotal calculation
- Tax and total calculation

### End-to-End Testing

- Complete single-product purchase
- Complete multiple-product purchase
- Order confirmation verification
- Shopping cart state verification

## Cross-Browser Testing

The framework supports Chrome, Firefox, and Microsoft Edge
in both headed and headless execution modes.

### Historical Full Cross-Browser Regression

| Browser         | Executed | Passed | Errors | Result     |
| --------------- | -------: | -----: | -----: | ---------- |
| Google Chrome   |       26 |     26 |      0 | Passed     |
| Mozilla Firefox |       26 |     26 |      0 | Passed     |
| Microsoft Edge  |       26 |     26 |      0 | Passed     |
| **Total**       |   **78** | **78** |  **0** | **Passed** |

### Incremental Regression Results

Regression testing was performed throughout framework development
as additional test modules were implemented.

| Development Phase | Chrome | Firefox |   Edge | Total Passed |
| ----------------- | -----: | ------: | -----: | -----------: |
| Authentication    |      5 |       5 |      5 |           15 |
| Inventory         |     11 |      11 |     11 |           33 |
| Shopping cart     |     17 |      17 |     17 |           51 |
| Checkout          |     24 |      24 |     24 |           72 |
| End-to-end        |     26 |      26 |     26 |           78 |
| **Total**         | **83** |  **83** | **83** |      **249** |

### Regression Investigation

A subsequent Chrome headless regression encountered six
intermittent Selenium TimeoutException errors.

The affected test cases were investigated through stack trace
analysis, environment review, targeted retesting, and repeated
full regression executions.

| Execution                | Executed | Passed | Errors |
| ------------------------ | -------: | -----: | -----: |
| Initial regression       |       26 |     20 |      6 |
| Targeted headed retest   |        6 |      6 |      0 |
| Targeted headless retest |        6 |      6 |      0 |
| Full regression retest 1 |       26 |     26 |      0 |
| Full regression retest 2 |       26 |     26 |      0 |
| **Total**                |   **90** | **84** |  **6** |

All 64 subsequent test executions passed without errors.

The original errors could not be reproduced during retesting.
Their root cause remains unconfirmed, and no permanent defect
resolution is claimed.

The latest full Chrome regression completed with 26 passing
test cases, zero failures, zero errors, and zero skipped tests.

Detailed results are available in the
[Test Execution Summary](documentation/TestExecutionSummary.md).

## Manual Exploratory Testing

Exploratory testing was performed using four SauceDemo accounts.

| Account       | Testing Purpose                       |
| ------------- | ------------------------------------- |
| standard_user | Baseline functional behaviour         |
| problem_user  | Functional and product data defects   |
| error_user    | Error handling and validation defects |
| visual_user   | Visual layout and pricing consistency |

The standard user account was used as a reference for expected
application behaviour.

The other accounts intentionally expose defects within the
demonstration application. Findings were documented using
reproduction steps, expected and actual results, proposed
severity and priority, and supporting screenshots.

## Defect Summary

A total of 13 exploratory defects were documented.

| Proposed Severity |  Count |
| ----------------- | -----: |
| Critical          |      2 |
| High              |      4 |
| Medium            |      6 |
| Low               |      1 |
| **Total**         | **13** |

### Defect Register

| ID      | Defect Summary                                | Severity |
| ------- | --------------------------------------------- | -------- |
| BUG-001 | Incorrect product images                      | Medium   |
| BUG-002 | Add-to-cart failure for specific products     | High     |
| BUG-003 | Product removal failure from inventory        | Medium   |
| BUG-004 | Product sorting failure                       | Medium   |
| BUG-005 | Incorrect product details navigation          | High     |
| BUG-006 | Checkout last name input prevents progression | Critical |
| BUG-007 | Missing product descriptions                  | Medium   |
| BUG-008 | Checkout last name input ignored              | Medium   |
| BUG-009 | Missing mandatory checkout validation         | High     |
| BUG-010 | Finish button fails to complete checkout      | Critical |
| BUG-011 | Incorrect backpack inventory image            | Medium   |
| BUG-012 | Inconsistent and unstable product pricing     | High     |
| BUG-013 | Misaligned cart and checkout controls         | Low      |

Severity classifications are proposed for this project and
reflect the observed impact within the affected test accounts.

Detailed defect reports are available in
[BugReports.md](documentation/BugReports.md).

## Selected Defect Evidence

### BUG-005: Incorrect Product Details Navigation

Selecting the Sauce Labs Backpack from the product inventory
opens the details page for the Sauce Labs Fleece Jacket.

This creates inconsistencies between the selected product and
the information presented to the user.

**Product selected:**

![Backpack selected](screenshots/bugs/BUG-005-backpack-selected.png)

**Incorrect product details:**

![Incorrect product details](screenshots/bugs/BUG-005-incorrect-fleece-jacket.png)

### BUG-009: Missing Mandatory Field Validation

The checkout workflow allows progression to the order overview
when the required last name field is empty under the error_user
account.

**Missing last name:**

![Missing last name](screenshots/bugs/BUG-009-empty-last-name.png)

**Unexpected checkout progression:**

![Checkout overview](screenshots/bugs/BUG-009-checkout-overview.png)

### BUG-012: Inconsistent Product Pricing

Product prices displayed in the inventory differ from prices
shown on product details and cart pages under the visual_user
account.

Inventory prices also change after page reloads.

![Incorrect inventory prices](screenshots/bugs/BUG-012-inventory-before-reload.png)

## Mobile Responsiveness Testing

Mobile layout testing was conducted using Chrome DevTools
responsive emulation at a viewport of 390 x 844 pixels.

| Account       | Checks | Passed | Failed |
| ------------- | -----: | -----: | -----: |
| standard_user |      8 |      8 |      0 |
| visual_user   |      8 |      6 |      2 |
| **Total**     | **16** | **14** |  **2** |

Testing included:

- Horizontal scrolling
- Product image sizing
- Text readability
- Button accessibility
- Shopping cart alignment
- Checkout form layout
- Element overlapping and clipping

### Mobile Layout Comparison

| Standard User                                                                       | Visual User                                                                     |
| ----------------------------------------------------------------------------------- | ------------------------------------------------------------------------------- |
| ![Standard mobile inventory](screenshots/mobile/standard-user-mobile-inventory.png) | ![Visual mobile inventory](screenshots/mobile/visual-user-mobile-inventory.png) |
| ![Standard mobile cart](screenshots/mobile/standard-user-mobile-cart.png)           | ![Visual mobile cart](screenshots/mobile/visual-user-mobile-cart.png)           |

Mobile testing was performed through browser emulation rather
than physical mobile devices.

## Automation Framework Architecture

The framework follows the Page Object Model design pattern,
separating test logic from browser interaction and element
locators.

```text
JUnit Test Classes
        |
        v
Page Object Classes
        |
        v
Selenium WebDriver
        |
        v
SauceDemo Application

Supporting Components:

BaseTest
    |
    +-- DriverFactory
    +-- Configuration Properties
    +-- Browser Setup and Teardown
    +-- TestFailureExtension
            |
            +-- ScreenshotUtils
```

### Framework Features

- Reusable page object classes
- Centralized browser initialization
- Configurable browser selection
- Headed and headless execution
- Explicit waits
- Test isolation through browser lifecycle management
- Positive and negative test scenarios
- Automatic screenshots for test method failures
- Maven Surefire test reports
- Cross-browser regression execution
- GitHub Actions workflow configuration

## Project Structure

```text
saucedemo-qa-automation/
|
|-- .github/
|   +-- workflows/
|       +-- tests.yml
|
|-- documentation/
|   |-- TestPlan.md
|   |-- TestCases.md
|   |-- BugReports.md
|   |-- ExploratoryTesting.md
|   +-- TestExecutionSummary.md
|
|-- screenshots/
|   |-- baseline/
|   |-- bugs/
|   +-- mobile/
|
|-- src/
|   +-- test/
|       |-- java/
|       |   |-- base/
|       |   |   +-- BaseTest.java
|       |   |
|       |   |-- pages/
|       |   |   |-- LoginPage.java
|       |   |   |-- InventoryPage.java
|       |   |   |-- CartPage.java
|       |   |   +-- CheckoutPage.java
|       |   |
|       |   |-- tests/
|       |   |   |-- LoginTest.java
|       |   |   |-- InventoryTest.java
|       |   |   |-- CartTest.java
|       |   |   |-- CheckoutTest.java
|       |   |   +-- EndToEndTest.java
|       |   |
|       |   +-- utils/
|       |       |-- DriverFactory.java
|       |       |-- ScreenshotUtils.java
|       |       +-- TestFailureExtension.java
|       |
|       +-- resources/
|           +-- config.properties
|
|-- .gitignore
|-- pom.xml
+-- README.md
```

## Getting Started

### Prerequisites

- Java Development Kit 21
- Apache Maven
- Git
- Chrome, Firefox, or Microsoft Edge
- Internet access

Selenium Manager handles compatible browser driver discovery
and provisioning where supported.

### Clone the Repository

```bash
git clone https://github.com/kazmisahab110/saucedemo-qa-automation.git
cd saucedemo-qa-automation
```

### Verify the Environment

```bash
java -version
mvn -version
```

Ensure that Maven is also using Java 21.

### Run All Automated Tests

```bash
mvn clean test
```

### Run Chrome Headless

```bash
mvn clean test "-Dbrowser=chrome" "-Dheadless=true"
```

### Run Firefox Headless

```bash
mvn clean test "-Dbrowser=firefox" "-Dheadless=true"
```

### Run Microsoft Edge Headless

```bash
mvn clean test "-Dbrowser=edge" "-Dheadless=true"
```

### Run a Specific Test Class

```bash
mvn test "-Dtest=LoginTest"
```

### Run End-to-End Tests

```bash
mvn test "-Dtest=EndToEndTest" "-Dbrowser=chrome" "-Dheadless=false"
```

## Configuration

Default configuration is stored in:

`src/test/resources/config.properties`

```properties
baseUrl=https://www.saucedemo.com/
browser=chrome
headless=false
explicitWait=10
```

Browser and headless settings can be overridden using Maven
system properties without modifying the configuration file.

## Test Reporting and Failure Evidence

Maven Surefire generates execution reports in:

```text
target/surefire-reports/
```

Reports include test execution counts, failures, errors,
execution durations, and exception details.

When a test method fails, the custom JUnit extension attempts
to capture a browser screenshot before driver teardown.

Generated failure screenshots are stored in:

```text
screenshots/failures/
```

Generated reports and failure screenshots are excluded from
version control to keep the repository clean.

Curated exploratory testing evidence is maintained separately
under the screenshots directory.

## Continuous Integration

A GitHub Actions workflow is configured to execute the automated
regression suite across Chrome, Firefox, and Microsoft Edge.

The workflow is designed to:

1. Check out the repository.
2. Configure Java 21.
3. Restore Maven dependencies through caching.
4. Execute browser-specific regression tests.
5. Upload Maven Surefire reports.
6. Upload available failure screenshots when a job fails.

The workflow supports pushes to main, pull requests targeting
main, and manual execution.

Workflow configuration:

[GitHub Actions Workflow](.github/workflows/tests.yml)

Hosted CI execution verification is pending initial repository
publication.

## QA Documentation

| Document                                                        | Description                                                          |
| --------------------------------------------------------------- | -------------------------------------------------------------------- |
| [Test Plan](documentation/TestPlan.md)                          | Testing objectives, scope, strategy, risks, and exit criteria        |
| [Test Cases](documentation/TestCases.md)                        | Detailed specifications for 26 automated test cases                  |
| [Bug Reports](documentation/BugReports.md)                      | Defect descriptions, reproduction steps, severity, and evidence      |
| [Exploratory Testing](documentation/ExploratoryTesting.md)      | Manual testing findings and mobile responsiveness results            |
| [Test Execution Summary](documentation/TestExecutionSummary.md) | Regression metrics, execution results, and reliability investigation |

## Engineering Challenges and Lessons Learned

### Browser Compatibility

Implemented browser-specific WebDriver initialization and
investigated browser driver compatibility issues during
cross-browser execution.

### Test Synchronization

Used explicit waits to synchronize browser interactions with
application state changes, including cart count updates and
product removal.

### Regression Reliability

Investigated intermittent Selenium timeout errors through
targeted retesting, environment analysis, and repeated full
regression execution.

Successful retesting was documented without concealing the
original unsuccessful execution.

### Failure Evidence

Implemented automatic failure screenshot capture using a
custom JUnit 5 extension to support troubleshooting and
test result analysis.

### Defect Classification

Documented defects according to observed functional impact,
proposed severity, priority, reproducibility, and available
workarounds.

## Project Limitations

- Testing targets a public demonstration application.
- Exploratory defects are exposed by fault-injected demo accounts.
- Expected behaviour is based on observed baseline functionality
  rather than formal business requirements.
- Automated coverage primarily focuses on user interface testing.
- API, security, load, and performance testing are outside
  the current project scope.
- Mobile testing uses browser emulation rather than physical
  devices.
- Intermittent execution errors remain a known reliability risk.
- Hosted GitHub Actions execution has not yet been verified.
- No real purchases or financial transactions are performed.

## Skills Demonstrated

- Software quality assurance
- Manual and automated testing
- Selenium WebDriver
- Java programming
- JUnit 5
- Page Object Model
- Test planning and test case design
- Functional and regression testing
- Exploratory and usability testing
- Cross-browser compatibility testing
- Responsive layout testing
- Defect reporting and classification
- Defect reproduction and retesting
- Root cause investigation
- Test execution reporting
- Git version control
- Continuous integration configuration

## Author

**Syed Owais Haider Kazmi**

Computer Science | University of New Brunswick

- GitHub: [kazmisahab110](https://github.com/kazmisahab110)
- Portfolio: [Personal Portfolio](https://formula-portfolio.vercel.app)

This project was developed independently as a software quality
assurance portfolio project to demonstrate practical testing,
automation, troubleshooting, and documentation skills.

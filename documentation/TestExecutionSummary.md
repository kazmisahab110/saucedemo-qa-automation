# Test Execution Summary — SauceDemo

## 1. Project Information

| Field             | Details                           |
| ----------------- | --------------------------------- |
| Project           | SauceDemo QA Automation Portfolio |
| Application       | Swag Labs / SauceDemo             |
| Application URL   | https://www.saucedemo.com/        |
| Tester            | Syed Owais Haider Kazmi           |
| Testing Period    | December 2026                     |
| Document Version  | 1.0                               |
| Testing Framework | Selenium WebDriver and JUnit 5    |
| Report Source     | Maven Surefire XML Reports        |

## 2. Executive Summary

The SauceDemo QA Automation Portfolio combines automated
functional testing, regression testing, cross-browser
compatibility testing, end-to-end testing and structured
manual exploratory testing.

The automated regression suite consists of 26 unique
test cases distributed across five Java test classes.

Automated regression testing was performed incrementally
across five development phases using Google Chrome,
Mozilla Firefox and Microsoft Edge.

Analysis of the 45 preserved Maven Surefire XML reports
confirmed 249 successful automated test executions.

The final cross-browser regression round consisted of
78 successful executions, with all 26 automated test
cases passing on each supported browser.

Manual exploratory testing additionally identified
13 documented defects across deliberately fault-injected
application accounts.

## 3. Key Testing Metrics

| Metric                           | Result |
| -------------------------------- | -----: |
| Unique automated test cases      |     26 |
| Automated test classes           |      5 |
| Supported desktop browsers       |      3 |
| Recorded development phases      |      5 |
| Preserved Surefire XML reports   |     45 |
| Cumulative saved test executions |    249 |
| Cumulative saved passed tests    |    249 |
| Cumulative saved failures        |      0 |
| Cumulative saved errors          |      0 |
| Cumulative saved skipped tests   |      0 |
| Saved execution pass rate        |   100% |
| Final cross-browser executions   |     78 |
| Final cross-browser passed tests |     78 |
| Documented exploratory defects   |     13 |
| Exploratory testing accounts     |      4 |
| Mobile verification checks       |     16 |

The cumulative execution count includes repeated
execution of existing test cases during successive
development phases.

It does not represent 249 unique test cases or
every historical test execution.

## 4. Test Environment

| Component                     | Configuration            |
| ----------------------------- | ------------------------ |
| Operating System              | Windows 11               |
| Java                          | 21.0.11                  |
| Selenium WebDriver            | 4.54.0                   |
| JUnit                         | 5.11.4                   |
| Apache Maven                  | 3.10.2                   |
| Maven Surefire                | 3.5.2                    |
| Browsers                      | Chrome, Firefox and Edge |
| Final Cross-Browser Execution | Headless                 |
| Desktop Browser Window        | 1920 x 1080              |
| Mobile Viewport               | 390 x 844                |
| Design Pattern                | Page Object Model        |
| Driver Management             | Selenium Manager         |
| Synchronization               | Explicit waits           |

## 5. Automated Test Coverage

| Module         | Test Class         | Test IDs       | Count |
| -------------- | ------------------ | -------------- | ----: |
| Authentication | LoginTest.java     | TC-01 to TC-05 |     5 |
| Inventory      | InventoryTest.java | TC-06 to TC-11 |     6 |
| Shopping Cart  | CartTest.java      | TC-12 to TC-17 |     6 |
| Checkout       | CheckoutTest.java  | TC-18 to TC-24 |     7 |
| End-to-End     | EndToEndTest.java  | TC-25 to TC-26 |     2 |
| Total          | 5 classes          | TC-01 to TC-26 |    26 |

Detailed test case specifications are available in
[TestCases.md](TestCases.md).

## 6. Incremental Regression Testing

Regression testing was performed after implementing
each major application module.

Previously implemented test cases were executed again
to verify that new automation functionality did not
introduce regressions into existing coverage.

### 6.1 Development Phase Results

| Phase          | Chrome | Firefox | Edge | Total Executions | Passed |
| -------------- | -----: | ------: | ---: | ---------------: | -----: |
| Authentication |      5 |       5 |    5 |               15 |     15 |
| Inventory      |     11 |      11 |   11 |               33 |     33 |
| Shopping Cart  |     17 |      17 |   17 |               51 |     51 |
| Checkout       |     24 |      24 |   24 |               72 |     72 |
| End-to-End     |     26 |      26 |   26 |               78 |     78 |
| Total          |     83 |      83 |   83 |              249 |    249 |

### 6.2 Cumulative Browser Results

| Browser | Tests | Passed | Failures | Errors | Skipped |
| ------- | ----: | -----: | -------: | -----: | ------: |
| Chrome  |    83 |     83 |        0 |      0 |       0 |
| Firefox |    83 |     83 |        0 |      0 |       0 |
| Edge    |    83 |     83 |        0 |      0 |       0 |
| Total   |   249 |    249 |        0 |      0 |       0 |

All executions represented in the preserved
development-phase reports completed successfully.

Earlier troubleshooting and unsuccessful development
executions are not included in these saved totals.

## 7. Final Cross-Browser Regression

The final regression round executed the complete
26-test automation suite on all three supported
desktop browsers.

### 7.1 Execution Results

| Browser | Tests | Passed | Failures | Errors | Skipped | Pass Rate |
| ------- | ----: | -----: | -------: | -----: | ------: | --------: |
| Chrome  |    26 |     26 |        0 |      0 |       0 |      100% |
| Firefox |    26 |     26 |        0 |      0 |       0 |      100% |
| Edge    |    26 |     26 |        0 |      0 |       0 |      100% |
| Total   |    78 |     78 |        0 |      0 |       0 |      100% |

### 7.2 Test Class Results

| Test Class    | Chrome | Firefox |  Edge | Total Passed |
| ------------- | -----: | ------: | ----: | -----------: |
| LoginTest     |    5/5 |     5/5 |   5/5 |           15 |
| InventoryTest |    6/6 |     6/6 |   6/6 |           18 |
| CartTest      |    6/6 |     6/6 |   6/6 |           18 |
| CheckoutTest  |    7/7 |     7/7 |   7/7 |           21 |
| EndToEndTest  |    2/2 |     2/2 |   2/2 |            6 |
| Total         |  26/26 |   26/26 | 26/26 |           78 |

### 7.3 Execution Duration

| Browser  | Suite Duration (Seconds) | Approximate Duration |
| -------- | -----------------------: | -------------------- |
| Chrome   |                    60.83 | 1 min 1 sec          |
| Firefox  |                   184.10 | 3 min 4 sec          |
| Edge     |                    69.81 | 1 min 10 sec         |
| Combined |                   314.74 | 5 min 15 sec         |

Execution durations are calculated by summing the
test suite durations recorded in the Maven Surefire
XML reports.

These values do not necessarily represent the
complete Maven build duration.

### 7.4 Test Class Execution Duration

| Test Class    | Chrome (s) | Firefox (s) | Edge (s) |
| ------------- | ---------: | ----------: | -------: |
| LoginTest     |       9.77 |       32.47 |     9.81 |
| InventoryTest |      11.62 |       41.41 |    13.10 |
| CartTest      |      14.73 |       43.53 |    17.58 |
| CheckoutTest  |      17.86 |       50.90 |    19.53 |
| EndToEndTest  |       6.86 |       15.80 |     9.79 |

Individual class durations are rounded to two
decimal places.

Minor differences between summed rounded class
durations and browser totals are caused by rounding.

### 7.5 Execution Observations

Chrome recorded the shortest suite execution
duration in the final regression round.

Microsoft Edge recorded a slightly longer duration,
while Firefox required approximately three times
the Chrome execution duration.

All three browsers completed the same functional
test coverage successfully.

These measurements reflect the recorded automation
environment and should not be interpreted as a
controlled browser performance benchmark.

## 8. Framework Troubleshooting and Reliability

During automation development, execution issues
were investigated and addressed where possible.

### 8.1 Browser Driver Compatibility

An earlier Microsoft Edge execution encountered
a browser driver compatibility issue.

The Selenium dependency was updated and browser
driver management was handled through Selenium Manager.

Subsequent recorded Edge regression executions
completed successfully.

### 8.2 Shopping Cart Synchronization

An intermittent shopping cart count failure was
observed during multi-product end-to-end testing.

The investigation included:

- Manual verification of the application workflow.
- Isolated execution of the affected automated test.
- Review of shopping cart state transitions.
- Introduction of explicit synchronization conditions.
- Repeated execution of the affected scenario.

The isolated multi-product purchase test subsequently
passed five consecutive executions.

The final cross-browser regression round also passed.

The precise underlying cause of the earlier
intermittent failure was not conclusively established.

### 8.3 Cart Removal Synchronization

An earlier shopping cart removal test encountered
a synchronization issue involving changing page elements.

The removal verification was updated to wait until
the selected product was no longer present.

Subsequent recorded regression executions passed.

### 8.4 Automatic Failure Screenshot Capture

A custom JUnit extension was implemented to capture
screenshots following automated test method failures.

The screenshot mechanism was verified using an
intentional test failure.

The temporary verification test was removed after
successful validation.

Screenshots are captured before browser teardown
and stored locally in screenshots/failures/.

The mechanism has not been independently verified
for every possible setup or teardown failure.

## 9. Manual Exploratory Testing

Manual exploratory testing was conducted separately
from the automated regression suite.

The following demonstration accounts were evaluated:

- standard_user
- problem_user
- error_user
- visual_user

The exploratory testing activities included:

- Baseline functional verification.
- Cross-account behaviour comparison.
- Product information validation.
- Shopping cart and checkout investigation.
- Visual consistency checks.
- Controlled defect retesting.
- Screenshot evidence collection.
- Mobile responsiveness verification.

### 9.1 Defect Severity Distribution

| Severity      | Defect Count |
| ------------- | -----------: |
| Critical (S1) |            2 |
| High (S2)     |            4 |
| Medium (S3)   |            6 |
| Low (S4)      |            1 |
| Total         |           13 |

Severity classifications are proposed assessments
based on observed behaviour and potential impact.

The documented defects were observed primarily
under deliberately fault-injected demonstration
accounts.

They do not represent defects in the automation
framework itself.

### 9.2 Non-Reproduced Checkout Investigation

An additional checkout navigation issue was
investigated under visual_user.

Following application state reset and a fresh
browser session, the complete checkout workflow
executed successfully.

The original behaviour was not reproduced during
the controlled retest.

The observation was retained as an investigation
rather than counted as an additional confirmed defect.

### 9.3 Exploratory Testing Evidence

Detailed results are available in:

- [Exploratory Testing Report](ExploratoryTesting.md)
- [Detailed Bug Reports](BugReports.md)
- [Baseline Screenshots](../screenshots/baseline/)
- [Defect Screenshots](../screenshots/bugs/)

## 10. Mobile Responsiveness Results

Mobile responsiveness was evaluated using Chrome
DevTools device emulation at a 390 x 844 viewport.

Eight verification checks were performed for each
of the two selected application accounts.

| Account       | Checks | Passed | Failed | Pass Rate |
| ------------- | -----: | -----: | -----: | --------: |
| standard_user |      8 |      8 |      0 |      100% |
| visual_user   |      8 |      6 |      2 |       75% |
| Total         |     16 |     14 |      2 |     87.5% |

The failed visual_user checks involved:

- Incorrect shopping cart icon positioning.
- Unexpected overlapping or clipped interface elements.

These observations are documented in the existing
visual defect report, BUG-013.

Mobile verification was performed through browser
emulation rather than physical mobile devices.

Supporting evidence:

[Mobile Screenshots](../screenshots/mobile/)

## 11. Test Evidence and Reporting

### 11.1 Automated Execution Reports

Maven Surefire generates XML and text execution
reports in:

    target/surefire-reports/

Historical reports from the five development phases
were preserved locally in:

    documentation/test-results/

The recorded statistics in this document were
extracted directly from the saved XML reports.

### 11.2 Historical Report Structure

    documentation/test-results/
        chrome/
        firefox/
        edge/
        inventory-phase/
        cart-phase/
        checkout-phase/
        e2e-phase/

The initial browser directories contain authentication
test reports.

Each subsequent phase contains browser-specific
reports for the cumulative regression suite.

### 11.3 Report Privacy

Raw execution reports may contain machine-specific
information, including absolute file paths,
system properties and local environment details.

Generated reports and automatic failure screenshots
are therefore excluded from Git.

This summary provides a curated record of the
preserved execution results.

Curated baseline, defect and mobile screenshots
are retained as portfolio evidence.

### 11.4 Failure Evidence

Automatically generated failure screenshots are
stored locally in:

    screenshots/failures/

The continuous integration workflow is intended
to preserve generated execution reports and
failure screenshots as workflow artifacts.

Successful CI execution must be independently
verified before CI validation is claimed.

## 12. Reproducing the Automated Results

### Complete Regression Suite

    mvn clean test

### Chrome Headless

    mvn clean test "-Dbrowser=chrome" "-Dheadless=true"

### Firefox Headless

    mvn clean test "-Dbrowser=firefox" "-Dheadless=true"

### Edge Headless

    mvn clean test "-Dbrowser=edge" "-Dheadless=true"

### End-to-End Tests

    mvn test "-Dtest=EndToEndTest"

Java 21, Maven and the selected browser must
be available in the execution environment.

Application availability and compatible browser
drivers are also required.

## 13. Test Exit Criteria Assessment

| Exit Criterion                              | Status |
| ------------------------------------------- | ------ |
| Implement all 26 automated test cases       | Met    |
| Complete final Chrome regression            | Met    |
| Complete final Firefox regression           | Met    |
| Complete final Edge regression              | Met    |
| Complete planned exploratory testing        | Met    |
| Document observed defects                   | Met    |
| Complete controlled defect investigations   | Met    |
| Complete planned mobile viewport checks     | Met    |
| Verify automatic failure screenshot capture | Met    |
| Document testing limitations                | Met    |

The planned testing activities have been completed.

Open defects do not prevent portfolio testing
completion because the application is deliberately
fault-injected and defect remediation is outside
the project scope.

Continuous integration validation and repository
publication are separate project delivery activities.

## 14. Testing Limitations

- Saved reports do not represent every historical
  automation execution.
- Earlier development failures were investigated
  but are not included in the cumulative saved totals.
- Formal application requirements were not supplied.
- Automated tests primarily validate standard_user
  behaviour, with locked_out_user used for negative
  authentication testing.
- Manual exploratory defects were not exhaustively
  reproduced across all supported browsers.
- Technical defect root causes were not independently
  established through source code or backend inspection.
- Mobile testing was limited to one emulated viewport.
- No physical mobile device testing was performed.
- No backend, API, security or load testing was performed.
- Browser execution durations are not formal
  performance benchmark results.
- No real financial transactions were processed.
- Successful regression results do not establish
  that the application is free from defects.

## 15. Conclusion

The SauceDemo QA Automation Portfolio demonstrates
a structured software testing process combining
maintainable automation, incremental regression
testing, cross-browser compatibility, end-to-end
workflows and evidence-based manual defect reporting.

The project achieved:

- 26 unique automated functional test cases.
- 249 successful saved regression executions.
- 78 successful final cross-browser executions.
- 13 detailed exploratory defect reports.
- 16 mobile responsiveness verification checks.
- Automatic screenshot capture for test method failures.

The final recorded automated regression round
completed successfully across Chrome, Firefox
and Microsoft Edge.

The project also demonstrates practical failure
investigation, synchronization improvements,
controlled retesting and professional QA documentation.

## 16. Related Documentation

- [Test Plan](TestPlan.md)
- [Automated Test Cases](TestCases.md)
- [Exploratory Testing Report](ExploratoryTesting.md)
- [Detailed Bug Reports](BugReports.md)
- [Project README](../README.md)

## Post-Cleanup Regression Investigation

**Execution date:** December 30, 2026

### Initial Observation

During a full Chrome headless regression execution, 20 of 26 automated test cases passed, while six encountered Selenium TimeoutException errors.

The affected test cases were TC16, TC19, TC20, TC21, TC23 and TC24. The observed errors involved cart removal, cart count synchronization and checkout validation message visibility.

Automatic failure screenshots and Surefire reports were captured and retained for investigation.

### Investigation Approach

- Reviewed exception messages and stack traces.
- Reviewed browser, Java, Maven and Selenium environment information.
- Inspected relevant page objects and test implementations.
- Executed the six affected test cases in headed and headless Chrome.
- Performed two consecutive full headless Chrome regression executions.
- Preserved the original and subsequent test execution reports.

### Retest Results

| Execution                  | Executed | Passed | Failures | Errors | Skipped |
| -------------------------- | -------: | -----: | -------: | -----: | ------: |
| Initial Chrome regression  |       26 |     20 |        0 |      6 |       0 |
| Targeted headed retest     |        6 |      6 |        0 |      0 |       0 |
| Targeted headless retest   |        6 |      6 |        0 |      0 |       0 |
| Full headless regression 1 |       26 |     26 |        0 |      0 |       0 |
| Full headless regression 2 |       26 |     26 |        0 |      0 |       0 |
| **Total**                  |   **90** | **84** |    **0** |  **6** |   **0** |

All 64 subsequent test executions completed successfully without failures, errors or skipped tests.

### Environment Observation

Selenium reported a Chrome DevTools Protocol compatibility warning because the installed Chrome version was 159 and the nearest supported CDP version was 158.

The warning appeared during both unsuccessful and successful executions. Therefore, it was not established as the root cause of the observed errors.

### Investigation Conclusion

The original timeout errors were not reproduced during targeted retesting or two consecutive full regression executions.

The root cause remains unconfirmed. No permanent defect resolution is claimed, and no test assertions were weakened to obtain successful results.

The latest full Chrome regression completed with all 26 automated test cases passing.

The framework is considered suitable for proceeding to repository publication and continuous integration verification, with intermittent execution errors retained as a known reliability risk.

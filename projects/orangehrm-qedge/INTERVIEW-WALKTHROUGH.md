# OrangeHRM QEdge QA Project — Interview Walkthrough

## 1. One-minute project introduction

"I created this OrangeHRM QA practice project based on the QEdge training application. The goal is to demonstrate how I plan and document testing across manual testing, Selenium WebDriver with Java and TestNG, and Playwright with JavaScript. I prepared test scenarios, test cases, a traceability matrix, defect templates, execution trackers and starter automation frameworks. I also configured GitHub Actions to validate the Selenium project build and discover Playwright tests. I clearly separate designed tests from executed tests: the live application's authenticated modules and selectors still need verification, so I do not claim unexecuted tests as passed."

## 2. Project details

| Item | Details |
|---|---|
| Application | QEdge OrangeHRM Build 1 |
| Test URL | http://orangehrm.qedgetech.com/build1 |
| Manual testing | Test scenarios, cases, expected results, execution records |
| Selenium | Java, Maven, TestNG, WebDriver |
| Playwright | JavaScript, Playwright Test |
| CI | GitHub Actions |
| Test data | Synthetic data only |
| Current execution status | Designed coverage; live-site suites not yet executed |

## 3. How I approached testing

1. Identified the application under test and the visible login page.
2. Defined scope and test conditions for authentication and candidate business modules.
3. Prepared positive, negative, boundary and validation scenarios.
4. Mapped test cases to requirements using the traceability matrix.
5. Prepared defect reporting, severity/priority guidance and execution tracking.
6. Created Selenium and Playwright starter suites.
7. Added CI checks for build integrity and test discovery.
8. Kept all live execution results as NOT RUN until authenticated access, actual page structure and test evidence are available.

## 4. Testing concepts to explain

### Smoke testing
A small set of critical checks to determine whether a build is stable enough for deeper testing.

### Sanity testing
Focused testing of a specific changed area after a small change or fix.

### Regression testing
Re-running relevant existing tests to check that a change has not broken previously working functionality.

### Retesting
Testing the exact failed scenario again after a defect is fixed.

### Severity vs priority
- Severity describes the impact of a defect on the application.
- Priority describes how urgently the team should fix it.
- Example: a spelling mistake on a rarely used page may be low severity and low priority; inability to log in for all users may be high severity and high priority.

### Positive and negative testing
- Positive: submit valid input and verify the expected behavior.
- Negative: submit invalid, missing or unsupported input and verify safe validation behavior.

## 5. Manual testing example — login page

| Scenario | Test idea | Expected result |
|---|---|---|
| Valid credentials | Enter authorized valid credentials | User should reach the authorized landing page |
| Empty username | Leave username blank | Required-field validation should appear |
| Empty password | Leave password blank | Required-field validation should appear |
| Both fields empty | Submit without values | Required-field validation should appear |
| Invalid credentials | Enter deliberately invalid test data | Access should be denied with a suitable message |
| Password masking | Type a password | Characters should be masked |
| Keyboard navigation | Navigate using Tab and Enter | Focus and submission should work accessibly |
| Logout/session | Verify logout and protected-page behavior when authorized | Session should end and protected pages should require authentication |

These are test ideas, not recorded execution results.

## 6. Automation framework explanation

### Selenium Java + TestNG
- Maven manages project dependencies and build lifecycle.
- Selenium WebDriver drives browser interactions.
- TestNG organizes test methods and assertions.
- Page Object Model can keep page locators and actions separate from test logic.
- Test reports and screenshots should be attached to actual executions.

### Playwright JavaScript
- Playwright Test provides test organization, assertions and browser fixtures.
- The baseURL is configurable with the ORANGEHRM_BASE_URL environment variable.
- Failure screenshots, video and traces are configured for diagnosis.
- Locators must be checked against the real Build 1 DOM before relying on them.

### Why use both?
Selenium demonstrates Java-based browser automation commonly used in enterprise projects. Playwright demonstrates a modern JavaScript automation approach with built-in tracing and browser test tooling.

## 7. CI/CD explanation

"The GitHub Actions workflow checks that the Selenium Maven project can compile/package and that Playwright dependencies and Chromium can be installed and the tests can be discovered. It also uploads report/evidence folders when those files exist. It intentionally does not run tests against the live QEdge site yet, because authenticated access and verified selectors are not available."

Important distinction:
- Build/package success is not the same as test execution success.
- Test discovery is not the same as browser test execution.
- An uploaded artifact is not proof that a test passed.
- Only a real test run with recorded output can support Pass/Fail status.

## 8. Sample interview questions and answers

**Q: What is the difference between verification and validation?**  
A: Verification checks whether work products meet specified requirements, often through reviews and inspections. Validation checks whether the actual product meets user needs, often through execution and evaluation.

**Q: What is STLC?**  
A: Software Testing Life Cycle. Typical stages are requirement analysis, test planning, test design, environment setup, test execution, defect tracking and test closure.

**Q: What is the bug life cycle?**  
A: A common flow is New, Assigned, Open, Fixed, Retest, Verified and Closed. If the issue remains, it may be Reopened. Exact statuses depend on the team's process.

**Q: What is a test case?**  
A: A documented set of preconditions, steps, test data and expected results used to verify a requirement.

**Q: What is a test scenario?**  
A: A high-level condition or feature to test. Multiple detailed test cases can come from one scenario.

**Q: What is Page Object Model?**  
A: A design pattern that stores page-specific locators and actions in page classes, helping reduce duplication and improve maintainability.

**Q: Why use TestNG?**  
A: It provides annotations, assertions, grouping, data-driven testing and suite execution support.

**Q: Why use Playwright?**  
A: It offers browser automation, auto-waiting, browser contexts, tracing and built-in test runner features.

**Q: What is an assertion?**  
A: An assertion compares actual behavior with the expected result. A failed assertion indicates that the check did not meet its expected condition.

**Q: How do you report a bug?**  
A: Include a clear title, environment, preconditions, reproducible steps, expected result, actual result, severity, priority and supporting evidence. Never include passwords or private user data.

**Q: What is the purpose of an RTM?**  
A: A Requirements Traceability Matrix maps requirements to test cases so coverage and gaps can be tracked.

**Q: What is the difference between retesting and regression testing?**  
A: Retesting checks whether a specific defect is fixed. Regression testing checks whether related existing functionality still works after a change.

## 9. Honest status statement

At the time this document was prepared:
- The login page was reached and its visible controls were observed.
- Authentication was not completed.
- Dashboard and protected modules were not inspected.
- Candidate automation selectors remain unverified against the live Build 1 DOM.
- Manual, Selenium and Playwright live-site tests have not been executed.
- CI checks are setup validation only, not live application test results.

Update this section only when new evidence is collected. Never change NOT RUN to PASS based only on test design, compilation or test discovery.

## 10. Safe execution checklist

- [ ] Use an account you are authorized to use; enter credentials locally, never in GitHub files.
- [ ] Confirm the environment and application version.
- [ ] Inspect the actual page DOM/accessibility tree and verify locators.
- [ ] Use synthetic test data.
- [ ] Execute each case and record Pass, Fail, Blocked or Not Run.
- [ ] Save screenshots/logs without passwords or employee personal data.
- [ ] Create defect records only for reproducible observed issues.
- [ ] Update the execution summary and coverage tracker from real results.

## 11. How to present this project on a resume

**OrangeHRM QA Practice Project | Manual Testing, Selenium, Playwright**

- Designed manual test scenarios and test cases for an HR management training application.
- Prepared traceability, defect-reporting and test-execution documentation.
- Developed starter browser automation suites using Selenium WebDriver with Java/TestNG and Playwright with JavaScript.
- Configured GitHub Actions for Maven build validation, Playwright test discovery and conditional artifact collection.
- Documented execution status transparently; live-site test execution and selector verification remain pending.

Do not describe this as professional client experience or claim a number of passed tests unless actual execution evidence supports it.

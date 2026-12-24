# OrangeHRM — QEdge Build 1 QA Practice Project

[![QA Project Validation](https://github.com/Karmaprakash97534/prakash-qa-portfolio/actions/workflows/qa-project-validation.yml/badge.svg)](https://github.com/Karmaprakash97534/prakash-qa-portfolio/actions/workflows/qa-project-validation.yml)

**Application under test:** [QEdge OrangeHRM Build 1](http://orangehrm.qedgetech.com/build1)  
**Project type:** Training / practice project documentation  
**Testing coverage:** Manual testing, Selenium WebDriver and Playwright

> **Execution integrity:** These documents define test coverage and starter automation. They do not claim that tests have been executed against the live application. The Build 1 login page (OrangeHRM 4.10.1) has been reached and its visible login controls confirmed. Authentication was not completed, so the dashboard, protected modules and application DOM have not yet been inspected. All execution statuses remain **NOT RUN** until the page is accessed and tests are run with authorized test credentials.

## Portfolio showcase
- [Project showcase and interview explanation](PROJECT-SHOWCASE.md)
- [QA interview walkthrough and sample answers](INTERVIEW-WALKTHROUGH.md)

## Reports
- [Login page observation and login-focused test design](LOGIN-PAGE-OBSERVATION.md)
- [Synthetic test data and execution readiness checklist](TEST-DATA-AND-EXECUTION-CHECKLIST.md)
- [Manual Testing Report](manual-testing-report.md)
- [Selenium Automation Report](selenium-automation-report.md)
- [Playwright Testing Report](playwright-testing-report.md)
- [Build 1 module-wise test plan](BUILD1-TEST-PLAN.md)
- [Requirements traceability matrix](TRACEABILITY-MATRIX.md)
- [Module coverage and execution tracker](MODULE-COVERAGE-EXECUTION-TRACKER.md)
- [API test plan and endpoint discovery template](API-TEST-PLAN.md)
- [API discovery and execution worksheet](API-DISCOVERY-AND-EXECUTION-WORKSHEET.md)
- [Test execution log and release exit criteria](TEST-EXECUTION-LOG.md)
- [Test execution summary template](TEST-EXECUTION-SUMMARY-TEMPLATE.md)
- [Build 1 locator discovery guide](LOCATOR-DISCOVERY-GUIDE.md)
- [Bug report template](BUG-REPORT-TEMPLATE.md)
- [Defect severity and priority guide](DEFECT-SEVERITY-PRIORITY-GUIDE.md)
- [Execution guide](EXECUTION-GUIDE.md)

## Continuous integration
The latest verified [OrangeHRM QA Project Validation run #28](https://github.com/Karmaprakash97534/prakash-qa-portfolio/actions/runs/51663309853) completed successfully on commit `064864d`. Both jobs passed:
- **Selenium Maven build:** Java setup and `mvn -B -DskipTests package` completed successfully. This compiles/packages the project; it does not execute Selenium tests.
- **Playwright install and test discovery:** Node setup, dependency installation, Chromium installation and `npx playwright test --list` completed successfully. This discovers tests; it does not execute them in a browser against Build 1.

The workflow also completed its artifact-upload steps. GitHub listed a Playwright evidence artifact for this run; no Selenium Surefire report artifact was listed. The Selenium job skips tests, so no Surefire test results are expected from this CI job. Artifact upload or workflow success must not be described as live test passes.

The workflow deliberately does not execute tests against the live training site because authenticated access and verified Build 1 locators are not yet available. See [QA project validation workflow](../../.github/workflows/qa-project-validation.yml), [test execution log](TEST-EXECUTION-LOG.md) and [workflow artifacts](https://github.com/Karmaprakash97534/prakash-qa-portfolio/actions/runs/51663309853).

## Scope
- Authentication and session management
- Dashboard and navigation
- PIM / employee information (only where available and authorized)
- Leave and Time modules (only where available and authorized)
- Admin/user management and role-based access (only where available and authorized)
- Input validation, usability, browser compatibility and regression

## Current coverage baseline
| Suite | Designed coverage | Executed | Result |
|---|---:|---:|---|
| Manual | 25 cases | 0 | Not Run |
| Selenium | 12 candidates | 0 | Not Run |
| Playwright | 12 candidates | 0 | Not Run |

These are designed cases, not passed tests. Do not calculate a pass rate until execution evidence exists.

## Runnable starter automation
- [Selenium Java + TestNG](selenium-framework/)
- [Playwright JavaScript](playwright-framework/)

The starter suites use legacy OrangeHRM locator conventions. Confirm the actual Build 1 page selectors before trusting or extending them.

## Responsible testing
- Use only accounts and environments you are authorized to test.
- Do not commit passwords, cookies, personal employee data or production records.
- Use synthetic training records and avoid destructive actions.
- Record actual results and evidence before marking a case Pass or Fail.

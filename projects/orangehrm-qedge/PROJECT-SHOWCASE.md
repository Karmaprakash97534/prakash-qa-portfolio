# OrangeHRM QA Project — Portfolio Showcase

## Project overview
A QA practice project for the QEdge OrangeHRM Build 1 training application. It demonstrates how a fresher QA engineer plans coverage, documents test cases, prepares UI automation, tracks traceability and validates a test repository with CI.

**Application:** http://orangehrm.qedgetech.com/build1  
**Repository:** https://github.com/Karmaprakash97534/prakash-qa-portfolio  
**Project folder:** `projects/orangehrm-qedge/`

## Skills demonstrated
- Manual testing: functional, negative, validation, smoke, regression and session checks
- Test design: scenarios, expected results, priorities and execution status
- Automation preparation: Selenium WebDriver + Java + TestNG + Maven
- Browser automation preparation: Playwright Test + JavaScript
- API testing strategy: endpoint discovery, authentication, authorization, validation and data integrity
- QA documentation: test plan, execution log, bug template and requirements traceability matrix
- CI: GitHub Actions build validation and Playwright test discovery

## Project deliverables
| Deliverable | Location |
|---|---|
| Main project guide | [README](README.md) |
| Delivery status and remaining live-test gates | [Delivery status](PROJECT-DELIVERY-STATUS.md) |
| Manual test report | [Manual testing report](manual-testing-report.md) |
| Selenium report | [Selenium report](selenium-automation-report.md) |
| Playwright report | [Playwright report](playwright-testing-report.md) |
| Module-wise strategy | [Build 1 test plan](BUILD1-TEST-PLAN.md) |
| API strategy | [API test plan](API-TEST-PLAN.md) |
| Traceability | [RTM](TRACEABILITY-MATRIX.md) |
| Execution evidence log | [Execution log](TEST-EXECUTION-LOG.md) |
| Defect documentation | [Bug report template](BUG-REPORT-TEMPLATE.md) |
| Local setup | [Execution guide](EXECUTION-GUIDE.md) |
| Selenium source | [Selenium framework](selenium-framework/) |
| Playwright source | [Playwright framework](playwright-framework/) |

## Current coverage baseline
| Suite | Planned items | Verified live executions |
|---|---:|---:|
| Manual | 25 | 0 |
| Selenium candidates | 12 | 0 |
| Playwright candidates | 12 | 0 |
| API scenarios | 12 | 0 |

The manual, Selenium and Playwright counts are design/planning items, not test passes. API scenarios are a discovery plan, not verified endpoint tests.

## CI evidence
The GitHub Actions workflow **OrangeHRM QA Project Validation** completed successfully in [run #39](https://github.com/Karmaprakash97534/prakash-qa-portfolio/actions/runs/51665952753).

Verified by that workflow:
- Selenium Maven compile/package step: successful.
- Playwright dependencies and Chromium installation: successful.
- Playwright test discovery: successful.

Run #39 compiled/packaged the Selenium project with tests skipped, and discovered 3 Playwright tests after installing dependencies and Chromium. The workflow does not execute the test suites against the live QEdge application. CI success confirms build/setup and discovery only.

## Known limitations and next execution gate
An unauthenticated inspection of the supplied Build 1 URL returned a login-required response. The authenticated UI, available modules, role permissions and DOM locators have not been verified. The starter automation contains legacy OrangeHRM locator assumptions that must be checked against the actual Build 1 page before execution.

To finish live validation:
1. Sign in to Build 1 in a browser using an authorized training account.
2. Capture a sanitized dashboard screenshot; do not share passwords, cookies or employee personal information.
3. Confirm visible modules and the test role's permissions.
4. Inspect the login form DOM and update selectors if required.
5. Run manual cases and the Selenium/Playwright suites with approved synthetic data.
6. Attach sanitized screenshots/reports and update the execution log with observed outcomes.

## Interview explanation
"I created a QA practice project around a training HRMS application. I prepared manual test coverage, Selenium with Java and TestNG, Playwright with JavaScript, an API test strategy, a traceability matrix and defect templates. I also configured GitHub Actions to compile the Selenium project and discover Playwright tests. I clearly separate CI validation from live application execution, and I will report live test results only after authenticated access and evidence are available."

## Responsible testing
Use only authorized training accounts and synthetic records. Never commit credentials, session cookies, tokens or real employee data. Avoid destructive or security testing unless explicitly authorized.

# OrangeHRM — QEdge Training Practice Project

**Application under test:** [QEdge OrangeHRM login](http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login)  
**Project type:** Training / practice project documentation  
**Testing coverage:** Manual testing, Selenium WebDriver and Playwright

> **Execution integrity:** These documents define test coverage and reporting templates. They do not claim that tests have been executed against the live application. The legacy URL could not be independently verified during report preparation. All execution statuses remain **NOT RUN** until the application is reachable and tests are executed with authorized test credentials.

## Reports

- [Manual Testing Report](manual-testing-report.md)
- [Selenium Automation Report](selenium-automation-report.md)
- [Playwright Testing Report](playwright-testing-report.md)

## Scope

- Authentication: valid/invalid login, empty fields, password masking, logout and session behavior.
- Dashboard and navigation: landing page, menus, links and access control.
- Employee information (PIM): employee search, create/edit validation, required fields and record visibility.
- Leave and time modules: navigation, form validation and date/input handling where available.
- Admin/user management: role-based access and user maintenance where available.
- Cross-cutting: usability, error handling, browser compatibility and regression.

## Test environment

| Item | Planned value |
|---|---|
| Application | QEdge OrangeHRM legacy URL supplied by trainee |
| Browsers | Chrome and Firefox (where supported) |
| Manual execution | Browser-based |
| Selenium | Java, Selenium WebDriver, TestNG, Maven |
| Playwright | JavaScript/TypeScript, Playwright Test |
| Test data | Dedicated authorized training accounts only |
| Evidence | Screenshots, logs, HTML reports and traces |

## Status summary

| Suite | Designed coverage | Executed | Result |
|---|---:|---:|---|
| Manual | 25 test cases | 0 | Not Run |
| Selenium | 12 automation candidates | 0 | Not Run |
| Playwright | 12 automation candidates | 0 | Not Run |

Counts are designed coverage, not passed test counts. Update this table only after real execution.

## Responsible testing notes

- Use only accounts and environments you are authorized to test.
- Do not commit passwords, session cookies, personal employee data or production records.
- Record actual observed results and attach evidence before marking a case Pass or Fail.
- If the old training site is unavailable, use an approved local/demo environment and clearly identify the environment in the report.


## Runnable starter automation projects

- [Execution guide](EXECUTION-GUIDE.md)
- [Selenium Java + TestNG starter](selenium-framework/)
- [Playwright JavaScript starter](playwright-framework/)

The starter suites currently cover login-page visibility and negative login behavior using legacy OrangeHRM locator conventions. These locators and assertions must be confirmed against the live page. The source files have been committed, but **the suites have not yet been executed**.

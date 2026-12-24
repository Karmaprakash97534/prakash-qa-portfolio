# OrangeHRM — Local Test Execution Guide

These are starter automation projects. The legacy training application and selectors must be verified before trusting any result. No execution is claimed by adding these source files.

## Environment

- Java 17+
- Maven 3.9+
- Google Chrome
- Node.js LTS and npm
- Network access to the training application
- Authorized test account only for positive login and protected-module tests

## Selenium + TestNG

From `projects/orangehrm-qedge/selenium-framework`:

~~~bash
mvn clean test
~~~

Optional environment overrides:

~~~bash
# PowerShell
$env:ORANGEHRM_BASE_URL="http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login"
$env:HEADLESS="true"
mvn clean test
~~~

Selenium Manager may resolve a compatible ChromeDriver automatically when supported.

## Playwright

From `projects/orangehrm-qedge/playwright-framework`:

~~~bash
npm install
npx playwright install chromium
npm test
npm run report
~~~

PowerShell URL override:

~~~powershell
$env:ORANGEHRM_BASE_URL="http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login"
npm test
~~~

## Expected outputs

- Selenium: Maven Surefire / TestNG output under `target/surefire-reports`.
- Playwright: HTML report under `playwright-report`; traces/screenshots under `test-results`.

## Before running

1. Confirm the URL is reachable and testing is permitted.
2. Inspect the login page DOM; confirm IDs `txtUsername`, `txtPassword`, `btnLogin` still exist.
3. If the site redirects or selectors differ, update the tests based on observed DOM.
4. Negative tests use dummy credentials only. Never store a real password in source control.
5. For positive login, pass credentials through environment variables and add a dedicated test that is disabled until an authorized account is supplied.
6. Do not run employee create/edit/delete or leave approval against real people or production data.

## Honest result reporting

Record the date, URL/build, OS, browser version, command, tests run, pass/fail/skip totals and evidence. A source-code commit is not proof that tests passed.

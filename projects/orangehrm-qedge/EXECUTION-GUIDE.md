# OrangeHRM Build 1 — Local Test Execution Guide

These are starter automation projects. The Build 1 URL currently responds with a login-required result during unauthenticated inspection. Confirm the page in a browser and inspect its DOM before trusting any test result. No execution is claimed by adding source files.

## Environment
- Java 17+
- Maven 3.9+
- Google Chrome
- Node.js LTS and npm
- Access to the QEdge training application
- Authorized training account for positive login and protected-module tests

## Selenium + TestNG
From `projects/orangehrm-qedge/selenium-framework`:

```bash
mvn clean test
```

PowerShell:

```powershell
$env:ORANGEHRM_BASE_URL="http://orangehrm.qedgetech.com/build1"
$env:HEADLESS="true"
mvn clean test
```

## Playwright
From `projects/orangehrm-qedge/playwright-framework`:

```bash
npm install
npx playwright install chromium
npm test
npm run report
```

PowerShell:

```powershell
$env:ORANGEHRM_BASE_URL="http://orangehrm.qedgetech.com/build1"
npm test
```

## Before execution
1. Open Build 1 in a browser and confirm the login screen loads.
2. Inspect the DOM and confirm whether `txtUsername`, `txtPassword`, and `btnLogin` exist. Update locators if they differ.
3. Run negative tests with dummy credentials only.
4. For positive login, use a dedicated authorized training account. Supply secrets through environment variables or a local ignored file; never commit credentials.
5. Confirm module availability and role permissions before adding PIM, Leave, Time or Admin tests.
6. Use synthetic training data only. Do not create, edit or delete real employee records.

## Evidence and reporting
- Selenium: `target/surefire-reports`
- Playwright: `playwright-report`, `test-results`
- Record date, Build 1 URL, OS, browser version, command, tests run, pass/fail/skip totals and evidence.
- A code commit is not proof of test execution. Keep all cases as NOT RUN until executed.

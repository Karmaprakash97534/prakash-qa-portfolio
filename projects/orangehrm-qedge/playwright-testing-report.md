# OrangeHRM Playwright Testing Report

## 1. Report status

| Field | Value |
|---|---|
| Framework plan | Playwright Test + JavaScript / TypeScript |
| Browsers planned | Chromium; Firefox and WebKit if supported |
| Automation candidates | 12 |
| Executed | 0 |
| Passed / Failed / Skipped | 0 / 0 / 0 |
| Status | DESIGN ONLY — NOT RUN |

This report defines a proposed Playwright suite. No browser run or live-site result is claimed.

## 2. Proposed project structure

```text
orangehrm-playwright/
├── package.json
├── playwright.config.js
├── tests/
│   ├── login.spec.js
│   ├── navigation.spec.js
│   ├── pim.spec.js
│   └── authorization.spec.js
├── pages/
│   └── LoginPage.js
└── test-results/
```

## 3. Playwright test candidates

Every candidate is **NOT RUN**.

| ID | Scenario | Expected result | Priority |
|---|---|---|---|
| ORH-PW-001 | Login page loads | Login controls are visible | High |
| ORH-PW-002 | Empty credentials | Validation is displayed | High |
| ORH-PW-003 | Invalid password | Authentication is rejected | High |
| ORH-PW-004 | Unknown username | Authentication is rejected | High |
| ORH-PW-005 | Username only | Password validation is displayed | Medium |
| ORH-PW-006 | Password only | Username validation is displayed | Medium |
| ORH-PW-007 | Valid authorized login | Landing page is displayed | Critical |
| ORH-PW-008 | Logout | Session is ended | High |
| ORH-PW-009 | Dashboard menu navigation | Selected module opens | Medium |
| ORH-PW-010 | PIM navigation | PIM page opens for permitted role | High |
| ORH-PW-011 | Employee search | Matching training record is shown | High |
| ORH-PW-012 | Restricted route | Access is denied for unauthorized role | Critical |

## 4. Suggested configuration

- Use `baseURL` from an environment variable.
- Use isolated browser contexts per test.
- Use `getByRole`, `getByLabel` and stable test IDs where possible.
- Enable screenshot and trace capture on failure.
- Use retries only for diagnosis; investigate flaky tests instead of hiding failures.
- Store credentials in CI secrets or local environment variables.

## 5. Example execution commands

After creating the project and installing Playwright:

```bash
npm install
npx playwright install
npx playwright test
npx playwright show-report
```

## 6. Execution summary

| Metric | Value |
|---|---:|
| Designed Playwright cases | 12 |
| Executed | 0 |
| Passed | 0 |
| Failed | 0 |
| Skipped | 0 |
| Result | NOT RUN |

## 7. Cross-browser regression plan

Run the stable smoke subset on Chromium first. Add Firefox and WebKit only after confirming the application supports those browsers and the legacy application is reachable. Compare functional outcomes, not pixel-identical rendering.

## 8. Risks / limitations

- The supplied OrangeHRM URL is a legacy training endpoint and its current availability has not been confirmed.
- Actual selectors, menu names and role permissions must be inspected in the running application.
- Use only authorized test accounts and synthetic training data.
- Do not record employee personal information in screenshots or reports.

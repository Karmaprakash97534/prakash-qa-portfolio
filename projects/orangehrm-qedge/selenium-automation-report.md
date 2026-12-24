# OrangeHRM Selenium Automation Report

## 1. Report status

| Field | Value |
|---|---|
| Framework plan | Java + Selenium WebDriver + TestNG + Maven |
| Application | QEdge OrangeHRM legacy training URL |
| Automation candidates | 12 |
| Executed | 0 |
| Passed / Failed / Skipped | 0 / 0 / 0 |
| Status | DESIGN ONLY — NOT RUN |

This is an automation coverage plan, not a claim that a Selenium suite has been implemented or executed.

## 2. Proposed framework structure

```text
orangehrm-selenium/
├── pom.xml
├── testng.xml
├── src
│   ├── main/java
│   │   ├── config/ConfigReader.java
│   │   ├── driver/DriverFactory.java
│   │   └── pages/LoginPage.java
│   └── test/java
│       ├── base/BaseTest.java
│       ├── tests/LoginTests.java
│       ├── tests/NavigationTests.java
│       └── listeners/TestListener.java
└── reports/
    ├── screenshots/
    └── execution-summary/
```

## 3. Automation candidates

All cases are **NOT RUN** until implemented and executed against an authorized, reachable environment.

| ID | Automated scenario | Main assertion | Priority |
|---|---|---|---|
| ORH-SEL-001 | Login page loads | Username, password and submit controls are visible | High |
| ORH-SEL-002 | Empty login submit | Required-field validation appears | High |
| ORH-SEL-003 | Invalid credentials | User remains unauthenticated | High |
| ORH-SEL-004 | Username only | Password validation appears | Medium |
| ORH-SEL-005 | Password only | Username validation appears | Medium |
| ORH-SEL-006 | Valid login | Authorized landing page appears | Critical |
| ORH-SEL-007 | Logout | Login page appears and session ends | High |
| ORH-SEL-008 | Dashboard navigation | Expected page heading/menu appears | Medium |
| ORH-SEL-009 | PIM page navigation | PIM page is visible for authorized role | High |
| ORH-SEL-010 | Employee search | Search result matches test data | High |
| ORH-SEL-011 | Leave navigation | Leave page is visible when role permits | Medium |
| ORH-SEL-012 | Unauthorized route | Protected route is denied for restricted role | Critical |

## 4. Suggested TestNG groups

- `smoke`: page load, valid login, logout
- `regression`: login validation, navigation, search and form checks
- `authorization`: role-restricted routes

## 5. Reporting and evidence

Capture for each failure:
- Test method and TestNG result
- Screenshot with timestamp
- Browser console / driver logs where relevant
- Exception and stack trace
- Environment and browser version

Recommended reports: TestNG HTML output and optionally Allure if the Maven plugin is correctly configured.

## 6. Execution summary

| Metric | Value |
|---|---:|
| Designed automation cases | 12 |
| Executed | 0 |
| Passed | 0 |
| Failed | 0 |
| Skipped | 0 |
| Defects confirmed | 0 |
| Result | NOT RUN |

## 7. Important implementation notes

- Keep credentials in environment variables or a local ignored config file; never commit secrets.
- Use explicit waits instead of fixed sleeps.
- Prefer stable IDs / accessible locators; avoid brittle absolute XPath.
- Do not automate destructive employee or leave actions against real data.
- Verify the legacy site is reachable and inspect its actual DOM before writing locators.

# OrangeHRM Build 1 — Test Data and Execution Readiness

## Purpose
Prepare repeatable, safe test execution for the QEdge training application. This document is a test-design aid; it does not assert that the application modules or workflows have been verified.

## Safety and test-data rules
- Use only a training account and environment for which testing is authorized.
- Do not put passwords, access tokens, cookies, employee personal information or production data in GitHub.
- Supply credentials locally through environment variables or a secret manager. Never hard-code them in JavaScript, Java, YAML or reports.
- Use synthetic names and email addresses reserved for testing (for example, `qa.employee01@example.test`).
- Avoid real phone numbers, government identifiers, bank details or real employee records.
- Do not create, edit, approve or delete records until the account's permission and the test environment's reset/recovery process are understood.
- Capture screenshots with passwords, names, email addresses and other personal information hidden.

## Synthetic test-data catalogue

| Data ID | Example value | Intended use | Notes |
|---|---|---|---|
| TD-LOGIN-EMPTY | Blank username and password | Required-field validation | No account data |
| TD-LOGIN-INVALID | Deliberately invalid dummy values | Negative login | Do not reuse a real person's username |
| TD-EMP-001 | QA Employee One | Employee search/create tests, if authorized | Synthetic only |
| TD-EMAIL-001 | qa.employee01@example.test | Email validation, if supported | Reserved test domain |
| TD-SEARCH-NONE | NoSuchQaEmployee987 | No-result search | Synthetic query |
| TD-DATE-VALID | Start date before end date | Date-range validation | Choose dates allowed by the training environment |
| TD-DATE-INVALID | End date before start date | Negative date validation | Do not submit if it triggers a real workflow |

## Execution readiness checklist

### Access and environment
- [ ] Confirm the exact Build 1 URL and application version.
- [ ] Sign in using an authorized account in a private browser session.
- [ ] Record the account role without recording the username or password.
- [ ] Capture a sanitized dashboard screenshot.
- [ ] List only modules visible to this role.
- [ ] Confirm whether each module is view-only or allows test data changes.
- [ ] Record browser name/version, operating system and execution date.

### DOM and locator discovery
- [ ] Inspect the login form's accessible names, labels, input types and stable attributes.
- [ ] Confirm whether username and password fields have associated labels.
- [ ] Confirm the login button's accessible role/name.
- [ ] Inspect the dashboard heading and visible navigation items.
- [ ] Prefer role/name or label locators; use stable IDs/names when necessary.
- [ ] Check locator uniqueness before adding it to page objects.
- [ ] Do not infer selectors from screenshots or copy legacy selectors without verification.

### Test execution
- [ ] Run login-page smoke checks first.
- [ ] Run negative login cases using dummy values.
- [ ] Run positive login only with the authorized training account.
- [ ] Verify logout and protected-page behavior.
- [ ] Add module tests only after confirming module presence and permission.
- [ ] Use synthetic data and avoid destructive operations.
- [ ] Save actual reports, screenshots and logs.
- [ ] Record Pass, Fail, Blocked or Not Run per test case.

## Result definitions
| Status | Use when |
|---|---|
| Pass | Actual behavior matches the expected result and evidence is retained |
| Fail | Actual behavior differs from expected behavior and is reproducible |
| Blocked | Test cannot proceed due to access, environment or dependency issue |
| Not Run | Test has not been attempted |
| Not Applicable | Scope owner confirms the feature is absent or outside scope |

Do not mark a module Not Applicable solely because it was not visible to one role; record the role and access limitation.

## Minimum evidence for a defect
1. Unique defect ID and concise title.
2. Build, browser and date.
3. Preconditions and sanitized test data.
4. Reproducible steps.
5. Expected and actual results.
6. Screenshot, trace or log with secrets and personal data removed.
7. Severity, priority and reproducibility.
8. Retest result after a fix.

## Exit criteria
- All in-scope cases have a valid status.
- Critical/high defects are fixed or formally accepted.
- Failed cases link to reproducible defects.
- Fixes have retest and regression evidence.
- Reports disclose build, environment, coverage and limitations.
- No secrets or personal data are committed.

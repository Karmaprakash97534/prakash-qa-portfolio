# OrangeHRM Build 1 — Requirements Traceability Matrix

> This is a planning baseline derived from the proposed test scope. Confirm each module and requirement in the authenticated Build 1 application before execution. IDs below are planned identifiers, not evidence of executed tests.

| Requirement ID | Requirement / area | Planned test coverage | Test type | Status |
|---|---|---|---|---|
| ORG-REQ-001 | User can access the login page | ORG-TC-001 to 005 | UI / Functional | Not Run |
| ORG-REQ-002 | Login validates credentials | ORG-TC-006 to 010 | Positive / Negative | Not Run |
| ORG-REQ-003 | Session and logout behavior | ORG-TC-011 to 014 | Functional / Security | Not Run |
| ORG-REQ-004 | Dashboard loads after authorized login | ORG-TC-015 to 017 | Smoke / UI | Not Run |
| ORG-REQ-005 | Navigation shows available modules | ORG-TC-018 to 020 | Functional | Not Run |
| ORG-REQ-006 | Employee information workflows | ORG-TC-021 to 025 | Functional / Validation | Not Run |
| ORG-REQ-007 | Leave and Time workflows | Confirm cases after module discovery | Functional / Regression | Not Run |
| ORG-REQ-008 | Admin and role permissions | Confirm cases after role discovery | Authorization | Not Run |
| ORG-REQ-009 | Input validation and error handling | Confirm cases after UI discovery | Negative / Boundary | Not Run |
| ORG-REQ-010 | Browser and responsive compatibility | Confirm supported browsers/devices | Compatibility | Not Run |

## Coverage rules
- Map every approved requirement to one or more test cases.
- Map each defect to its originating test case and requirement.
- Mark a requirement covered only after its mapped test has an actual result and evidence.
- Use Blocked when credentials, access, data or environment prevent execution.
- Do not infer that a module exists merely because it appears in this planning document.

## Execution summary
| Metric | Current value |
|---|---:|
| Planned manual cases in baseline report | 25 |
| Planned Selenium candidates | 12 |
| Planned Playwright candidates | 12 |
| Executed tests verified in this project | 0 |
| Confirmed defects | 0 |

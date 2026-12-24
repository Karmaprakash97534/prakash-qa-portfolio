# OrangeHRM Build 1 — Playwright Testing Report

## Status
| Item | Value |
|---|---|
| Application | http://orangehrm.qedgetech.com/build1 |
| Stack | Playwright Test + JavaScript |
| Browser baseline | Chromium |
| Planned cases | 12 |
| Executed / Passed / Failed | 0 / 0 / 0 |
| Result | NOT RUN |

The starter suite exists in `playwright-framework/`. Confirm the authenticated Build 1 UI and actual selectors before relying on test results.

## Test candidates
| ID | Scenario | Expected result |
|---|---|---|
| ORH-B1-PW-001 | Login page loads | Login controls visible |
| ORH-B1-PW-002 | Empty credentials | Validation shown; no login |
| ORH-B1-PW-003 | Wrong password | Authentication rejected |
| ORH-B1-PW-004 | Unknown username | Authentication rejected |
| ORH-B1-PW-005 | Username only | Password validation shown |
| ORH-B1-PW-006 | Password only | Username validation shown |
| ORH-B1-PW-007 | Valid authorized login | Landing page displayed |
| ORH-B1-PW-008 | Logout | Session ends |
| ORH-B1-PW-009 | Dashboard menu navigation | Selected page opens |
| ORH-B1-PW-010 | PIM navigation | Opens for authorized role, if present |
| ORH-B1-PW-011 | Employee search | Synthetic record is found |
| ORH-B1-PW-012 | Restricted route | Unauthorized role is blocked |

## Evidence and regression
Use HTML report, trace, screenshot and video on failure. Run Chromium smoke first; add other browsers only after compatibility is established. Use synthetic data and never store credentials in source control.

## Execution summary
No tests have been executed. All cases remain NOT RUN; no pass rate or confirmed defect count is available.

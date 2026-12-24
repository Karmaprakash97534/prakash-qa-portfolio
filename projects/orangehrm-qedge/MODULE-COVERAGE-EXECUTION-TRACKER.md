# OrangeHRM Build 1 — Module Coverage & Execution Tracker

> Living planning tracker. Module availability and behavior must be confirmed in the authenticated QEdge Build 1 environment. A planned module is not proof that it exists in this build. Do not mark coverage complete without an executed test and evidence.

## Status definitions

| Status | Meaning | Evidence required |
|---|---|---|
| Not Run | Test is designed but has not been attempted | None yet; keep execution blank |
| Blocked | Attempt cannot proceed because of access, environment, data or dependency | Record blocker and date |
| Pass | Actual result matches expected result | Run details and evidence |
| Fail | Actual result differs from expected result | Reproduction steps, evidence and linked defect |

## Module coverage tracker

| Area | Planned coverage | Discovery status | Execution status | Next action |
|---|---|---|---|---|
| Login page | Page access, visible controls, required fields, invalid login, error handling | Login page observed; authenticated access not completed | Not Run | Sign in through an authorized training account; verify behavior and selectors |
| Session / logout | Session persistence, logout, protected-page behavior | Not inspected | Not Run | Discover after authorized login |
| Dashboard | Initial load, widgets, navigation entry points | Not inspected | Not Run | Record only widgets actually visible |
| PIM / Employee | Search, create/edit validation, employee details | Not inspected; availability unconfirmed | Not Run | Confirm module and permitted role before designing detailed cases |
| Leave | Leave list, request, validation, approval flow | Not inspected; availability unconfirmed | Not Run | Confirm module, role and safe test data |
| Time | Time entries and validation | Not inspected; availability unconfirmed | Not Run | Confirm module and role |
| Admin / Users | User search, role/permission behavior | Not inspected; availability unconfirmed | Not Run | Confirm authorized admin access; avoid privilege changes |
| Cross-browser / responsive | Layout and core flows on supported browsers | Browser support not confirmed | Not Run | Identify supported browser matrix first |

## Execution ledger

Add one row per actual test attempt. Do not pre-fill outcomes.

| Run ID | Test Case ID | Module | Build / environment | Browser and version | Date | Status | Evidence link | Defect ID | Notes |
|---|---|---|---|---|---|---|---|---|---|
| [RUN-001] | [ORG-TC-XXX] | [module] | [build] | [browser/version] | [YYYY-MM-DD] | Not Run | [link/path] | [ID/N/A] | [observed facts only] |

## Coverage calculation

Calculate only after tests have actual terminal results.

- Executed = Pass + Fail. Report Blocked separately.
- Pass rate = Pass / (Pass + Fail) × 100. If no tests have Pass or Fail, report **N/A**, not 0%.
- Requirement coverage = requirements with at least one executed mapped test / confirmed in-scope requirements × 100.
- Never count Not Run or Blocked tests as passed.
- A defect count includes only defects reproduced and recorded with evidence.

## Evidence checklist

For every executed test, record:
1. Test case ID and requirement ID.
2. Environment/build and browser version.
3. Preconditions and synthetic test data (no real employee data).
4. Exact steps and expected result.
5. Actual observed result and status.
6. Screenshot/log path with secrets and personal data removed.
7. Defect ID for Fail, or blocker details for Blocked.

## Current verified baseline

As of this documentation update:
- Login page: visible login controls were observed.
- Authenticated dashboard and protected modules: not inspected.
- Verified live test executions: 0.
- Confirmed defects: 0.
- Manual, Selenium live-site and Playwright live-site suites: Not Run.

Update this baseline only when new evidence is collected. See [test execution log](TEST-EXECUTION-LOG.md), [requirements traceability matrix](TRACEABILITY-MATRIX.md) and [execution guide](EXECUTION-GUIDE.md).

# OrangeHRM Build 1 — Manual Testing Report

## Report information
| Field | Value |
|---|---|
| Project | QEdge OrangeHRM Build 1 training practice |
| Application URL | http://orangehrm.qedgetech.com/build1 |
| Test types | Functional, negative, validation, navigation, authorization and regression |
| Designed cases | 25 |
| Executed / Passed / Failed / Blocked | 0 / 0 / 0 / 0 |
| Overall result | NOT RUN |

**Important:** The URL returned a login-required response during unauthenticated inspection. The authenticated pages and actual module availability are not yet verified. Do not mark any case Pass or Fail without execution evidence.

## Objective
Validate the Build 1 HRMS workflows that are actually available to the authorized training role. Confirm authentication, session behavior, navigation, employee workflows and access control without using real personal data.

## Entry / exit criteria
**Entry:** URL is reachable in browser; approved training account is available; user role and permitted modules are confirmed; synthetic test data is prepared.

**Exit:** every in-scope case has an execution status; failures include reproducible steps and evidence; blocked cases have reasons; regression impact is summarized.

## Test cases
All cases start as **NOT RUN**. Module-specific cases are conditional on the module being present in Build 1 and accessible to the test role.

| ID | Module | Scenario | Expected result | Priority |
|---|---|---|---|---|
| ORH-B1-MAN-001 | Login | Open Build 1 URL | Login page loads without broken layout | High |
| ORH-B1-MAN-002 | Login | Submit empty form | Required validation; no authentication | High |
| ORH-B1-MAN-003 | Login | Submit incorrect password | Authentication rejected safely | High |
| ORH-B1-MAN-004 | Login | Submit unknown username | Authentication rejected | High |
| ORH-B1-MAN-005 | Login | Enter username only | Password validation shown | Medium |
| ORH-B1-MAN-006 | Login | Enter password only | Username validation shown | Medium |
| ORH-B1-MAN-007 | Login | Type password | Characters masked | Medium |
| ORH-B1-MAN-008 | Login | Sign in with authorized account | Correct landing page appears | Critical |
| ORH-B1-MAN-009 | Session | Log out | Session ends and login page appears | High |
| ORH-B1-MAN-010 | Session | Use browser Back after logout | Protected content remains inaccessible | High |
| ORH-B1-MAN-011 | Dashboard | Inspect landing page | Role-appropriate dashboard loads | High |
| ORH-B1-MAN-012 | Navigation | Open visible menu items | Correct pages open without unexpected errors | Medium |
| ORH-B1-MAN-013 | Authorization | Open a role-restricted module | Access is denied or menu is hidden | Critical |
| ORH-B1-MAN-014 | PIM | Open employee list, if available | List loads for permitted role | High |
| ORH-B1-MAN-015 | PIM | Search existing synthetic employee | Matching record appears | High |
| ORH-B1-MAN-016 | PIM | Search nonexistent employee | Clear no-result state appears | Medium |
| ORH-B1-MAN-017 | PIM | Submit required fields empty | Validation appears; no record created | High |
| ORH-B1-MAN-018 | PIM | Save valid synthetic employee, if authorized | Record saves and is searchable | High |
| ORH-B1-MAN-019 | PIM | Edit synthetic employee, if authorized | Changes persist after reopen | High |
| ORH-B1-MAN-020 | Leave | Open Leave module, if available | Page loads for permitted role | Medium |
| ORH-B1-MAN-021 | Leave | Submit form with required fields empty | Validation appears; request not submitted | High |
| ORH-B1-MAN-022 | Leave | Enter end date earlier than start date | Invalid date range rejected | High |
| ORH-B1-MAN-023 | Time | Open Time module, if available | Page loads for permitted role | Medium |
| ORH-B1-MAN-024 | Admin | Open user management as authorized admin | Only permitted actions are available | High |
| ORH-B1-MAN-025 | Admin | Open admin-only route as non-admin | Unauthorized access prevented | Critical |

## Execution record
| Case range | Actual result | Status | Evidence |
|---|---|---|---|
| ORH-B1-MAN-001 to 025 | Not executed | NOT RUN | Awaiting authenticated Build 1 inspection |

## Defect template
- Defect ID: ORH-B1-BUG-XXX
- Title:
- Build / URL / browser:
- Preconditions:
- Steps to reproduce:
- Expected result:
- Actual result:
- Severity / priority:
- Screenshot / video:
- Status: New / Open / Fixed / Retest / Closed

## Summary
25 manual test cases have been designed. No execution has been performed yet, so there are no confirmed passes, failures, defects or pass-rate calculations.

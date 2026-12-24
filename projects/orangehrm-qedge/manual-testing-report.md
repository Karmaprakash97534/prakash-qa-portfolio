# OrangeHRM Manual Testing Report

## 1. Report information

| Field | Value |
|---|---|
| Project | OrangeHRM — QEdge training practice |
| Application URL | http://orangehrm.qedgetech.com/symfony/web/index.php/auth/login |
| Test type | Manual functional, negative, validation, navigation and regression |
| Report status | Test design prepared; execution not yet performed |
| Designed cases | 25 |
| Executed / Passed / Failed / Blocked | 0 / 0 / 0 / 0 |
| Overall result | NOT RUN |

**Important:** Do not interpret a designed test case as an executed test. Fill Actual Result, Status and Evidence only after observing the application.

## 2. Objective

Validate important HRMS user journeys and input rules: authentication, dashboard navigation, employee information, leave/time workflows and role-based access where those modules are available in this legacy application.

## 3. Entry and exit criteria

**Entry:** application is reachable; approved test account and role are available; test environment and data are confirmed.

**Exit:** all in-scope cases have an execution status; failures have reproducible steps and evidence; blocked cases have reasons; regression impact is summarized.

## 4. Test cases

Status for every case: **NOT RUN**.

| ID | Module | Scenario / Steps | Expected result | Priority |
|---|---|---|---|---|
| ORH-MAN-001 | Login | Open login page | Login form loads without broken layout | High |
| ORH-MAN-002 | Login | Submit with both fields empty | Required-field validation is shown; no login | High |
| ORH-MAN-003 | Login | Enter valid username and wrong password | Login is rejected with a safe error message | High |
| ORH-MAN-004 | Login | Enter unknown username and password | Login is rejected; no protected page access | High |
| ORH-MAN-005 | Login | Enter username only and submit | Password validation is shown | High |
| ORH-MAN-006 | Login | Enter password only and submit | Username validation is shown | High |
| ORH-MAN-007 | Login | Type password in password field | Password characters are masked | Medium |
| ORH-MAN-008 | Login | Submit valid authorized credentials | User reaches the correct landing page | Critical |
| ORH-MAN-009 | Login | Use browser Back after logout | Protected page is not accessible without a valid session | High |
| ORH-MAN-010 | Session | Log out using application control | Session ends and login page is displayed | High |
| ORH-MAN-011 | Dashboard | Login and inspect dashboard widgets | Dashboard loads for the signed-in role | High |
| ORH-MAN-012 | Navigation | Open each visible menu item | Correct module opens; no unexpected error | Medium |
| ORH-MAN-013 | Authorization | Attempt a module not allowed for current role | Access is denied or menu is hidden according to role rules | Critical |
| ORH-MAN-014 | PIM | Open PIM / employee list if available | Employee list page loads for an authorized role | High |
| ORH-MAN-015 | PIM | Search using an existing employee identifier | Matching employee record is returned | High |
| ORH-MAN-016 | PIM | Search using a non-existing employee value | No-result state is shown clearly | Medium |
| ORH-MAN-017 | PIM | Submit employee form with required fields empty | Required-field validation appears; record is not created | High |
| ORH-MAN-018 | PIM | Enter valid permitted employee details in training data | Record is saved and can be found | High |
| ORH-MAN-019 | PIM | Edit an existing authorized training record | Updated values persist after save/reopen | High |
| ORH-MAN-020 | Leave | Open Leave module if available | Leave page loads for permitted role | Medium |
| ORH-MAN-021 | Leave | Submit leave form with missing required values | Validation appears and invalid request is not submitted | High |
| ORH-MAN-022 | Leave | Enter an end date earlier than start date | Invalid date range is rejected | High |
| ORH-MAN-023 | Time | Open Time module if available | Time page loads for permitted role | Medium |
| ORH-MAN-024 | Admin | Open user-management page with authorized admin role | User list and permitted actions are displayed | High |
| ORH-MAN-025 | Admin | Try admin-only URL with a non-admin account | Unauthorized access is prevented | Critical |

## 5. Execution record

| ID | Actual result | Status | Evidence / defect ID |
|---|---|---|---|
| ORH-MAN-001 to 025 | Not executed | NOT RUN | Pending live access |

For execution, replace the grouped row with one row per case and record the actual observed behavior.

## 6. Defect report template

- **Defect ID:** ORH-BUG-XXX
- **Title:**
- **Environment / browser:**
- **Preconditions:**
- **Steps to reproduce:**
- **Expected result:**
- **Actual result:**
- **Severity / priority:**
- **Screenshot / video:**
- **Status:** New / Open / Fixed / Retest / Closed

## 7. Summary

Manual test design contains 25 cases across authentication, session, dashboard, navigation, PIM, leave, time and authorization. Execution is pending. No pass rate, defect count or product-quality conclusion can be reported until the cases are run.

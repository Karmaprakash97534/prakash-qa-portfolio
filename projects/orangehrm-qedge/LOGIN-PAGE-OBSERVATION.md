# OrangeHRM QEdge Build 1 — Login Page Observation

## Observation metadata
| Field | Observation |
|---|---|
| Application | QEdge OrangeHRM Build 1 |
| Requested URL | http://orangehrm.qedgetech.com/build1 |
| Observed destination | https://orangehrm.qedgetech.com/build1/symfony/web/index.php/auth/login |
| Page title | OrangeHRM |
| Displayed application version | 4.10.1 |
| Observation date | 2026-12-25 |
| Authentication | Not completed |
| Dashboard inspection | Not available |
| Test execution | Not performed |

## Controls and labels visibly observed
- Username input
- Password input
- LOGIN button
- Forgot your password? link
- OrangeHRM 4.10.1 version text
- Footer copyright text
- Social links: LinkedIn, Facebook, Twitter and YouTube

This is a browser page observation only. It is not evidence that authentication, form validation, password masking, navigation destinations or any protected workflow works correctly.

## Login-focused test design

| ID | Scenario | Expected result | Current status |
|---|---|---|---|
| ORH-B1-LOGIN-001 | Navigate to the Build 1 URL | Login page is displayed | Observed page load; formal test not run |
| ORH-B1-LOGIN-002 | Verify page title | Title identifies OrangeHRM | Observed: OrangeHRM; formal test not run |
| ORH-B1-LOGIN-003 | Verify username control is visible | Username input is visible and usable | Visible only; interaction not tested |
| ORH-B1-LOGIN-004 | Verify password control is visible | Password input is visible and usable | Visible only; interaction not tested |
| ORH-B1-LOGIN-005 | Verify LOGIN control is visible | Login button is visible and enabled | Visible only; enabled state not tested |
| ORH-B1-LOGIN-006 | Submit empty form | Authentication is not granted and validation is clear | Not Run |
| ORH-B1-LOGIN-007 | Submit invalid credentials | Authentication is rejected with a safe message | Not Run |
| ORH-B1-LOGIN-008 | Verify password masking | Entered password is masked | Not Run |
| ORH-B1-LOGIN-009 | Activate password recovery link | Password recovery page opens or a clear response appears | Not Run |
| ORH-B1-LOGIN-010 | Keyboard navigation through login controls | Focus order is logical and controls are keyboard accessible | Not Run |

## Locator discovery — pending authenticated/DOM inspection

Do not assume legacy selectors such as `txtUsername`, `txtPassword` or `btnLogin` are correct for this Build 1 page.

Recommended locator preference after DOM inspection:
1. Accessible role and name (for example, textbox with accessible name "Username").
2. Associated label or stable `name` attribute.
3. Stable, unique `id` attribute.
4. CSS selector only when semantic locators are unavailable.

Record the verified locator, element type, uniqueness and evidence before updating Selenium or Playwright page objects. Never use brittle positional XPath unless there is no stable alternative.

## Remaining access requirement
An authorized user must complete sign-in in their own browser session and provide a sanitized dashboard screenshot for visible module discovery. Do not share passwords in chat. A screenshot can identify visible labels, but DOM inspection is still required to verify automation locators.

## Reporting integrity
- No successful login is claimed.
- No dashboard module is claimed as available.
- No test case is marked Pass or Fail from visibility alone.
- No defect has been filed because no failure has been reproduced.
- All unexecuted cases must remain Not Run.

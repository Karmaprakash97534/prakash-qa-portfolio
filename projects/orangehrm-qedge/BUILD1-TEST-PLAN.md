# QEdge OrangeHRM Build 1 — Module-wise QA Test Plan

**Application:** http://orangehrm.qedgetech.com/build1  
**Project purpose:** Training portfolio / QA practice  
**Current execution state:** NOT RUN

> Access check note: unauthenticated page inspection returned `login_required`. The authenticated screen, actual modules, role permissions and DOM selectors remain unverified. Execute only after authorized browser access.

## 1. Test strategy
- Smoke: page availability, login form, authorized login, logout.
- Functional: input validation, search, navigation and save/update flows where present.
- Negative: empty, malformed and invalid inputs; unauthorized access.
- Regression: rerun stable smoke and previously fixed defects after changes.
- UI: labels, alignment, required markers, error messages and responsive layout.
- Security basics: session logout, role-based access, direct URL authorization. No penetration testing or destructive probing.

## 2. Module coverage checklist
| Module / area | Coverage to verify | Preconditions |
|---|---|---|
| Authentication | Empty fields, invalid credentials, password masking, valid login | Login page reachable |
| Session | Logout, back-button behavior, session expiry | Authorized account |
| Dashboard | Widgets, page heading, role-based visibility | Successful login |
| Navigation | Menu links, breadcrumbs, broken routes | Modules visible |
| PIM / Employees | List, search, required fields, add/edit using synthetic data | PIM present and role permits |
| Leave | List, date validation, request workflow | Leave present and role permits |
| Time | Navigation, date/time input validation | Time present and role permits |
| Admin / Users | User list, role restrictions, required-field checks | Admin test role |
| Cross-browser | Chromium baseline; Firefox/WebKit if supported | Browser support confirmed |

## 3. Additional scenario ideas
| ID | Area | Test idea | Expected result |
|---|---|---|---|
| B1-UI-001 | UI | Verify labels are associated with inputs | Controls have understandable labels |
| B1-UI-002 | UI | Check keyboard Tab order | Focus follows logical order |
| B1-UI-003 | UI | Submit form using Enter key | Expected form action occurs once |
| B1-VAL-001 | Validation | Enter leading/trailing spaces in text input | Input is handled consistently |
| B1-VAL-002 | Validation | Enter maximum-length boundary values | Limit is enforced without UI break |
| B1-VAL-003 | Validation | Enter unsupported special characters | Safe validation; no crash |
| B1-SEC-001 | Session | Open protected page after logout | Access denied / redirected |
| B1-SEC-002 | Authorization | Try a restricted menu route as low-privilege user | Access blocked |
| B1-REG-001 | Regression | Repeat login smoke after application change | Existing login flow remains stable |
| B1-REG-002 | Regression | Repeat search after employee update | Updated synthetic record is searchable |

## 4. Defect severity guidance
- Critical: authentication bypass, cross-role access to protected data, application unavailable.
- High: core workflow cannot complete or data is saved incorrectly.
- Medium: validation/navigation issue with workaround.
- Low: cosmetic issue with no workflow impact.

## 5. Execution log template
| Case ID | Date | Build | Browser | Actual result | Status | Defect / evidence |
|---|---|---|---|---|---|---|
| Add one row per executed case | — | Build 1 | — | Pending | NOT RUN | — |

## 6. Rules for a credible portfolio
- Never invent pass/fail totals, screenshots or defects.
- Do not publish usernames, passwords, employee personal information or session data.
- Mark unavailable modules as Not Applicable only after checking the logged-in application.
- Keep screenshots and reports sanitized.
- Clearly distinguish test design from actual execution.

# OrangeHRM Build 1 — API Discovery & Execution Worksheet

**Status:** Preparation worksheet — no API calls have been executed.  
**Target:** Authorized QEdge OrangeHRM Build 1 training environment.

## 1. Before you start
- Get permission to inspect the training application's network traffic and use an authorized test account.
- Use a dedicated test account and synthetic records only.
- Do not copy passwords, cookies, authorization headers, session IDs, employee names, phone numbers, email addresses or other personal data into this repository.
- Do not test destructive actions, role bypass, load, fuzzing or account lockout behavior without explicit approval.

## 2. Discover real requests in the browser
1. Open the training site and sign in yourself.
2. Press F12 to open Developer Tools.
3. Select **Network**, then filter to **Fetch/XHR**.
4. Clear the request list, perform exactly one UI action, and inspect the new request.
5. Record only the method, host/path, status, content type, sanitized request field names, sanitized response field names and a short description.
6. Repeat for each in-scope feature. Confirm the request's purpose with the application owner or approved API documentation.
7. Do not export or commit a raw HAR file: it can contain live session secrets and personal data.

## 3. Sanitized endpoint discovery table

| Feature / UI action | Method | Verified path (no query secrets) | Status | Auth required? | Evidence ID |
|---|---|---|---|---|---|
| Login | TBD | TBD | Not observed | TBD | Pending |
| Dashboard load | TBD | TBD | Not observed | TBD | Pending |
| Employee search | TBD | TBD | Not observed | TBD | Pending |
| Employee detail | TBD | TBD | Not observed | TBD | Pending |
| Leave view | TBD | TBD | Not observed | TBD | Pending |
| Time view | TBD | TBD | Not observed | TBD | Pending |

Only fill a row after observing it in the authorized application. Do not infer routes from another OrangeHRM version.

## 4. Per-request contract worksheet

| Field | Record |
|---|---|
| Test ID | API-___ |
| UI action / business purpose | |
| Method and verified path | |
| Authentication / role needed | |
| Required request field names (values redacted) | |
| Response status observed | |
| Response schema / field names | |
| Expected behavior source | |
| Sanitized evidence reference | |
| Test result | Not Run |

## 5. Safe test cases after endpoint approval

| ID | Scenario | Safe approach | Expected outcome |
|---|---|---|---|
| API-D01 | Unauthenticated read | Use an approved read-only endpoint without a session | Access is denied without exposing data |
| API-D02 | Invalid session | Use an expired test session only if approved | Access is denied safely |
| API-D03 | Role restriction | Use separately approved test roles | Disallowed action is denied; no data changes |
| API-D04 | Missing required field | Use a non-destructive validation request | Clear validation error; no partial write |
| API-D05 | Invalid field format | Use synthetic values within approved test scope | Validation error; no unexpected write |
| API-D06 | Read consistency | Repeat an approved read request | Consistent schema and authorized data |
| API-D07 | Error response | Use a documented invalid resource identifier | Safe error; no stack trace or secrets |
| API-D08 | Sensitive data exposure | Review sanitized response fields | No credentials, tokens or unnecessary PII |

Do not run write/update/delete scenarios until the endpoint, test data, cleanup method and authorization have been approved.

## 6. Evidence naming and redaction
Suggested names: `API-D01-unauthenticated-read.png`, `API-D04-validation-response.txt`.

Before attaching evidence, verify:
- [ ] No password, cookie, token, API key or session identifier.
- [ ] No real employee or customer personal data.
- [ ] No private request body or response values.
- [ ] URL query parameters do not contain secrets.
- [ ] Evidence corresponds to the stated test ID and environment.

## 7. Execution summary

| Metric | Current value |
|---|---:|
| Verified endpoints | 0 |
| API tests executed | 0 |
| Passed | 0 |
| Failed | 0 |
| Blocked | 0 |

**Current conclusion:** API scope is documented for discovery only. No API pass rate or defect conclusion can be reported until authorized requests are observed and tests are executed with evidence.

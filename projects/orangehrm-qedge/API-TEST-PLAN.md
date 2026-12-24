# OrangeHRM Build 1 — API Test Plan (Discovery Template)

**Environment:** QEdge OrangeHRM Build 1  
**Base URL:** http://orangehrm.qedgetech.com/build1  
**Status:** PLANNED — NOT EXECUTED

## Important discovery note
No authenticated browser session, network trace, API specification, or authorized API credentials have been supplied/verified for this environment. Therefore this document does not invent endpoint paths, request bodies, tokens, or response codes. Identify the real API calls from the authorized application session or obtain an approved API specification before implementing requests.

## Objectives
- Identify API calls used by login, dashboard, employee, leave, time and administration screens where those modules exist.
- Validate authentication and authorization boundaries.
- Check request validation, response schema, error handling and data consistency.
- Check that sensitive values are not exposed in responses or logs.

## Discovery workflow
1. Sign in to the training application using an authorized test account in a local browser.
2. Open browser Developer Tools → Network → Fetch/XHR.
3. Perform one UI action at a time and record the request method, path, status, sanitized headers and response schema.
4. Remove cookies, bearer tokens, passwords, employee PII and other secrets before saving evidence.
5. Confirm endpoint purpose and expected behavior with the training/API documentation or application owner.
6. Add only verified endpoints to the test inventory below.

## API test inventory

| ID | Feature | Test idea | Expected validation | Status |
|---|---|---|---|---|
| API-001 | Authentication | Missing credentials | Safe validation response; no session created | Not Run |
| API-002 | Authentication | Invalid credentials | Authentication denied; no token/session leakage | Not Run |
| API-003 | Authentication | Valid authorized test credentials | Session established according to documented flow | Blocked: credentials/spec |
| API-004 | Session | Expired or invalid session | Protected operation denied safely | Not Run |
| API-005 | Authorization | User requests an operation outside assigned role | Access denied; no unauthorized data change | Not Run |
| API-006 | Validation | Required field omitted | Documented validation error; no partial write | Not Run |
| API-007 | Validation | Invalid field format/boundary | Documented validation error | Not Run |
| API-008 | Data integrity | Create then retrieve an authorized synthetic record | Persisted fields match accepted request | Blocked: endpoint discovery |
| API-009 | Data integrity | Update an authorized synthetic record | Only permitted fields change | Blocked: endpoint discovery |
| API-010 | Error handling | Unsupported method or unknown resource | Safe client error; no stack trace/secrets | Not Run |
| API-011 | Security | Sensitive data in response/logs | Secrets and unnecessary personal data absent | Not Run |
| API-012 | Reliability | Repeated safe read request | Consistent response within agreed service limits | Not Run |

## Endpoint inventory (fill only after observation)

| Feature | Method | Verified path | Auth required | Evidence reference |
|---|---|---|---|---|
| Login | TBD | TBD | TBD | Pending authorized discovery |
| Employee | TBD | TBD | TBD | Pending authorized discovery |
| Leave | TBD | TBD | TBD | Pending authorized discovery |
| Time | TBD | TBD | TBD | Pending authorized discovery |

## Evidence and execution rules
For every executed test record: test ID, date/time, environment, sanitized request, expected result, actual result, status, response time, evidence link and defect ID if applicable.

- Never commit passwords, cookies, bearer tokens, API keys or real employee records.
- Use synthetic training data and non-destructive test operations.
- Do not perform load, fuzzing, destructive or privilege-escalation tests without explicit written authorization.
- Mark a test Pass only when the observed result and evidence support the expected result.

## Exit criteria
- All in-scope verified endpoints mapped to requirements or UI workflows.
- Critical authentication/authorization checks executed with authorized accounts.
- No unresolved Critical/High defects for the agreed release scope.
- Execution log and sanitized evidence reviewed.

**Current result:** 0 API tests executed. This is a planning template, not an execution report.

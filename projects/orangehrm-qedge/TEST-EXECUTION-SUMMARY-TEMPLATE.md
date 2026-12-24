# OrangeHRM Build 1 — Test Execution Summary Template

> Copy this template for each test cycle. Complete it only from actual execution evidence. Do not report designed, discovered or CI setup checks as live application test results.

## 1. Run information

| Field | Value |
|---|---|
| Run ID | [RUN-YYYYMMDD-01] |
| Application / build | QEdge OrangeHRM Build 1 / [verified version] |
| Environment | [training / staging / other] |
| Test cycle | [smoke / functional / regression / retest] |
| Tester | [name or role] |
| Start / end time | [with timezone] |
| Browser and version | [actual browser/version] |
| OS | [actual OS/version] |
| Test data | Synthetic data only; describe dataset without secrets |

## 2. Scope

**In scope**
- [Confirmed modules and test case IDs]

**Out of scope**
- [Modules not available, not authorized, or not included]

**Entry criteria**
- [ ] Correct environment/build confirmed.
- [ ] Authorized test account and role available.
- [ ] Test data prepared and safe to use.
- [ ] Test cases reviewed.
- [ ] Browser and environment details recorded.

## 3. Execution results

| Metric | Count |
|---|---:|
| Planned test cases | [N] |
| Pass | [N] |
| Fail | [N] |
| Blocked | [N] |
| Not Run | [N] |
| Total | [N] |

**Pass rate:** [Pass / (Pass + Fail) × 100%; write N/A when no test has Pass or Fail.]

**Execution rate:** [(Pass + Fail) / Planned × 100%; state the denominator and report N/A if planned is zero.]

Do not count Blocked or Not Run as Pass. Reconcile totals with the execution ledger before publishing.

## 4. Results by module

| Module | Planned | Pass | Fail | Blocked | Not Run | Notes / evidence |
|---|---:|---:|---:|---:|---:|---|
| Login | | | | | | |
| Session / logout | | | | | | |
| Dashboard | | | | | | |
| PIM / Employee (if present) | | | | | | |
| Leave (if present) | | | | | | |
| Time (if present) | | | | | | |
| Admin / Users (if authorized) | | | | | | |

Remove or add rows based on modules actually confirmed in this build.

## 5. Defects

| Defect ID | Summary | Severity | Priority | Status | Reproduction / evidence |
|---|---|---|---|---|---|
| [BUG-001] | [Observed issue only] | [Critical/High/Medium/Low] | [P1/P2/P3/P4] | [Open/etc.] | [Link] |

If no defects were observed in an executed scope, say so and identify the exact scope. Do not state that the whole application has zero defects.

## 6. Blockers and risks

| Item | Impact | Owner / next action | Target |
|---|---|---|---|
| [Blocker or risk] | [Impact] | [Action] | [Date] |

## 7. Evidence index

| Test Case ID | Evidence file/link | Evidence type | Redaction checked |
|---|---|---|---|
| [ORG-TC-001] | [relative path or URL] | [screenshot/log/video] | [Yes/No] |

Suggested file naming:
`RUN-YYYYMMDD-01_ORG-TC-001_<short-description>_<browser>.<ext>`

Before attaching evidence, remove passwords, session cookies, access tokens, personal employee data and unrelated private information.

## 8. Exit decision

- [ ] All critical-scope tests have terminal results.
- [ ] Failed tests have reproducible steps and defect records.
- [ ] Blockers and untested areas are disclosed.
- [ ] Retests are linked to original defects.
- [ ] Evidence is stored and redacted.
- [ ] Results reconcile with the execution ledger.

**Recommendation:** [Ready / Not Ready / Ready with known risks]

**Reason:** [Evidence-based explanation. Do not mark Ready solely because the automation project compiles or test discovery succeeds.]

## 9. Sign-off

| Role | Name | Decision | Date |
|---|---|---|---|
| QA | [Name] | [Approved / Pending] | [Date] |
| Reviewer | [Name] | [Approved / Pending] | [Date] |

---
**Current project baseline:** This is a blank template. It contains no live execution results. The authenticated dashboard and protected modules remain unverified until accessed with authorized training credentials.

# Defect Severity & Priority Guide

This guide defines a consistent way to classify defects found during authorized testing of the QEdge OrangeHRM Build 1 training application.

> **Important:** The examples below are hypothetical classification examples, not defects observed in the live application. Create a defect only after reproducing an issue and collecting evidence.

## 1. Severity vs priority

- **Severity** describes the impact of the defect on the application or user.
- **Priority** describes how urgently the team should fix it.
- Severity is primarily based on technical/business impact; priority also considers release timing, workaround, frequency and stakeholder needs.

A high-severity issue is often urgent, but severity and priority are not interchangeable.

## 2. Severity levels

| Level | Name | Definition | Hypothetical example |
|---|---|---|---|
| S1 | Critical | Core application unavailable, major data loss/corruption, or a serious security exposure. No acceptable workaround. | Authorized users cannot access the application at all, or saved records are corrupted. |
| S2 | High | A major business function is unusable for a significant user group; workaround is absent or very difficult. | Employee records cannot be saved for any authorized HR user. |
| S3 | Medium | A feature is impaired, but the main workflow remains possible through a reasonable workaround. | A filter fails while users can still find the record through another supported route. |
| S4 | Low | Minor cosmetic, wording, alignment or non-blocking usability issue. | A label is slightly misaligned without affecting readability or operation. |

## 3. Priority levels

| Level | Name | Expected handling |
|---|---|---|
| P1 | Urgent | Immediate triage; consider release stop or hotfix. |
| P2 | High | Fix in the current release/sprint where feasible. |
| P3 | Normal | Schedule in the planned backlog. |
| P4 | Low | Fix when capacity permits or bundle with related polish. |

Priority must be agreed with the product owner / team. A tester should recommend a priority and explain the rationale.

## 4. Example severity-priority combinations

| Scenario (hypothetical) | Suggested severity | Suggested priority | Why |
|---|---|---|---|
| Login is unavailable to all intended users | S1 | P1 | Blocks the entire application workflow. |
| One important employee-save workflow fails for all HR users | S2 | P1/P2 | Major business function is blocked. |
| A report filter fails but a documented workaround exists | S3 | P2/P3 | Work continues with extra effort. |
| A minor alignment issue on a rarely used page | S4 | P4 | No functional impact. |
| A low-impact issue affects a high-visibility release demonstration | S4/S3 | P2/P3 | Business timing can raise urgency without changing technical severity. |

These combinations are examples only. Assess the actual impact, affected users, frequency, workaround and release context.

## 5. Defect report checklist

Every defect report should contain:

1. Unique defect ID and concise title.
2. Application URL, build/version, environment and browser.
3. Preconditions and test data (synthetic or masked).
4. Exact reproducible steps.
5. Expected result.
6. Actual result.
7. Reproducibility (for example, 3/3 attempts).
8. Severity and recommended priority, with rationale.
9. Screenshot, sanitized log or other relevant evidence.
10. Related test case / requirement ID.
11. Date observed and reporter.
12. Current status and retest result.

Never include passwords, session cookies, access tokens, personal employee information or other secrets in screenshots, logs or defect tickets.

## 6. Triage questions

Before assigning a classification, ask:

- Does it block login or a core business workflow?
- How many authorized users or roles are affected?
- Is data lost, exposed, duplicated or corrupted?
- Can the user complete the task using a safe workaround?
- Does it happen consistently or intermittently?
- Is a release, compliance or security deadline affected?

For suspected security exposure, follow the organization's private security reporting process. Do not publish exploit details or sensitive data in a public repository.

## 7. Worked example template

**Title:** [Page / feature] — [observable problem]

- Environment:
- Build/version:
- Preconditions:
- Steps to reproduce:
- Expected:
- Actual:
- Reproducibility:
- Severity: S1 / S2 / S3 / S4
- Recommended priority: P1 / P2 / P3 / P4
- Classification rationale:
- Evidence (sanitized):
- Related test case:
- Status: New / Triaged / In Progress / Fixed / Ready for Retest / Closed / Reopened

## 8. Classification and closure rules

- Do not infer a defect from an unverified expectation; confirm the requirement or label the behavior as needing clarification.
- Do not mark a defect Fixed based only on a developer statement. Retest the original steps on the target build.
- Close only when the expected behavior is confirmed and relevant regression checks pass.
- Reopen when the original issue still reproduces.
- Keep severity and priority history when triage changes them, with a reason.
- Distinguish product defects from environment, test-data, access and automation-script failures.

## 9. Portfolio execution status

This guide is a reusable project standard. It does not report any actual OrangeHRM defects. Add real defect records only after authorized execution, reproduction and evidence collection.

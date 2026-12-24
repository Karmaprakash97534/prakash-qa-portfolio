# OrangeHRM Build 1 — Selenium Automation Report

## Status
| Item | Value |
|---|---|
| Application | http://orangehrm.qedgetech.com/build1 |
| Stack | Java 17+, Selenium 4, TestNG, Maven |
| Planned cases | 12 |
| Executed / Passed / Failed | 0 / 0 / 0 |
| Result | NOT RUN |

The starter framework exists in `selenium-framework/`. The Build 1 page has not yet been inspected after authentication; selectors inherited from legacy OrangeHRM conventions must be verified.

## Automation candidates
| ID | Scenario | Expected result |
|---|---|---|
| ORH-B1-SEL-001 | Login page loads | Login controls visible |
| ORH-B1-SEL-002 | Empty submit | User remains unauthenticated |
| ORH-B1-SEL-003 | Invalid credentials | Login rejected |
| ORH-B1-SEL-004 | Username only | Required password validation |
| ORH-B1-SEL-005 | Password only | Required username validation |
| ORH-B1-SEL-006 | Valid authorized login | Correct landing page appears |
| ORH-B1-SEL-007 | Logout | Session ends |
| ORH-B1-SEL-008 | Dashboard navigation | Correct destination opens |
| ORH-B1-SEL-009 | PIM navigation | Page opens for authorized role, if present |
| ORH-B1-SEL-010 | Employee search | Synthetic test record is found |
| ORH-B1-SEL-011 | Leave navigation | Page opens for permitted role, if present |
| ORH-B1-SEL-012 | Restricted route | Unauthorized role is blocked |

## Evidence
Save TestNG/Surefire results, failure screenshots, stack traces, browser version and environment details. Use synthetic records only.

## Execution summary
No tests have been run. Do not report a pass rate or confirmed defects until execution is completed.

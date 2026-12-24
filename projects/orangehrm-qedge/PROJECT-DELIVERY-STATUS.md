# OrangeHRM Build 1 — Project Delivery Status

**Repository:** https://github.com/Karmaprakash97534/prakash-qa-portfolio  
**Project path:** `projects/orangehrm-qedge/`  
**Application:** http://orangehrm.qedgetech.com/build1  
**Training context:** QEdge Technologies, Ameerpet, Hyderabad

## Delivered

- Manual test design report and module-wise test strategy.
- Selenium Java + TestNG + Maven starter framework.
- Playwright JavaScript starter framework.
- API test strategy and endpoint discovery worksheet.
- Requirements traceability matrix, execution log, defect template, severity/priority guide and test data checklist.
- Locator discovery guide and interview walkthrough.
- GitHub Actions validation workflow with report/evidence artifact handling.
- README and portfolio showcase documentation.

## Latest CI evidence

[OrangeHRM QA Project Validation — run #39](https://github.com/Karmaprakash97534/prakash-qa-portfolio/actions/runs/51665952753) completed successfully on commit `ab2df7a8bfcc7fffbd3999846d7cf4e1d7e0a1e6`.

| CI job | Verified outcome |
|---|---|
| Selenium Maven build | Java setup and Maven compile/package succeeded; tests were skipped |
| Playwright install and discovery | Dependencies and Chromium installed; 3 tests discovered in 1 file; browser tests were not executed |

This is build and test-discovery evidence only. It is not evidence of live application test passes.

## Honest execution baseline

| Test suite | Planned/design entries | Live executions verified | Current status |
|---|---:|---:|---|
| Manual | 25 | 0 | Not Run |
| Selenium | 12 candidates | 0 | Not Run |
| Playwright | 12 candidates | 0 | Not Run |
| API | 12 scenarios | 0 | Discovery/planning only |

No live defects, pass rate or module coverage are claimed.

## Remaining gate for full live validation

1. Open the training application and sign in yourself with an authorized account.
2. Inspect the authenticated dashboard and note only modules available to that account.
3. Inspect the actual DOM and verify selectors before changing automation.
4. Execute manual cases and automation with synthetic data and non-destructive actions.
5. Save sanitized screenshots/reports and record actual Pass, Fail or Blocked results.
6. Update the execution log and reports from the evidence.

**Credential safety:** Do not share passwords in chat or commit them to GitHub. Since a training password was previously shared in chat, rotate it before further use. Enter any replacement only locally or through a secure secret store.

## Completion definition

The repository documentation and CI setup are delivered. The live testing phase is not complete until authorized authenticated access, verified selectors and actual execution evidence are available.

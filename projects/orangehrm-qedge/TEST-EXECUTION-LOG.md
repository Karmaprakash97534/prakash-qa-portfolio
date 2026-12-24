# OrangeHRM Build 1 — Test Execution Log

## Environment
- Application: http://orangehrm.qedgetech.com/build1
- Environment access: Login required (authenticated UI not yet inspected)
- Browser / version: Not recorded
- Test data: Use synthetic, authorized training data only
- Execution owner: Prakash Vishwakarma 
- Execution date: 24/10/2026

## Run summary

| Suite | Planned | Passed | Failed | Blocked | Not Run |
|---|---:|---:|---:|---:|---:|
| Manual | 25 | 0 | 0 | 0 | 25 |
| Selenium | 12 | 0 | 0 | 0 | 12 |
| Playwright | 12 | 0 | 0 | 0 | 12 |
| **Total planned entries** | **49** | **0** | **0** | **0** | **49** |

The counts above are a planning baseline copied from the current project reports. They are not a claim that 49 independent tests have been implemented or executed. Update this table only from actual run results.

## CI validation (2026-12-25)

GitHub Actions workflow: **OrangeHRM QA Project Validation**
- Workflow run: [Run #3](https://github.com/Karmaprakash97534/prakash-qa-portfolio/actions/runs/51655978880)
- Overall result: Success
- Selenium Maven build (compile/package): Success
- Playwright dependency installation, Chromium installation and test discovery: Success
- Playwright step explicitly discovers tests without executing them against Build 1.
- Selenium step compiles/packages the project without running live-site tests.

This CI result validates project setup and test discovery/build only. It does not change the live application test counts above; manual, Selenium live-site and Playwright live-site tests remain Not Run.

## Per-test execution record

| Test Case ID | Build | Date | Actual result | Status | Evidence | Defect ID |
|---|---|---|---|---|---|---|
| ORG-TC-001 | [build] | [date] | [observed behavior] | Not Run | [path/link] | [ID/N/A] |

Duplicate the row for each executed test. Allowed statuses: Pass, Fail, Blocked, Not Run.

## Release exit criteria
- [ ] All in-scope tests have an execution status.
- [ ] Critical and high-severity defects are fixed or formally accepted.
- [ ] Failed tests have linked defect records and reproducible evidence.
- [ ] Fixed defects have retest evidence.
- [ ] Relevant regression tests have been rerun.
- [ ] Test data contains no exposed secrets or real personal data.
- [ ] Final summary states environment, build, scope, limitations and residual risks.

## Browser access check (2026-12-25)

- The Build 1 URL redirected to the OrangeHRM 4.10.1 login page.
- The login page title and visible controls were observed: Username, Password, LOGIN and Forgot your password?.
- Authentication was not completed by the browser automation session because the supplied chat credentials were not available to its credential store. No dashboard or protected modules were inspected.
- No application data was changed and no test case was executed.

## Current limitation
The login page is reachable, but authenticated module inspection, Build 1 DOM/locator verification, Selenium live-site execution, Playwright live-site execution and manual test execution remain incomplete. Keep all test cases Not Run until actual execution evidence is captured.

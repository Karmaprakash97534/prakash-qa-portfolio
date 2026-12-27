# AI-Powered QA Live Test Lab

**Status: In Development**

A portfolio project exploring an AI-assisted quality assurance workflow. The goal is to help QA engineers organize test execution, analyze defects, review test trends, and export test reports.

## Planned technology stack

- Java and Spring Boot for REST APIs
- Ollama (local LLM) for AI-assisted test and defect analysis
- Spring Data JPA with MySQL for persistence
- React for the dashboard UI
- Maven for build and dependency management
- Selenium WebDriver with Java for browser regression automation (planned)

## Planned capabilities

- Test execution tracking (Pass / Fail / Blocked)
- Defect recording and lifecycle tracking
- AI-assisted defect summary and root-cause suggestions
- Test analytics based on persisted execution records
- PDF and Excel report exports
- Role-based access and deployment hardening

## Engineering and QA principles

- AI-generated findings are suggestions and require human review.
- Dashboard metrics must come from stored execution data, not hard-coded demo values.
- API validation, regression checks, and error handling are required before release.
- Secrets and database credentials must be provided through environment variables.

## Current status and limitations

This entry documents the project direction for the portfolio. The complete local project source has **not yet been uploaded to this repository**, and the features above should be treated as planned/in-progress until their implementation and tests are verified. Build status and live deployment are not yet confirmed.

## Next milestones

1. Verify the Spring Boot project compiles and its APIs work.
2. Commit the backend source and configuration templates (without secrets).
3. Integrate the React dashboard with the verified APIs.
4. Add automated API and browser regression tests.
5. Document setup instructions and verified test results.

# Pull Request Draft

## Summary

Implements the US-001 task-priority feature in a minimal Java 21 Spring Boot
task API and adds the Copilot Agentic SDLC assets used to clarify and deliver
the story. Priority changes are reviewable, validated, covered by migration and
API tests, and verified through Maven CI.

## Changes Made

- Added `requirements.md`, `architecture.md`, `design-review.md`,
  `impl-plan.md`, and `code-review.md` to capture the approved SDLC artifacts.
- Added `DEMO_GUIDE.md` and `DEMO_GUIDE.docx`, linked from `README.md`, for the
  live walkthrough and shareable Word handout.
- Added Copilot repository instructions, requirements and orchestration agents,
  stage prompts, and the requirements-intake skill.
- Added a Java 21 Spring Boot/Maven task API with create, list, get, update,
  delete, and priority filtering.
- Added H2/Flyway schema migrations; existing tasks receive `MEDIUM`.
- Added unit, API integration, and migration tests.
- Added GitHub Actions verification, Dependabot configuration, changelog, and
  PR template.

## Test Evidence

```text
mvn --batch-mode --no-transfer-progress clean verify
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

The local run used checksum-verified Temurin JDK 21.0.13.1. The
[GitHub Actions Verify run](https://github.com/yojana03/GithubCopilotCapstoneProject_TaskManagementSystem/actions/runs/52707573742)
also completed successfully for the PR head.

## Known Limitations

- The original Simple Task Management System source was not present; this
  workspace contains a minimal CRUD baseline based on the provided story.
- H2 is configured in memory for the capstone; this is not production
  persistence.
- The default system Java remains 17; JDK 21 was used from a temporary
  extraction for verification.
- Mockito prints a non-blocking dynamic-agent compatibility warning on JDK 21.

## Reviewer Checklist

- [ ] Requirements and acceptance criteria are satisfied.
- [ ] Security, input validation, and error handling were reviewed.
- [ ] Unit, integration, and migration tests passed.
- [ ] CI configuration and dependency update automation were reviewed.
- [ ] Known limitations are acceptable.

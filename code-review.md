# Code Review — US-001 Add Priority to Tasks

## Review scope

Reviewed the implementation against Approved `requirements.md` and the
architecture in `architecture.md`, including request binding, persistence,
migrations, error handling, tests, CI, and dependencies.

## Checklist

| Area | Result |
|---|---|
| Correctness | Create defaults to `MEDIUM`; updates preserve omitted priority; exact enum values are accepted; filtering and all task responses include priority. |
| Security | No credentials are used or logged. Request values are validated, H2 console is disabled, workflow permissions are read-only, and error responses do not expose stack traces. |
| Error handling | Invalid/malformed inputs return 400; missing tasks return 404; unexpected server errors are not converted into success responses. |
| Test coverage | 11 tests cover valid priorities, create default, invalid/null/lowercase values, update preservation, each filter value, all task responses, missing tasks, delete, and migration backfill. |
| Code clarity | Controller/service/repository/DTO responsibilities are separated and names reflect behavior. |
| DRY | A shared response mapper and common API error response avoid duplicated response mapping. |
| Dependency safety | Spring Boot 3.5.16 manages the main dependency set; GitHub Dependabot is configured for Maven and Actions. No dedicated CVE scanner was run, so this review does not claim the dependency graph is vulnerability-free. |

## Findings

- **Non-blocking toolchain warning:** Mockito dynamically attaches its test
  agent under JDK 21 and prints a future-compatibility warning. Tests pass; use
  Mockito's documented explicit-agent setup if a future JDK disallows dynamic
  attachment.
- The original Simple Task Management System source was not present. The CRUD
  baseline was created from the story's stated routes and example response;
  compatibility with an unseen application cannot be verified.
- No changelog existed, so an Unreleased entry is added for this implementation.
- The supplied remote is configured, but Git push was rejected because no
  valid local GitHub credential is available. PR creation cannot be completed
  until the user signs into GitHub through an approved local credential
  manager/CLI flow. No credential should be pasted into chat.

## Disposition

No blocking code findings remain within the approved scope. Verification
completed with `mvn --batch-mode --no-transfer-progress clean verify` on
JDK 21.0.13.1: **11 tests passed, 0 failures, 0 errors**.

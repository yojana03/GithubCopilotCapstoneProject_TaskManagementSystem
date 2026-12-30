# Design Review — US-001 Add Priority to Tasks

## Review scope

Reviewed the proposed product architecture in `architecture.md` against
Approved `requirements.md` before implementation.

## Findings

| Area | Finding | Disposition |
|---|---|---|
| Correctness | Create, update, and filter behaviors cover the confirmed priority rules, including omitted versus explicit-null semantics. | Accept subject to tests for create default, update preservation, and exact enum filtering. |
| Compatibility | The original app source is absent, so the existing request/response shape and CRUD conventions cannot be inspected. | The user approved using this workspace. Implement only a minimal baseline and call out any assumptions. |
| Persistence | Adding a non-null field without a migration could leave older rows invalid or null. | Use versioned Flyway migrations and test backfilling existing rows to `MEDIUM`. |
| Error handling | Invalid enum values must map to HTTP 400, while missing task IDs should not look like successful responses. | Add focused API error handling and tests for 400/404. |
| Input validation | Standard binding can blur omitted and explicit JSON null. | Separate create/update DTOs, reject explicit null, and verify exact behavior through HTTP-level tests. |
| Security | The story specifies local CRUD with no authentication requirement. | Do not invent authentication scope; avoid exposing stack traces or configuration in error bodies. |
| Tests | Unit tests alone would not prove HTTP binding or migration behavior. | Combine service tests with MVC/API and migration coverage. |
| Dependency safety | The story specifies Java 21/Spring Boot/H2; versions are not provided. | Use compatible maintained versions and inspect the dependency tree; avoid unnecessary dependencies. |
| Environment | Current host has JDK 17, while the story requires Java 21. | Block final build/test verification until JDK 21 is available; do not lower `java.version`. |

## Recommended decisions

1. Implement a small layered Spring Boot REST application in this workspace
   using Java 21, Maven, H2, and JPA.
2. Use Flyway to create the schema and backfill old rows to `MEDIUM`.
3. Keep task list ordering unchanged; add filtering only.
4. Include minimal CRUD endpoints because the original application source is
   not present, and keep non-priority behavior conventional and documented.
5. Require human approval of this architecture before code implementation.

## Review disposition

No blocking flaw was identified within the approved priority requirements. The
user approved the concrete architecture before implementation. Final
verification completed with a checksum-verified temporary JDK 21.0.13.1; the
default system Java remains 17.

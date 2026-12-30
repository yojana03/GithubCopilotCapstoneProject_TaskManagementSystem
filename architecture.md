# Architecture — US-001 Add Priority to Tasks

## Status

Product architecture was approved by the user before implementation. Since no
existing Java source was present, the implementation includes only the
minimum CRUD baseline needed to exercise the approved priority feature.

## Technology

- Java 21
- Spring Boot 3.x REST application
- Maven
- Spring Data JPA
- H2 database
- Flyway schema migrations
- JUnit 5, Mockito, and Spring MVC integration tests

The default machine Java is 17 and Maven is 3.9.9. A checksum-verified JDK
21.0.13.1 was temporarily extracted and used for clean verification; it was not
installed globally. Future local builds still require a JDK 21 toolchain.

## Components

| Component | Responsibility |
|---|---|
| `TaskController` | Expose task REST endpoints and validate priority query input. |
| Request DTOs | Validate create/update payloads; distinguish omitted priority from explicit JSON `null`. |
| `TaskService` | Apply create defaults, preserve priority when omitted from update, and coordinate filtering/CRUD behavior. |
| `TaskRepository` | Persist tasks and retrieve all tasks or tasks with a given priority. |
| `Task` entity | Store task ID, title, status, and priority. |
| `Priority` enum | Restrict values to `HIGH`, `MEDIUM`, and `LOW`. |
| Error handling | Return HTTP 400 for invalid priority and HTTP 404 for a missing task, using a consistent API error body. |
| Flyway migrations | Create the baseline task table and add/backfill priority for pre-existing rows. |
| Copilot SDLC scaffold | Keep the custom agents, prompts, instructions, and skill that guided this delivery. |

## REST API

| Method and path | Behavior |
|---|---|
| `POST /api/tasks` | Create a task. Omitted priority defaults to `MEDIUM`. |
| `GET /api/tasks` | Return all tasks; optional `priority` query filters exact uppercase enum values. |
| `GET /api/tasks/{id}` | Return one task or 404. |
| `PUT /api/tasks/{id}` | Update an existing task. Omitted priority preserves its stored value. |
| `DELETE /api/tasks/{id}` | Delete an existing task; use a conventional response for the minimal baseline. |

All responses containing a task include `id`, `title`, `status`, and `priority`.
Do not introduce priority sorting; leave existing ordering unchanged.

## Data flow

```text
HTTP request
    |
    v
TaskController -> request validation / exact priority parsing
    |
    v
TaskService -> defaults and update-preservation rules
    |
    v
TaskRepository -> H2 / JPA
    |
    v
TaskResponse (includes priority)
```

## Validation and persistence decisions

- Use exact enum names; lowercase, unknown values, explicit null, and an empty
  priority query value return HTTP 400.
- Use separate create and update request DTOs. On create, omitted priority
  becomes `MEDIUM`; on update, omitted priority means “leave unchanged”.
- Reject explicit JSON null rather than conflating it with omission.
- Use versioned Flyway migrations. The baseline migration creates task
  storage; a subsequent migration adds priority with a `MEDIUM` default and
  backfills any rows already present.
- Keep H2 configuration appropriate for a local capstone. Do not claim
  production database support.

## Test strategy

- Unit tests for service defaults, update preservation, filtering, and invalid
  values.
- Controller/API tests for the specified HTTP routes, 400/404 responses, JSON
  serialization, and exact enum handling.
- Persistence/migration test that verifies existing tasks receive `MEDIUM`.
- Run Maven tests and package/build checks with JDK 21.

## Risks and mitigations

| Risk | Mitigation |
|---|---|
| Java 21 is not installed in the current environment | Keep the project target at Java 21 and obtain a JDK 21 before final verification; do not lower the target silently. |
| JSON binding treats omitted and explicit-null values identically | Use request DTO binding that rejects explicit null while preserving omission semantics; add regression tests. |
| Existing task data is lost or left null | Use a versioned migration with a backfill/default and verify it against a pre-priority schema fixture. |
| A minimal replacement app drifts from the original application | Keep baseline CRUD minimal; document that the original source repository was unavailable. |
| Priority filtering changes existing list ordering | Filter without introducing a sort order. |

## Open implementation decisions

- Confirm this architecture before code changes.
- Confirm exact Spring Boot patch version and dependency versions during project
  setup, using supported compatible versions.
- The story does not define DELETE's response status or the existing status
  update contract; use a conventional minimal behavior for the new baseline
  and document it without changing the priority requirements.

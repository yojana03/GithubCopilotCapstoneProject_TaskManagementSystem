# Requirements — US-001 Add Priority to Tasks

## Status

**Approved by user.**

## Source and traceability

- Source: `Github Capstone Project-Story.docx`, section “New Feature to
  Implement”.
- Existing application described by the story: Simple Task Management System.
- Target technology stated in the story: Java 21, Spring Boot REST API, H2,
  Maven, JUnit 5, and Mockito.
- Clarifications confirmed by the user in this session are listed under
  “Confirmed decisions”.
- No Java source was present in the current workspace. The user approved
  building the application here; implementation will include a minimal CRUD
  baseline alongside the Copilot SDLC scaffold.

## User story

**US-001 — Add Priority to Tasks**

As a user, I want to assign a priority (`HIGH`, `MEDIUM`, `LOW`) to my tasks, so
that I can identify and work on important tasks first.

## Scope

Add a priority value to tasks, support priority in create/update/read
operations, and allow listing tasks filtered by priority. Preserve the
application's existing behavior except where this story explicitly changes it.

## Functional requirements

| ID | Requirement |
|---|---|
| FR-1 | A task has a priority with the allowed values `HIGH`, `MEDIUM`, and `LOW`. |
| FR-2 | A client may supply a valid priority when creating a task. If priority is omitted on create, the task defaults to `MEDIUM`. |
| FR-3 | A client may change an existing task's priority using the existing update endpoint. If priority is omitted from an update request, preserve that task's current priority. |
| FR-4 | Reject an explicitly null priority, lowercase value, or any value outside `HIGH`, `MEDIUM`, and `LOW` with HTTP 400 on create, update, and priority filtering. |
| FR-5 | `GET /api/tasks?priority=HIGH` returns tasks whose priority is `HIGH`. The filter accepts only the exact uppercase enum values. |
| FR-6 | A request to `GET /api/tasks` without a priority filter continues to return all tasks using existing ordering and behavior. |
| FR-7 | All task response representations, including create, get-all, get-by-ID, update, and filtered-list responses, include the task's priority. |
| FR-8 | Existing persisted tasks without a priority are treated as `MEDIUM` when the feature is introduced. |
| FR-9 | The feature retains the existing routes and task fields, including the existing `PENDING` status behavior, unless repository inspection shows a directly related compatibility requirement. |

## Non-functional requirements

- Follow the Java 21, Spring Boot, Maven, H2, JUnit 5, and Mockito stack stated
  in the story.
- Keep behavior deterministic and validation errors explicit.
- Preserve existing task data when adding priority; existing records must not
  become invalid or lose task fields.
- Add automated tests for normal and invalid priority inputs, defaults,
  updates, filtering, and response serialization.
- Do not introduce priority sorting; preserve the current task ordering.

## Acceptance criteria

1. Creating a task with `HIGH`, `MEDIUM`, or `LOW` succeeds and the response
   contains the submitted priority.
2. Creating a task without priority succeeds with `MEDIUM`.
3. Creating a task with an invalid, lowercase, or explicitly null priority
   returns HTTP 400.
4. Updating a task with a valid priority changes the value and returns it.
5. Updating a task without a priority field preserves its current priority.
6. Updating a task with an invalid, lowercase, or explicitly null priority
   returns HTTP 400.
7. `GET /api/tasks?priority=HIGH` returns only `HIGH` tasks; equivalent
   behavior applies to `MEDIUM` and `LOW`.
8. A missing, lowercase, null/empty, or otherwise invalid priority filter
   value returns HTTP 400. A request without the filter remains the existing
   get-all behavior.
9. All task endpoints that return task data include priority.
10. Existing tasks persisted before the change are assigned or exposed as
    `MEDIUM`.
11. Existing task ordering is unchanged.

## Confirmed decisions

- Update request omitting `priority`: preserve the current task priority.
- Accepted values are exact uppercase `HIGH`, `MEDIUM`, and `LOW`; lowercase,
  unknown values, and explicit `null` are invalid and return HTTP 400.
- Existing tasks without a stored value default/backfill to `MEDIUM`.
- Every task-returning endpoint includes `priority`.
- Filtering does not introduce priority sorting; preserve current ordering.

## Assumptions and open items

- As no Java source was present, implement only the minimal CRUD baseline
  described in the story to host and exercise US-001.
- The story's sample response shows `status: PENDING`; preserve this status
  field in the baseline. Do not expand status behavior beyond what is needed
  for the task API.
- The story does not define DELETE's response status or an error response
  schema; use conventional, consistent behavior and test it.
- The empty priority query value is invalid (HTTP 400), consistent with exact
  enum validation.
- The story specifies a filtered response array and does not request sorting or
  a different response envelope.

## Out of scope

- Sorting tasks by priority.
- Changing task identifiers or adding priorities beyond `HIGH`, `MEDIUM`, and
  `LOW`.
- Adding authentication, frontend UI, or a production database.

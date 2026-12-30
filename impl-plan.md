# Implementation Plan — Agentic SDLC Capstone / US-001

## Goal

Use the Copilot SDLC scaffold to build the task-priority feature in this
workspace alongside the task API.

## Dependency-ordered tasks

| ID | Priority | Task | Depends on | Completion criteria | Status |
|---|---|---|---|---|---|
| P1 | P0 | Ingest and clarify user story | — | Read the supplied Word story, ask/resolve ambiguities, and capture traceable requirements. | Done |
| P2 | P0 | Approve requirements | P1 | User explicitly approves `requirements.md`. | Done |
| P3 | P0 | Propose product architecture | P2 | Document components, endpoints, persistence, validation, and tests in `architecture.md`. | Done |
| P4 | P0 | Review and approve architecture | P3 | Record design findings and obtain human approval before product code. | Done — approved |
| P5 | P1 | Create Java 21 Maven application skeleton | P4 | Add Spring Boot build/configuration and minimal package structure in this workspace. | Done |
| P6 | P1 | Implement task CRUD baseline and priority feature | P5 | Implement task model, routes, defaults, update semantics, filtering, and errors. | Done |
| P7 | P1 | Add Flyway schema/backfill migrations | P5 | Create initial schema and migration that sets existing priority values to `MEDIUM`. | Done |
| P8 | P1 | Add focused tests | P6, P7 | Cover service behavior, HTTP 400/404, all task responses, filtering, and migration/backfill. | Done |
| P9 | P1 | Verify with JDK 21 | P8 | Run Maven tests and package; confirm no source/doc side effects outside scope. | Done — `mvn clean verify`; 11 tests passed on JDK 21.0.13.1 |
| P10 | P1 | Structured code review | P9 | Evaluate correctness, security, error handling, coverage, clarity, DRY, and dependencies; resolve findings. | Done — no blocking findings |
| P11 | P2 | Prepare PR content | P10 | Provide required sections, reviewer checklist, and changelog entry. | Done — see `PR_DESCRIPTION.md` |
| P12 | P2 | Commit approved work locally | P11 | Initialize Git in this workspace and commit the reviewed deliverables. | Done — `3585251` |
| P13 | P2 | Create remote PR | P12 | Push the feature branch and create a PR using the prepared description. | In progress — moving the already-published changes to a review branch with user authorization |

## Blockers and assumptions

- Product architecture was approved before implementation.
- This workspace is the target repository by user direction; no original Simple
  Task Management System source was present.
- The default host Java remains 17; JDK 21.0.13.1 was temporarily used for
  verification.
- To provide a meaningful PR against the initially empty repository, the user
  authorized a forward commit that temporarily empties `main`; the feature
  branch restores the reviewed application and scaffold for review.

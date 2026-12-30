# Agentic SDLC Capstone

This repository contains a **GitHub Copilot Agentic SDLC scaffold** and a
reference implementation for **US-001 Add Priority to Tasks**. The agents,
prompts, instructions, and skill guide the lifecycle; the Java task API is the
capstone's working example.

## Start with Step 1

1. Open this repository in VS Code with GitHub Copilot enabled.
2. Open Copilot Chat and select the `requirements-intake` custom agent, or run
   the `step-1-requirements` prompt from `.github/prompts/`.
3. Provide the actual user story as pasted text, an accessible workspace file,
   or a source reachable through an authorized integration.
4. Answer clarification questions. Review `requirements.md` and explicitly
   approve it before moving to architecture.

If Jira/Confluence is not connected or a Word file cannot be read, provide an
export or paste its relevant contents. Do not provide credentials in chat.

## Continue through the SDLC

Use the stage prompts in `.github/prompts/` for architecture, design review,
implementation planning, implementation, code review, verification, and PR
preparation. The orchestrator is in `.github/agents/`. Follow the approval
gates and keep all outputs grounded in the actual user story and target
repository.

For a timed walkthrough of the agents, prompts, API, tests, and PR, see the
[demo guide](./DEMO_GUIDE.md) or download the
[Word demo guide](./DEMO_GUIDE.docx).

The PR preparation prompt includes Summary, Changes Made, Test Evidence, Known
Limitations, and Reviewer Checklist. Creating or merging a PR still requires
an available Git remote/tool and user authorization.

## Current status

The supplied Word user story for **US-001 Add Priority to Tasks** has been read,
clarified, and approved. A product architecture proposal is in
`architecture.md` and was approved before implementation. The Java application
was built in this workspace because no existing application source was
supplied. `mvn clean verify` passed with JDK 21.0.13.1 (11 tests).

## Task API

The project implements a minimal Spring Boot task CRUD API for the approved
story. Tasks support priorities `HIGH`, `MEDIUM`, and `LOW`; omitted priority
on create defaults to `MEDIUM`, and updates that omit priority preserve the
stored value.

| Method | Path | Purpose |
|---|---|---|
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | List tasks; optionally filter with `?priority=HIGH` |
| GET | `/api/tasks/{id}` | Get a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

Priority values are exact uppercase enum values. Invalid values return HTTP
400. Task responses include `id`, `title`, `status`, and `priority`.

## Build and test

Requires JDK 21 and Maven:

```powershell
mvn test
mvn package
```

The H2 schema is managed by Flyway. The priority migration assigns `MEDIUM` to
existing rows. GitHub Actions runs `mvn verify` on pull requests, pushes to
`main`, and manual dispatch.

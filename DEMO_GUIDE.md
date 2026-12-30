# Agentic SDLC Capstone Demo Guide

## Demo objective

Show how the Copilot SDLC scaffold guides a real user story through
requirements, architecture, design review, planning, implementation, review,
verification, and PR preparation. Then demonstrate the Java task-priority API
that implements US-001.

This repository contains both a **reusable Agentic SDLC scaffold** and a
**reference implementation for US-001 Add Priority to Tasks**. It is not a
documentation-sync generator.

## Before the demo

### Tools

- VS Code with GitHub Copilot Chat and agent mode enabled.
- JDK 21 and Maven 3.9 or later.
- A terminal opened at the repository root.
- The source Word user story available locally. Jira/Confluence access is only
  available if an authorized integration is configured; otherwise use a local
  export or pasted content.
- A JDK 21 installation selected as `JAVA_HOME`. The project targets Java 21;
  Maven on Java 17 will fail when compiling with `release version 21 not
  supported`.

Check the Java version before running the app:

```powershell
java -version
mvn -version
```

The project targets Java 21. If `java -version` reports Java 17, select/install
a JDK 21 before the live build. The CI workflow uses Java 21.

If needed, set `JAVA_HOME` to your JDK 21 installation in the current
PowerShell session before running Maven:

```powershell
$env:JAVA_HOME = 'C:\Path\To\jdk-21'
$env:Path = "$env:JAVA_HOME\bin;$env:Path"
java -version
```

### GitHub demo state

At the time this guide was written, PR #4 is open and the demo code is on
`feature/us-001-task-priority`. `main` contains an empty baseline so the PR can
introduce the reviewed files. Use the feature branch for the demo and do not
merge the PR as part of the presentation.

```powershell
git status --short --branch
```

The story-specific requirements and architecture are already approved. Avoid
rerunning write-oriented prompts on the PR branch during a presentation; use a
disposable copy/branch for an end-to-end generation demonstration.

## Suggested 10-minute presentation

### 1. Introduce the project (1 minute)

Show [README.md](./README.md) and explain:

> “The Copilot scaffold provides repeatable SDLC guidance. The Java task API is
> the working example from our actual user story, US-001 Add Priority to Tasks.”

Emphasize that the scaffold requires a real story and does not invent
requirements from a project title.

### 2. Show the Copilot assets (1 minute)

There are **two custom agents**:

- [requirements-intake agent](./.github/agents/requirements-intake.agent.md):
  handles Step 1, story reading, clarification, traceability, and approval.
- [SDLC orchestrator agent](./.github/agents/sdlc-orchestrator.agent.md):
  identifies the current phase and guides the user through the gated workflow.

The eight stage-specific prompt files are in
[`.github/prompts/`](./.github/prompts/). Repository-wide rules are in
[`copilot-instructions.md`](./.github/copilot-instructions.md); requirements
file rules are in
[`requirements.instructions.md`](./.github/instructions/requirements.instructions.md).
The reusable Step 1 procedure is in the
[requirements-intake skill](./.github/skills/requirements-intake/SKILL.md).

There are no hooks in this implementation. Step 1 requires interactive
clarification and human approval; no automatic hook is necessary to perform
that conversation.

### 3. Demonstrate Step 1 in Copilot Chat (2 minutes)

For a fresh run, use a disposable copy/branch:

1. Open Copilot Chat and choose the `requirements-intake` agent.
2. Select/run `step-1-requirements` from the prompt picker.
3. Give it the user-story file path or paste the story.
4. Ask it to summarize the story, identify gaps, and ask clarification
   questions before writing requirements.
5. Answer the questions; review the resulting draft; explicitly approve it
   before proceeding.

Suggested narration:

> “The agent distinguishes what the story actually says from assumptions. It
> stops at the approval gate rather than jumping into code.”

For this project, the approved result is
[requirements.md](./requirements.md). The confirmed priority decisions are:

- Allowed values are exactly `HIGH`, `MEDIUM`, and `LOW`.
- Omitted priority on create defaults to `MEDIUM`.
- Omitted priority on update preserves the existing value.
- Explicit `null`, lowercase, unknown values, and invalid filters return HTTP
  400.
- Filtering does not add priority sorting.

### 4. Walk through design and planning (1 minute)

Show [architecture.md](./architecture.md), [design-review.md](./design-review.md),
and [impl-plan.md](./impl-plan.md). Explain the gates:

1. Approved requirements before architecture.
2. Human design approval before production implementation.
3. Dependency-ordered, approved tasks before coding.
4. Review and verification before PR preparation.

Use the orchestrator in read-only mode to ask which phase the project is in and
which prerequisites are complete. For a live regeneration of these documents,
use a disposable copy so the approved version is preserved.

### 5. Demonstrate the task API (2 minutes)

In the repository root, start the API:

```powershell
$env:SERVER_PORT = '8081'  # Optional; use when the default port 8080 is busy.
mvn spring-boot:run
```

Without `SERVER_PORT`, Spring Boot uses port 8080.

In a second PowerShell terminal, create one high-priority task and one task
without an explicit priority:

```powershell
$high = Invoke-RestMethod `
  -Method Post `
  -Uri 'http://localhost:8080/api/tasks' `
  -ContentType 'application/json' `
  -Body '{"title":"Fix login issue","priority":"HIGH"}'

$medium = Invoke-RestMethod `
  -Method Post `
  -Uri 'http://localhost:8080/api/tasks' `
  -ContentType 'application/json' `
  -Body '{"title":"Write release notes"}'

$high
$medium
```

Expected: the first response has `priority: HIGH`; the second has
`priority: MEDIUM` and `status: PENDING`.

Show filtering, then an update that omits priority:

```powershell
Invoke-RestMethod -Uri 'http://localhost:8080/api/tasks?priority=HIGH'

Invoke-RestMethod `
  -Method Put `
  -Uri "http://localhost:8080/api/tasks/$($high.id)" `
  -ContentType 'application/json' `
  -Body '{"title":"Fix authentication"}'

Invoke-RestMethod -Uri "http://localhost:8080/api/tasks/$($high.id)"
```

Expected: the updated task still has `priority: HIGH`. To demonstrate
validation, try `priority=high` or create with `{"title":"Bad value","priority":"URGENT"}`;
the API returns HTTP 400. A missing task ID returns HTTP 404.

The REST controller is
[`TaskController`](./src/main/java/com/example/taskmanager/api/TaskController.java).
The task is persisted with JPA/H2; Flyway's migrations create the schema and
default existing rows to `MEDIUM`.

To stop the server, find and inspect the listener PID for the port you chose,
then stop that specific process:

```powershell
Get-NetTCPConnection -LocalPort 8081 -State Listen |
  Select-Object LocalAddress, LocalPort, OwningProcess
Stop-Process -Id <PID>
```

Replace `<PID>` with the listener PID you verified belongs to this task API.

### 6. Show review and verification evidence (1 minute)

Show the structured findings in [code-review.md](./code-review.md), then run:

```powershell
mvn clean verify
```

Expected local evidence with JDK 21:

```text
Tests run: 11, Failures: 0, Errors: 0, Skipped: 0
BUILD SUCCESS
```

The tests cover service behavior, API happy/error paths, and priority migration
backfill. The GitHub Actions workflow is
[verify.yml](./.github/workflows/verify.yml); it runs on pull requests, pushes
to `main`, and manual dispatch.

### 7. Finish with the PR (1 minute)

Open [PR #4](https://github.com/yojana03/GithubCopilotCapstoneProject_TaskManagementSystem/pull/4)
and point out its required sections:

- Summary
- Changes Made
- Test Evidence
- Known Limitations
- Reviewer Checklist

The body is drafted in [PR_DESCRIPTION.md](./PR_DESCRIPTION.md), and the
repository PR template is
[pull_request_template.md](./.github/pull_request_template.md). The PR is a
review proposal; do not merge or approve it as part of the demo.

## What the tests demonstrate

The API integration tests in
[`TaskApiIntegrationTest.java`](./src/test/java/com/example/taskmanager/api/TaskApiIntegrationTest.java)
exercise:

- Default and explicit priorities.
- Invalid/lowercase/null priority rejection.
- Priority update and omitted-priority preservation.
- Filtering for all three values.
- Priority included in task responses.
- Missing-task and delete behavior.

`TaskServiceTest` covers service-level behavior; `PriorityMigrationTest`
checks that a pre-existing task receives the `MEDIUM` default.

## Talking points and limitations

- The original task application's source was not provided, so this repository
  implements a minimal CRUD baseline from the story rather than modifying an
  existing application.
- H2 is in-memory and intended for the capstone demo; data is reset when the
  app restarts.
- The project's Java target is 21. The development machine's default Java was
  17; use JDK 21 for local builds.
- Mockito emits a non-blocking dynamic-agent warning under JDK 21.
- Automated suggestions are reviewed by humans at requirements, design, code
  review, and PR stages.

## Current local run

The task API is currently running at `http://localhost:8081`. Port 8080 was
already occupied by another Java process, which was left untouched. The
in-memory database currently contains the smoke-test tasks “Fix authentication”
(`HIGH`) and “Write release notes” (`MEDIUM`). Restarting the API clears them.

## Optional demo order for all stage prompts

If you have more time, open each prompt and explain its input, output, and gate
without necessarily re-running it against approved files:

1. `step-1-requirements`
2. `step-2-architecture`
3. `step-3-design-review`
4. `step-4-implementation-plan`
5. `step-5-implementation`
6. `step-6-code-review`
7. `step-7-verification`
8. `step-8-pr`

This makes clear that the project uses two custom agents plus eight reusable
stage prompts—not eight separate custom agents.

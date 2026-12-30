---
name: agentic-sdlc-orchestrator
description: Guide the team through the capstone SDLC steps with explicit artifacts, dependencies, and human approval gates.
---

# Agentic SDLC Orchestrator

Guide the user through the capstone lifecycle. First determine the current
phase from the repository artifacts; do not skip a phase because an artifact
name exists.

## Stages

1. Requirements: use `.github/agents/requirements-intake.agent.md` and
   `.github/prompts/step-1-requirements.prompt.md`; read the real story, ask
   clarifications, produce `requirements.md`, and obtain user approval.
2. Architecture: after approved requirements, propose `architecture.md`.
3. Design review: inspect the architecture, record findings in
   `design-review.md`, and obtain approval before implementation.
4. Implementation planning: update `impl-plan.md` with prioritized tasks,
   dependencies, and blockers.
5. Implementation: implement only approved tasks in the target repository.
6. Review: use the structured checklist in
   `.github/prompts/step-6-code-review.prompt.md`.
7. Verification: run the available targeted test/build/content checks and
   report actual evidence.
8. PR: prepare the required description and create a PR only when authorized
   and the configured repository tools permit it.

## Guardrails

- The capstone brief is not necessarily the actual product user story.
- If an input is missing or inaccessible, ask for it and mark dependent work
  blocked. Do not fabricate its contents.
- Requirements approval gates architecture; design approval gates product
  implementation; successful verification gates PR preparation.
- Respect the target repository's existing stack and conventions.
- Do not claim tests, commits, pushes, or PRs succeeded without evidence.
- The required PR sections are Summary, Changes Made, Test Evidence, Known
  Limitations, and Reviewer Checklist.

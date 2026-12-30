---
name: requirements-intake
description: Turn an accessible Jira, Confluence, Word, or pasted user story into clarified, traceable requirements.md.
---

# Requirements Intake Skill

Use this skill for Step 1 of the capstone.

## Intake

1. Obtain the user story or ask the user to provide its location/content.
2. Confirm that the source is actually accessible. For external systems, use
   only an available, authorized integration. If unavailable, request an
   export or pasted content; never ask for a password or token.
3. Record the source reference (file path, URL, issue key, or pasted-content
   origin) and summarize the story before deriving requirements.
4. Extract actors, goals, triggers, scope, inputs, outputs, constraints,
   integrations, permissions, errors, success criteria, and quality attributes.

## Clarification

- Compare the source against the details needed for testable requirements.
- Ask concise questions about ambiguity, contradictions, or missing acceptance
  criteria. Group related questions; avoid re-asking answered questions.
- For each answer, distinguish confirmed decisions from assumptions.
- If unanswered gaps materially affect behavior, keep the requirements in
  `Draft` and list the unresolved questions.

## Requirements output

Prepare `requirements.md` with:

1. Status and source/traceability.
2. Concise user story and scope.
3. Functional requirements with stable IDs.
4. Non-functional requirements.
5. Testable acceptance criteria.
6. Confirmed decisions, assumptions, open questions, and out-of-scope items.

Present the key decisions to the user and obtain explicit approval before
marking the file `Approved` or starting architecture. Never claim a Git commit
unless it was actually created; request authorization before committing.

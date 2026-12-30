# Agentic SDLC repository instructions

This repository contains a Copilot-guided SDLC scaffold and the working
example for **US-001 Add Priority to Tasks**. The scaffold's agents, prompts,
instructions, and skills are reusable; keep product work grounded in the
current approved `requirements.md`.

## Lifecycle gates

1. Read the actual user story before finalizing requirements. If it is not
   accessible, ask the user to provide the file, an export, or pasted content.
2. Ask clarifying questions and distinguish confirmed facts, assumptions, and
   open questions in `requirements.md`. Obtain human approval before Step 2.
3. Base architecture on approved requirements. Complete a design review and
   obtain human approval before production implementation.
4. Keep implementation tasks dependency-ordered. Implement only approved scope.
5. Run relevant checks and report exact evidence. Review before proposing a PR.
6. Never claim a file was read, test was run, commit was made, or PR was created
   unless that actually happened. Do not commit, push, merge, or approve without
   authorization and available repository capability.

## Safety and output

- Use only configured and authorized integrations for Jira/Confluence. Never
  request or expose credentials in a prompt or document.
- Do not send repository or user-story content to an unapproved third party.
- Surface missing inputs, tool failures, and blockers explicitly.
- Keep generated files focused; do not invent requirements or change unrelated
  files.
- The capstone's required PR description contains Summary, Changes Made, Test
  Evidence, Known Limitations, and Reviewer Checklist.

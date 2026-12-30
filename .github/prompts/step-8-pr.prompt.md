---
mode: agent
description: Prepare the required PR description and create a PR only when authorized and supported.
---

Confirm implementation review and verification are complete. Prepare a PR
description with all sections below:

## Summary
2–3 sentences describing what was built and why.

## Changes Made
Bulleted list of each added/modified file and reason.

## Test Evidence
Actual test command/output or CI link; never fabricate evidence.

## Known Limitations
Include anything marked Not Found, unresolved, or out of scope.

## Reviewer Checklist
- [ ] Requirements and acceptance criteria are satisfied.
- [ ] Security, error handling, and tests were reviewed.
- [ ] Documentation output matches the approved source and requirements.
- [ ] CI/test evidence was checked.
- [ ] Known limitations are acceptable.

Include a changelog entry if the repository uses one. Do not create a PR,
push, or merge unless the user authorizes the operation and the repository
remote/tooling is available; otherwise provide the prepared description and
state the blocker.

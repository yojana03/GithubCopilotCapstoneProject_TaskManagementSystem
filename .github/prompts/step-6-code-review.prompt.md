---
mode: agent
description: Review the implementation against requirements and the capstone checklist.
---

Review the current changes against Approved `requirements.md` and
`architecture.md`. Report findings first, with severity, file/line evidence,
and concrete impact. Evaluate:

- Correctness against requirements.
- Security and privacy; secrets excluded and user input validated.
- Error handling for API failures, missing files, and empty repositories.
- Happy-path and Not Found/missing-field test coverage.
- Code clarity and self-explanatory names.
- Duplicated logic that should be shared.
- Dependency safety and known-vulnerable versions, using available evidence.

Do not silently edit code during review. If no findings are identified, state
the review scope and remaining limitations.

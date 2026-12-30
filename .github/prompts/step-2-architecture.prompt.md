---
mode: agent
description: Propose a high-level architecture grounded in approved requirements.md.
---

Read `requirements.md` and confirm it is explicitly marked Approved. If not,
stop and ask for approval or the missing source information.

Propose the smallest architecture that satisfies the requirements. Describe
components and responsibilities, technology choices grounded in the target
repository, data flow, security/privacy boundaries, error handling, and key
risks. Record it in `architecture.md`, clearly label assumptions, and present
the recommendation for human review. Do not implement production code.

---
mode: agent
description: Run Step 1 by reading the supplied user story, asking clarifying questions, and preparing requirements.md for approval.
---

Run Step 1 of the Agentic SDLC using the `requirements-intake` agent and skill.

Story source (file path, issue key/URL, or pasted-content reference):
${input:story_source}

Instructions:

1. Verify the source is accessible and read it. If not, explain the limitation
   and ask me to provide an export or paste the story.
2. Summarize the source and identify gaps, ambiguity, conflicts, and missing
   acceptance criteria.
3. Ask me focused clarification questions before finalizing requirements.
4. Draft/update `requirements.md` with traceable, testable functional and
   non-functional requirements, acceptance criteria, assumptions, open
   questions, and out-of-scope items.
5. Present the decisions for my approval. Do not mark requirements approved or
   proceed to architecture without my explicit approval.
6. Do not invent inaccessible source content, request credentials, or commit
   without authorization.

# AI Context for Codex / LLM continuation

## Project intent
The user wants to compare multiple implementation technologies for a **generic metrics service**.
This project intentionally moved away from the original domain-specific logging service and now uses the more general domain **metriken**.

## Current state
- This archive contains a **staging mono-structure** that is meant to be split into multiple Git repositories later.
- The user already has an existing Quarkus service and plans to place it into `server/quarkus`.
- The central contract is `openapi/metriken.yaml`.
- Several client and server targets are prepared via generator scripts.
- The benchmark area is intended for contract tests, load tests and comparison reports.

## Important assumptions
- Repository separation is desired.
- The generated structure should remain easy to understand for both humans and coding agents.
- The OpenAPI file is a starting point, not an immutable final domain model.
- CI templates are intentionally generic and need light adaptation once real code is inserted.

## Primary design decision
Use one shared OpenAPI specification as the single source of truth.
All server and client implementations should derive from or align with this contract.

## What a coding agent should do first
1. Read `project-manifest.json`
2. Read `CODEX_HANDOVER.md`
3. Read `TODO_BY_REPO.md`
4. Inspect `openapi/metriken.yaml`
5. Inspect `scripts/split-to-repos.sh`
6. If Quarkus code is present, align API implementation to the current OpenAPI
7. Then decide whether to:
   - refine the OpenAPI
   - generate code
   - wire up CI
   - or prepare benchmark execution

## Non-goals right now
- No final production-grade domain model yet
- No polished UI yet
- No final benchmark numbers yet
- No forced choice of Ktor framework libraries, React UI stack or RN navigation approach

## Guardrails
- Keep file paths stable unless there is a strong reason to change them.
- Prefer explicit scripts over implicit conventions.
- Keep generated code separate from handwritten code when possible.
- Do not silently rename top-level folders because the user intends to continue with external tools.

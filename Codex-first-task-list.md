# Codex First Task List

This file is intentionally concrete. A coding agent should be able to pick up the project and begin with small, useful, low-risk steps.

## Recommended execution order

### Task 1: Inspect the contract and handover files
Read:
1. `AI_CONTEXT.md`
2. `CODEX_HANDOVER.md`
3. `TODO_BY_REPO.md`
4. `project-manifest.json`
5. `openapi/metriken.yaml`

Deliverable:
- brief written summary of project state
- list of open assumptions
- suggestion for the next smallest useful code change

### Task 2: Prepare the Quarkus reference service
Precondition:
- the user has copied the existing Quarkus code into `server/quarkus`

Actions:
- inspect REST resources
- inspect DTOs / entities / mappers
- compare actual endpoints to `openapi/metriken.yaml`
- identify mismatches in:
  - paths
  - HTTP methods
  - request payloads
  - response payloads
  - status codes

Deliverable:
- one gap analysis file, for example `server/quarkus/docs/openapi-gap-analysis.md`

### Task 3: Make the Quarkus API contract-compatible
Actions:
- adjust resource methods
- add or adapt DTOs
- separate entities from API DTOs if not already done
- ensure health endpoint exists
- ensure canonical demo flow is supported

Deliverable:
- Quarkus service builds
- endpoints match the contract closely enough for smoke tests

### Task 4: Add a minimal smoke test
Actions:
- create a very small integration or HTTP smoke test for:
  - GET `/health`
  - GET `/metrics`
- add startup instructions if missing

Deliverable:
- one passing smoke test
- one README section describing local startup

### Task 5: Generate one client and one alternative server
Recommended order:
1. `client/react`
2. `server/go`

Why:
- React is fast to validate against a JSON API
- Go gives a strong contrast to Quarkus for the comparison

Deliverable:
- generated client/server code checked in, or at least produced locally and documented

## Open assumptions to resolve early
- persistence strategy for Ktor and Go
- whether IDs are generated server-side only
- whether pagination is required
- whether authentication is in scope
- whether metric uniqueness is based on `metricKey`
- how validation errors should be modeled

## Good first ADR candidates
- error model
- persistence choice per server
- generated code placement
- repo split timing

# Codex Handover

## What this package is
A machine-readable and human-readable project starter for a technology comparison around a generic metrics service.

## Top-level intent
Create comparable implementations and clients around a shared metrics API:
- Angular client
- React client
- React Native client
- Kotlin Multiplatform client
- Ktor server reimplementation
- Go server reimplementation
- existing Quarkus server as reference implementation
- benchmark/comparison repository

## Expected next concrete moves
1. Copy the existing Quarkus implementation into `server/quarkus`.
2. Review whether Quarkus resources and DTOs match `openapi/metriken.yaml`.
3. Decide if the OpenAPI should stay generic or be enriched with paging, filtering, auth and validation error schemas.
4. Run the relevant generator scripts once the contract is accepted.
5. Split the project into separate repositories or keep this staging area temporarily until first generation succeeds.

## Expected agent behavior
- Preserve the shared contract-first approach.
- Make small, reviewable changes.
- Keep architecture notes synchronized with actual code changes.
- Prefer adding TODO markers and ADRs over making undocumented structural changes.

## Strong recommendations
- Add contract tests early.
- Add seed/demo data so UI work is not blocked by backend incompleteness.
- Add one canonical demo scenario:
  - create metric
  - list metrics
  - add datapoints
  - query datapoints by time range
  - delete metric

## Repo split model
See `TODO_BY_REPO.md` and `project-manifest.json`.

## If only limited time is available
Start with:
1. Quarkus alignment
2. Go server skeleton
3. React client
4. k6 smoke test

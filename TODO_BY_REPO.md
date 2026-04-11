# TODO by Repo

## openapi
- Review `openapi/metriken.yaml`
- Decide on error model
- Decide on pagination strategy
- Decide on auth requirements
- Tag the contract version once stable

## server/quarkus
- Copy existing code here
- Align REST paths, DTOs and status codes with OpenAPI
- Add integration tests
- Add Dockerfile if missing
- Add startup instructions to README

## server/ktor
- Generate server stub
- Decide persistence stack
- Implement metric CRUD
- Implement datapoint CRUD/listing
- Add contract and smoke tests

## server/go
- Generate or handcraft server structure
- Decide router and DB access approach
- Implement metric CRUD
- Implement datapoint CRUD/listing
- Add tests and Dockerfile

## client/angular
- Generate Angular client
- Build minimal pages for metrics list, details and datapoints
- Add environment configuration
- Add smoke test

## client/react
- Generate TypeScript client
- Build minimal UI for canonical demo flow
- Keep generated API code separate from components
- Add simple state management only after first working version

## client/react-native
- Generate TypeScript client
- Build demo screen set
- Verify networking and emulator/device config
- Keep UI minimal until API stabilizes

## client/kmp
- Generate KMP client
- Choose UI delivery target(s)
- Verify shared networking layer
- Build minimal demo flow

## benchmark
- Prepare Docker Compose orchestration
- Add Newman or equivalent contract checks
- Add k6 smoke and load scenarios
- Add report generation into AsciiDoc or Markdown

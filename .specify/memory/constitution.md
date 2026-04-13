<!--
Sync Impact Report

Version change: none -> 0.1.0

Modified principles:
- Service Independence (new)
- No Parent Project (new)
- Output Layout & Service Structure (new)
- Loose Coupling & Database per Service (new)
- API Gateway & Service Discovery (new)
- Synchronous Communication & Fail-Fast (new)
- Clean Code Structure, DTOs, and Testing Standards (new)

Added sections:
- Architecture Constraints & Technology Stack
- Development Workflow & Quality Gates

Templates requiring updates:
- .specify/templates/plan-template.md: ✅ contains a "Constitution Check" gate — align project-level gates with microservices constraints
- .specify/templates/spec-template.md: ✅ aligns with feature-level requirements; ensure service boundaries explicit when using this constitution
- .specify/templates/tasks-template.md: ⚠ pending — ensure task groups include per-service integration and H2-based integration tests

Follow-up TODOs:
- Confirm ratification stakeholder list (TODO(RATIFICATION_STAKEHOLDERS))
- Validate plan-template gate automation uses these exact principle names (manual check)
-->

# Agent Management Lifecycle System (Microservices) Constitution

## Core Principles

### Service Independence (NON-NEGOTIABLE)
Each bounded service MUST be implemented as a fully independent Spring Boot project. "Independent" means the service has its own `pom.xml`, `src/`, and `application.yml`, runs as a stand-alone process, and can be built and started independently of other services. This is testable by verifying each service can be built and launched without requiring repository-level multi-module tooling or a parent POM.

### No Parent Project (NON-NEGOTIABLE)
The repository MUST NOT rely on a parent Maven project or `<modules>` multi-module structure for service composition. Build and lifecycle scripts MUST operate per-service. This enforces independent versioning, CI pipelines, and deployments.

### Canonical Output Layout & Service Structure
The repository layout for the system MUST produce the following deliverables (per-service directories): `agent-service/`, `publish-service/`, `subscription-service/`, `api-gateway/`, and `eureka-server/`. Each service directory is a complete Spring Boot project that follows the controller → service → repository → entity package structure.

### Service-Per-Domain (Domaindriven)
Each service MUST own a single domain responsibility (Agent, Publish, Subscription). Cross-cutting coordination MUST be achieved via REST APIs and explicit ID references only. This is validated by reviewing service responsibilities and ensuring no duplicated domain entities across services.

### Loose Coupling (MUST)
All inter-service communication MUST be via REST APIs (OpenFeign or RestTemplate). No direct database access, shared libraries containing domain entities, or shared schema artifacts that imply runtime coupling are allowed. Only identifiers (IDs) may be passed between services.

### Database per Service (MUST)
Each service MUST use its own database instance (H2 for development). No shared database schema between services is permitted. Migration and schema management are the responsibility of the owning service.

### API Gateway & Service Discovery (MUST)
All external client traffic MUST route through a single API gateway (`api-gateway/`). Service discovery MUST be provided by a Eureka server (`eureka-server/`) and used by the gateway and inter-service clients where appropriate.

### Synchronous Communication (PREFERRED)
Synchronous calls between services MUST use OpenFeign or RestTemplate. Designs that require asynchronous messaging are allowed later, but the architecture MUST be prepared to plug in Kafka without redesigning service contracts.

### Fail-Fast (MUST)
Services MUST detect unavailable dependencies and return clear error responses. Client-side timeouts and circuit-breaker style fallbacks (or equivalent) MUST be configured so failures surface early and do not silently stall requests.

### Clean Code Structure (MUST)
Code MUST follow the `controller -> service -> repository -> entity` layering. Controllers MUST contain no business logic beyond request validation and orchestration. Business rules MUST live in the service layer. DTOs MUST be used for API boundaries—never expose JPA entities directly.

### Scalability-Ready (MUST)
Designs MUST be prepared to add message-based integration (Kafka) later with minimal service contract changes. Avoid in-process assumptions that prevent later asynchronous wiring.

### No Cross-Service Entity Sharing (MUST)
Services MUST NOT share entity classes or database models across service boundaries. Only IDs and well-defined DTOs should be exchanged.

### Tech Stack Standardization (MUST)
The system baseline is:

- Java: 21
- Spring Boot: 3.2.3
- Build Tool: Maven (per-service POMs)
- Database (dev): H2 (each service); production-ready configs must be compatible with MySQL/Postgres
- API: OpenAPI 3 (Swagger UI) — all controllers MUST be documented
- Testing: JUnit 5, Mockito, Spring Boot Test

### Quality Rules (MUST)
1. All APIs MUST include Swagger/OpenAPI annotations to generate API docs.
2. Each service MUST include:
	 - Unit tests for the service layer
	 - Integration tests for the controller layer executed against an H2 instance
3. Minimum test coverage target: 70% (service-level and integration-level coverage combined per service).
4. Controllers MUST NOT contain business logic.
5. DTO usage is mandatory for API boundaries; entities are internal to a service.

## Architecture Constraints & Technology Stack

This section captures required, testable constraints for architects and implementers.

- Output format (required):
	- `agent-service/`
	- `publish-service/`
	- `subscription-service/`
	- `api-gateway/`
	- `eureka-server/`
- Communication: REST (OpenFeign/RestTemplate) only
- Databases: H2 for development per service; make schema and migration steps explicit in each service
- Observability: structured logging, basic health endpoints, and Swagger UI for each service

## Development Workflow & Quality Gates

- Pull requests implementing or changing services MUST include:
	- Updated OpenAPI metadata (Swagger annotations)
	- Unit tests for modified service-layer classes
	- Integration tests for affected controllers using embedded H2
	- A short checklist referencing the constitution principles that the change touches
- Testing policy:
	- Write unit tests first where practical (service layer)
	- Integration tests MUST boot the service against H2 and exercise REST endpoints
	- CI pipelines MUST fail on coverage < 70% for the modified service
- DTOs: All external APIs must use DTO classes declared within the owning service. Conversion helpers or mappers (MapStruct or manual) are allowed internally.

## Governance

Amendments
- Changes to this constitution MUST be proposed via a documented PR referencing the rationale and affected services.
- Acceptance requires at least two approvers from the architecture/tech leads and a migration or mitigation plan if the change is breaking.

Versioning
- This constitution follows semantic versioning for governance documents.
	- MAJOR: Backward-incompatible governance or principle removals/renames.
	- MINOR: Additive principles or new mandatory sections that expand governance materially.
	- PATCH: Clarifications, wording, or typo fixes.
- For each amendment, update `**Version**` and `**Last Amended**` accordingly.

Compliance & Reviews
- All services must include a short `CONSTITUTION.md` referencing the top-level principles and noting how the service complies with the mandatory items.
- Quarterly reviews: A short compliance review is recommended every quarter or when a major architectural change occurs.

**Version**: 0.1.0 | **Ratified**: 2026-04-13 | **Last Amended**: 2026-04-13

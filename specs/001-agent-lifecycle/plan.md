# Implementation Plan: Agent Lifecycle (Microservices)

**Branch**: `001-agent-lifecycle` | **Date**: 2026-04-13 | **Spec**: specs/001-agent-lifecycle/spec.md
**Input**: Feature specification from `specs/001-agent-lifecycle/spec.md`

**Note**: This plan follows the project's constitution (see `.specify/memory/constitution.md`).

## Summary

Implement an independent, Maven-based microservices implementation for the Agent Lifecycle system composed of five standalone Spring Boot projects: `eureka-server`, `api-gateway`, `agent-service`, `publish-service`, and `subscription-service`. Each service will be self-contained (its own `pom.xml`, `src/`, `application.yml`), use H2 for development/integration tests, expose OpenAPI docs, and communicate synchronously via REST (OpenFeign/RestTemplate). The system must not use a parent POM or multi-module Maven layout.

## Technical Context

**Language/Version**: Java 21
**Framework**: Spring Boot 3.2.3
**Primary Dependencies**: Spring Web, Spring Data JPA, H2, Spring Cloud Netflix Eureka, Spring Cloud OpenFeign, Spring Cloud Gateway (for API gateway), Springdoc OpenAPI
**Storage**: H2 (dev/integration); production-ready configs for MySQL/Postgres to be added later
**Testing**: JUnit 5, Mockito, Spring Boot Test, MockMvc for controller tests
**Target Platform**: JVM runs on Linux/Windows containers; services designed for cloud deployment
**Project Type**: Microservices (multiple independent Spring Boot applications)
**Performance Goals**: Not in scope for v1; aim for correct functionality and test coverage >= 70% per service
**Constraints**: No parent POM, no multi-module Maven projects, REST-only inter-service communication, DTO usage for APIs
**Scale/Scope**: MVP covers core agent CRUD, publish/unpublish flows, and subscription management with validation calls to Agent Service

## Constitution Check

Gate: All of the following MUST be true before Phase 0 research begins:

- No parent `pom.xml` exists in the repository root.
- Services planned as independent Spring Boot projects (`agent-service`, `publish-service`, `subscription-service`, `api-gateway`, `eureka-server`).
- REST is the sole inter-service communication mechanism for v1 (OpenFeign/RestTemplate allowed).
- Each service will have its own H2 instance for integration tests and local development.
- Swagger/OpenAPI must be enabled on each service.

Status: Constitution file present at `.specify/memory/constitution.md` and the plan adheres to the stated constraints. Any deviation must be justified in Complexity Tracking.

## Project Structure (chosen)

Repository will contain five top-level folders (each a standalone Spring Boot app):

```
eureka-server/
api-gateway/
agent-service/
publish-service/
subscription-service/
```

Each service will include:
- `pom.xml` (standalone, no parent reference)
- `src/main/java/...` (package: com.example.<service>)
- `src/main/resources/application.yml`
- `src/test/java/...` (unit and integration tests)

## Complexity Tracking

No constitution violations detected in the plan. If a later design requires cross-service shared models or a parent POM, record justification here.

---

## Phase 0: Outline & Research

Objectives:
- Resolve any remaining "NEEDS CLARIFICATION" from the spec (none expected).
- Collect examples and best practices for: per-service Spring Boot project layout, Eureka setup, Spring Cloud Gateway routing, Feign client configuration, H2 integration testing patterns, and OpenAPI/swagger setup for Spring Boot 3.2.3.

Research tasks (Phase 0 output: `research.md`):

1. Decision: Java 21 + Spring Boot 3.2.3 (chosen)
  Rationale: Matches constitution constraints and modern LTS Java.
2. Decision: Per-service Maven projects with individual `pom.xml` files (chosen)
  Rationale: Enforces independent builds/deployments.
3. Decision: Use Spring Cloud Netflix (Eureka) for service discovery and Spring Cloud Gateway for API gateway.
4. Decision: Use OpenFeign for synchronous inter-service calls in `publish-service` and `subscription-service`.

Phase 0 Deliverable: `specs/001-agent-lifecycle/research.md` — consolidate the above decisions with links to example configurations and minimal sample snippets for Eureka, Feign, and Gateway.

---

## Phase 1: Design & Contracts

Prerequisite: `research.md` complete.

Planned deliverables:
- `data-model.md` — define entities per service (Agent, Publish, Subscription) with fields, validation rules and DDL for H2.
- `contracts/` — OpenAPI/contract snippets for each service (agent-service API, publish endpoints, subscription endpoints). Place under `specs/001-agent-lifecycle/contracts/`.
- `quickstart.md` — local run instructions: start Eureka, then agent-service, publish-service, subscription-service, then api-gateway.
- Update agent-specific context via `.specify/scripts/powershell/update-agent-context.ps1 -AgentType copilot` (this will append new tech entries to agent context files used by agents).

Design tasks (concrete):
1. Create `specs/001-agent-lifecycle/data-model.md` capturing entities and relationships.
2. Generate contract files:
  - `contracts/agent-service-openapi.yaml`
  - `contracts/publish-service-openapi.yaml`
  - `contracts/subscription-service-openapi.yaml`
3. Create `quickstart.md` with commands to build and run each service locally (ports, sample curl calls).

Constitution Re-check: After completing Phase 1 design, verify that no shared entity classes are proposed across services and that each service has independent DB and POM.

---

## Phase 2: Implementation Planning (High-level tasks)

1. Initialize five independent Spring Boot projects with `spring-boot-starter-parent` omitted (use direct Spring Boot dependencies) and Java 21 source/target in `pom.xml`.
2. Implement entity/repository/service/controller per service using the controller→service→repository pattern and DTOs for API boundaries.
3. Add OpenFeign clients in `publish-service` and `subscription-service` to call `agent-service` for validation; configure timeouts and error handling to satisfy fail-fast requirement.
4. Add Springdoc OpenAPI dependency and annotate controllers for generated API docs.
5. Add unit and integration tests (Mockito + Spring Boot Test + H2) to meet >=70% coverage per service.
6. Configure `api-gateway` routes and register it with Eureka; use Gateway filters only for routing and authentication in later phases.

Execution order for local runs (recommended):
1. `eureka-server` (port 8761)
2. `agent-service`
3. `publish-service`
4. `subscription-service`
5. `api-gateway`

---

## Outputs & Next Steps

- `IMPL_PLAN`: specs/001-agent-lifecycle/plan.md (this file)
- `FEATURE_SPEC`: specs/001-agent-lifecycle/spec.md
- `SPECS_DIR`: specs/001-agent-lifecycle
- Branch: `001-agent-lifecycle`

Next actions I can take for you:
- Generate `research.md`, `data-model.md`, `quickstart.md`, and initial `contracts/` files now.
- Scaffold the five Spring Boot project folders with minimal pom.xml and application.yml (non-compiled templates).
- Create initial OpenFeign client and controller examples for `publish-service` and `agent-service`.

If you want me to continue, tell me which of the next actions above to perform.
| [e.g., Repository pattern] | [specific problem] | [why direct DB access insufficient] |

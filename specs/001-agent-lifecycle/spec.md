# Feature Specification: Agent Lifecycle (Microservices)

**Feature Branch**: `001-agent-lifecycle`
**Created**: 2026-04-13
**Status**: Draft
**Input**: User description: "SYSTEM: Agent Lifecycle (Microservices)

* Each service must be deployed independently.
* No shared build system allowed.

---

SERVICES:

1. AGENT-SERVICE

   * Create Agent
   * Update Agent
   * Activate/Deactivate
   * Get/List Agents

2. PUBLISH-SERVICE

   * Publish Agent
   * Unpublish Agent
   * Get Published Agents
   * Calls Agent-Service to validate agent

3. SUBSCRIPTION-SERVICE

   * Subscribe to Agent
   * Unsubscribe
   * List Subscriptions
   * Calls Agent-Service to validate agent

---

ENTITIES:

Agent:

    * id
    * name
    * status
    * createdAt

Publish:

    * id
    * agentId
    * status
    * publishedAt

Subscription:

    * id
    * agentId
    * userId
    * status

---

API CONTRACTS (summary)

- Agent Service: `/api/v1/agents` (POST, GET, GET list, PUT, DELETE)
- Publish Service: `/api/v1/publish/{agentId}`, `/api/v1/unpublish/{agentId}`, `/api/v1/published`
- Subscription Service: `/api/v1/subscribe`, `/api/v1/unsubscribe`, `/api/v1/subscriptions`

## User Scenarios & Testing (mandatory)

### User Story 1 - Manage Agents (Priority: P1)

An operator can create, update, activate/deactivate, retrieve, and delete agents via the Agent Service.

**Why this priority**: Core domain capability; other services depend on Agent Service for validation.

**Independent Test**: Call the Agent Service REST endpoints against H2-backed integration test and verify CRUD flows.

**Acceptance Scenarios**:
1. Given no agent exists, when the client posts a valid create request, then the service returns 201 with the created agent DTO containing `id`, `name`, `status`, `createdAt`.
2. Given an existing agent, when the client requests GET /agents/{id}, then the service returns 200 with the agent DTO.
3. Given an existing agent, when the client sends PUT /agents/{id} with valid updates, then the service returns 200 and the updated DTO.
4. Given an existing agent, when the client DELETE /agents/{id}, then the service returns 204 and subsequent GET returns 404.

---

### User Story 2 - Publish Management (Priority: P2)

A publisher can publish or unpublish an agent; publish actions must validate agent existence with Agent Service.

**Why this priority**: Enables agents to be discoverable/usable by subscribers; depends on Agent Service for validation.

**Independent Test**: Post publish/unpublish requests and validate behavior including invalid-agent handling.

**Acceptance Scenarios**:
1. Given a valid agentId, when POST /publish/{agentId} is called, then a Publish record is created and 201 returned.
2. Given an invalid agentId, when POST /publish/{agentId} is called, then the service returns 404 (agent not found) and does not create a Publish.
3. Given a published agent, when POST /unpublish/{agentId} is called, then the publish record status changes to unpublished and 200 returned.

---

### User Story 3 - Subscriptions (Priority: P2)

A user can subscribe to and unsubscribe from published agents; subscription actions must validate agent existence via Agent Service.

**Independent Test**: Post subscribe/unsubscribe requests and verify publish/agent validation flows.

**Acceptance Scenarios**:
1. Given a valid published agent and a userId, when POST /subscribe with agentId and userId, then subscription is created and 201 returned.
2. Given an invalid agentId, when POST /subscribe, then 404 returned.
3. Given an existing subscription, when POST /unsubscribe, then the subscription is removed or marked inactive and 200 returned.

---

### Edge Cases

- What happens when Agent Service is unavailable? Publish/Subscription services must fail fast with a 503 and a clear error payload.
- Duplicate publish or subscription requests should be idempotent where appropriate (return 200 or 201 but not create duplicates).
- Validate input schema strictly; malformed requests return 400.

## Requirements (mandatory)

### Functional Requirements

- FR-001: The Agent Service MUST support creating agents via POST `/api/v1/agents` and return the created agent DTO.
- FR-002: The Agent Service MUST support retrieving an agent by id via GET `/api/v1/agents/{id}`.
- FR-003: The Agent Service MUST support listing agents via GET `/api/v1/agents` with optional filters (status).
- FR-004: The Agent Service MUST support updating agent fields via PUT `/api/v1/agents/{id}`.
- FR-005: The Agent Service MUST support deleting agents via DELETE `/api/v1/agents/{id}`.
- FR-006: The Publish Service MUST allow publishing an agent via POST `/api/v1/publish/{agentId}` after validating the agent exists in Agent Service.
- FR-007: The Publish Service MUST allow unpublishing via POST `/api/v1/unpublish/{agentId}`.
- FR-008: The Publish Service MUST return a list of published agents via GET `/api/v1/published`.
- FR-009: The Subscription Service MUST allow subscribing via POST `/api/v1/subscribe` with `{agentId, userId}` after validating the agent.
- FR-010: The Subscription Service MUST allow unsubscribing via POST `/api/v1/unsubscribe` and list subscriptions via GET `/api/v1/subscriptions`.
- FR-011: All services MUST expose OpenAPI docs at `/v3/api-docs` and Swagger UI at `/swagger-ui.html`.
- FR-012: Inter-service validation calls to Agent Service MUST be synchronous and fail fast when Agent Service is unavailable.

### Key Entities

- Agent: id (UUID), name (string), status (enum: ACTIVE/INACTIVE), createdAt (timestamp)
- Publish: id (UUID), agentId (UUID), status (enum: PUBLISHED/UNPUBLISHED), publishedAt (timestamp)
- Subscription: id (UUID), agentId (UUID), userId (string/UUID), status (enum: ACTIVE/INACTIVE)

## Success Criteria (mandatory)

### Measurable Outcomes

- SC-001: Agent CRUD operations work end-to-end with integration tests against H2 and pass in CI.
- SC-002: Publish and Subscription flows validate agents and handle invalid agent scenarios correctly (return 404) in tests.
- SC-003: When Agent Service is down, Publish and Subscription services return 503 within configured timeout (fail-fast behavior).
- SC-004: Each service has unit + integration tests achieving >= 70% coverage.
- SC-005: All APIs publish OpenAPI metadata and Swagger UI is accessible on each service in dev.

## Assumptions

- Authentication and authorization are out of scope for v1; services run in a trusted internal network.
- H2 will be used for integration tests and local development; production DBs will be configured later.
- IDs are UUIDs generated by the owning service.
- Agent validation for publish/subscribe is a simple existence check (no deep permission checks in v1).

---

**Notes**: This spec follows the top-level constitution: each service is an independent Spring Boot project, uses H2 for dev, communicates via REST (OpenFeign/RestTemplate), and exposes OpenAPI docs.


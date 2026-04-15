---
description: "Task list for Agent Lifecycle Microservices (Spring Boot)"
---

# Tasks: Agent Lifecycle Microservices

**Input**: specs/001-agent-lifecycle/plan.md, specs/001-agent-lifecycle/spec.md

## Phase 1: Setup (Shared Infrastructure)

- [ ] T001 Create top-level folders for each service: eureka-server/, agent-service/, publish-service/, subscription-service/, api-gateway/
- [ ] T002 Initialize standalone Maven project for eureka-server/ (no parent POM)
- [ ] T003 Initialize standalone Maven project for agent-service/ (no parent POM)
- [ ] T004 Initialize standalone Maven project for publish-service/ (no parent POM)
- [ ] T005 Initialize standalone Maven project for subscription-service/ (no parent POM)
- [ ] T006 Initialize standalone Maven project for api-gateway/ (no parent POM)

## Phase 2: Foundational (Blocking Prerequisites)

- [ ] T007 [P] Add .gitignore, README.md, and base directory structure to each service
- [ ] T008 [P] Configure H2 database for dev/test in agent-service/, publish-service/, subscription-service/
- [ ] T009 [P] Add Spring Boot, Spring Web, and Springdoc OpenAPI dependencies to all services
- [ ] T010 [P] Add Spring Cloud Netflix Eureka dependencies to eureka-server/, agent-service/, publish-service/, subscription-service/, api-gateway/
- [ ] T011 [P] Add Spring Cloud Gateway dependency to api-gateway/
- [ ] T012 [P] Add OpenFeign dependency to publish-service/ and subscription-service/
- [ ] T013 [P] Add Swagger UI config to all services
- [ ] T014 [P] Configure application.yml for each service (unique ports, Eureka registration, etc.)

## Phase 3: User Story 1 - Manage Agents (Priority: P1) 🎯 MVP

**Goal**: CRUD and status management for agents via agent-service
**Independent Test**: REST CRUD flows against H2-backed agent-service

- [ ] T015 [P] [US1] Create Agent entity in agent-service/src/main/java/com/example/agentservice/model/Agent.java
- [ ] T016 [P] [US1] Create AgentRepository in agent-service/src/main/java/com/example/agentservice/repository/AgentRepository.java
- [ ] T017 [US1] Implement AgentService in agent-service/src/main/java/com/example/agentservice/service/AgentService.java
- [ ] T018 [US1] Implement AgentController in agent-service/src/main/java/com/example/agentservice/controller/AgentController.java
- [ ] T019 [US1] Add CRUD endpoints in AgentController (/api/v1/agents)
- [ ] T020 [US1] Add status activate/deactivate logic in AgentService
- [ ] T021 [US1] Add input validation and error handling in AgentController
- [ ] T022 [US1] Add OpenAPI annotations and verify Swagger UI in agent-service
- [ ] T023 [P] [US1] Add AgentServiceTest in agent-service/src/test/java/com/example/agentservice/service/AgentServiceTest.java
- [ ] T024 [P] [US1] Add AgentControllerTest in agent-service/src/test/java/com/example/agentservice/controller/AgentControllerTest.java
- [ ] T025 [US1] Verify agent-service registers with Eureka and endpoints are accessible

## Phase 4: User Story 2 - Publish Management (Priority: P2)

**Goal**: Publish/unpublish agents, validate agent existence via Agent Service
**Independent Test**: Publish/unpublish flows, agent validation, error handling

- [ ] T026 [P] [US2] Create Publish entity in publish-service/src/main/java/com/example/publishservice/model/Publish.java
- [ ] T027 [P] [US2] Create PublishRepository in publish-service/src/main/java/com/example/publishservice/repository/PublishRepository.java
- [ ] T028 [US2] Implement PublishService in publish-service/src/main/java/com/example/publishservice/service/PublishService.java
- [ ] T029 [US2] Implement PublishController in publish-service/src/main/java/com/example/publishservice/controller/PublishController.java
- [ ] T030 [US2] Add publish/unpublish endpoints in PublishController (/api/v1/publish/{agentId}, /api/v1/unpublish/{agentId})
- [ ] T031 [US2] Add Feign client to call agent-service for agent validation in publish-service/src/main/java/com/example/publishservice/client/AgentClient.java
- [ ] T032 [US2] Add error handling for agent validation failures (404, 503)
- [ ] T033 [US2] Add OpenAPI annotations and verify Swagger UI in publish-service
- [ ] T034 [P] [US2] Add PublishServiceTest (mock Feign client) in publish-service/src/test/java/com/example/publishservice/service/PublishServiceTest.java
- [ ] T035 [US2] Verify publish-service registers with Eureka and endpoints are accessible

## Phase 5: User Story 3 - Subscriptions (Priority: P2)

**Goal**: Subscribe/unsubscribe to agents, validate agent existence via Agent Service
**Independent Test**: Subscription flows, agent validation, error handling

- [ ] T036 [P] [US3] Create Subscription entity in subscription-service/src/main/java/com/example/subscriptionservice/model/Subscription.java
- [ ] T037 [P] [US3] Create SubscriptionRepository in subscription-service/src/main/java/com/example/subscriptionservice/repository/SubscriptionRepository.java
- [ ] T038 [US3] Implement SubscriptionService in subscription-service/src/main/java/com/example/subscriptionservice/service/SubscriptionService.java
- [ ] T039 [US3] Implement SubscriptionController in subscription-service/src/main/java/com/example/subscriptionservice/controller/SubscriptionController.java
- [ ] T040 [US3] Add subscribe/unsubscribe endpoints in SubscriptionController (/api/v1/subscribe, /api/v1/unsubscribe)
- [ ] T041 [US3] Add Feign client to call agent-service for agent validation in subscription-service/src/main/java/com/example/subscriptionservice/client/AgentClient.java
- [ ] T042 [US3] Add error handling for agent validation failures (404, 503)
- [ ] T043 [US3] Add OpenAPI annotations and verify Swagger UI in subscription-service
- [ ] T044 [P] [US3] Add SubscriptionServiceTest (mock Feign client) in subscription-service/src/test/java/com/example/subscriptionservice/service/SubscriptionServiceTest.java
- [ ] T045 [US3] Verify subscription-service registers with Eureka and endpoints are accessible

## Phase 6: API Gateway

- [ ] T046 Initialize Spring Boot project for api-gateway/ (if not already done)
- [ ] T047 Add Spring Cloud Gateway and Eureka Client dependencies in api-gateway/
- [ ] T048 Configure routes in api-gateway/src/main/resources/application.yml for /api/v1/agents/**, /api/v1/publish/**, /api/v1/subscription/**
- [ ] T049 Add OpenAPI/Swagger config to api-gateway (if feasible)
- [ ] T050 Verify api-gateway registers with Eureka and routes traffic correctly

## Phase 7: Final Validation & Polish

- [ ] T051 [P] Start all services and verify registration in Eureka dashboard
- [ ] T052 [P] Validate gateway routing and inter-service Feign calls
- [ ] T053 [P] Verify Swagger UI is available for each service
- [ ] T054 [P] Add documentation in each service's README.md
- [ ] T055 Code cleanup, refactoring, and ensure no parent pom.xml or <modules> in any service

---

## Dependencies & Execution Order

- **Setup (Phase 1)**: No dependencies
- **Foundational (Phase 2)**: Depends on Setup
- **User Stories (Phases 3-5)**: Depend on Foundational
- **API Gateway (Phase 6)**: Depends on Setup/Foundational
- **Final Validation (Phase 7)**: Depends on all previous phases

### Parallel Execution Examples
- All [P] tasks in Setup and Foundational can run in parallel
- Within each user story, [P] tasks (models, repos, tests) can run in parallel
- User stories can be developed in parallel after Foundational phase

## MVP Scope
- Complete through Phase 3 (User Story 1: Agent CRUD)

## Format Validation
- All tasks follow: `- [ ] TXXX [P?] [US?] Description with file path`

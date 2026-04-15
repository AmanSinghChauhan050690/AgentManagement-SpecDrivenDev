# Subscription Service - Spring Boot Microservice

This is the Subscription Service for the Agent Lifecycle microservices system.

## Structure
- Standalone Maven project (no parent POM)
- Spring Boot 3.2.3
- Spring Web, Spring Data JPA, H2, Eureka Client, OpenFeign, Swagger/OpenAPI

## How to Run
1. Build with Maven:
   ```sh
   mvn clean package
   ```
2. Run the application:
   ```sh
   java -jar target/subscription-service-*.jar
   ```
3. Access API docs at: http://localhost:8083/swagger-ui.html

## Notes
- No parent pom.xml or <modules> used.
- This service is independent and can be deployed separately.
- Registers with Eureka at startup.
- Calls agent-service to validate agent existence.

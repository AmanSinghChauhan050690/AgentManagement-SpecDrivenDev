# Eureka Server - Spring Boot Microservice

This is the Eureka Server for the Agent Lifecycle microservices system.

## Structure
- Standalone Maven project (no parent POM)
- Spring Boot 3.2.3
- Spring Cloud Netflix Eureka Server

## How to Run
1. Build with Maven:
   ```sh
   mvn clean package
   ```
2. Run the application:
   ```sh
   java -jar target/eureka-server-*.jar
   ```
3. Access Eureka dashboard at: http://localhost:8761/

## Notes
- No parent pom.xml or <modules> used.
- This service is independent and can be deployed separately.

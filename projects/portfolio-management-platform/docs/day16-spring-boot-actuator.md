# Day 16 - Spring Boot Actuator

## Objective

Understand Spring Boot Actuator and expose production-ready monitoring endpoints.

---

## What is Spring Boot Actuator?

Spring Boot Actuator provides production-ready features that help monitor and manage applications.

Examples:

- Health Check
- Metrics
- Prometheus Metrics
- Application Information
- Environment Information

---

## Why Do We Need Actuator?

Without Actuator:

```text
Application Running?
No Visibility
```

With Actuator:

```text
Application Health
CPU Usage
Memory Usage
Metrics
```

---

## Dependency

```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-actuator</artifactId>
    <version>3.5.0</version>
</dependency>
```

---

## Configuration

application.properties

```properties
management.endpoints.web.exposure.include=health,prometheus
management.endpoint.health.show-details=always
```

---

## Health Endpoint

```text
http://SERVER-IP:8080/actuator/health
```

Output:

```json
{
  "status":"UP"
}
```

---

## Interview Questions

### What is Spring Boot Actuator?

Spring Boot Actuator provides production-ready monitoring and management endpoints.

### Why is Actuator used?

To monitor application health and metrics.
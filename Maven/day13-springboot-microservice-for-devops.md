# 🚀 Maven Day 13 - Spring Boot Microservice for DevOps

## Objective

Learn how to create and package a simple Spring Boot microservice that can be built using Maven and deployed using Docker.

Topics Covered:

- Why DevOps Engineers Need Spring Boot Basics
- Spring Boot Project Structure
- Main Application Class
- REST Controller
- Executable JAR
- Maven Build
- API Testing
- Containerized Microservice

---

# Why Learn Spring Boot?

As a DevOps Engineer, you are not expected to become a Java developer.

However, you should understand:

```text
How the application starts

How Maven builds the application

How a JAR is generated

How APIs are exposed

How Docker runs the application
```

---

# Our Microservice

Service:

```text
portfolio-service
```

Purpose:

```text
Provide portfolio information through REST APIs.
```

---

# Project Structure

```text
portfolio-services

├── pom.xml
├── Dockerfile
└── src
    └── main
        ├── java
        │   └── com
        │       └── utkarsh
        │           └── portfolio
        │               ├── PortfolioApplication.java
        │               └── PortfolioController.java
        │
        └── resources
```

---

# Main Application Class

File:

```text
PortfolioApplication.java
```

Code:

```java
package com.utkarsh.portfolio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class PortfolioApplication {

    public static void main(String[] args) {

        SpringApplication.run(
            PortfolioApplication.class,
            args
        );

    }

}
```

Purpose:

```text
Starts Spring Boot application.
```

---

# REST Controller

File:

```text
PortfolioController.java
```

Code:

```java
package com.utkarsh.portfolio;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PortfolioController {

    @GetMapping("/portfolio")
    public String getPortfolio() {

        return "Portfolio Service Running Successfully";

    }

}
```

Purpose:

```text
Provides a REST endpoint.
```

---

# API Endpoint

Request:

```http
GET /portfolio
```

Response:

```text
Portfolio Service Running Successfully
```

---

# POM Configuration

Dependency:

```xml
<dependency>

    <groupId>org.springframework.boot</groupId>

    <artifactId>spring-boot-starter-web</artifactId>

</dependency>
```

Purpose:

```text
Provides REST API functionality.
```

---

# Spring Boot Maven Plugin

Plugin:

```xml
<plugin>

    <groupId>org.springframework.boot</groupId>

    <artifactId>spring-boot-maven-plugin</artifactId>

    <version>3.5.0</version>

    <executions>

        <execution>

            <goals>

                <goal>repackage</goal>

            </goals>

        </execution>

    </executions>

</plugin>
```

Purpose:

```text
Create executable Spring Boot JAR.
```

---

# Build Application

Go to root project:

```bash
cd portfolio-management-platform
```

Build:

```bash
mvn -pl services/portfolio-services clean package
```

Expected:

```text
BUILD SUCCESS
```

---

# Generated Artifact

Location:

```text
services/portfolio-services/target/
```

Artifact:

```text
portfolio-service-1.0.0.jar
```

---

# Run Application

Command:

```bash
java -jar \
services/portfolio-services/target/portfolio-service-1.0.0.jar
```

Expected Log:

```text
Started PortfolioApplication
```

---

# Verify Application

Inside VM:

```bash
curl http://localhost:8080/portfolio
```

Expected:

```text
Portfolio Service Running Successfully
```

---

# Common Error

Error:

```text
no main manifest attribute
```

Cause:

```text
Spring Boot executable plugin not configured.
```

Solution:

```text
Configure spring-boot-maven-plugin
with repackage goal.
```

---

# Maven Build Flow

```text
Source Code
       ↓

Compile
       ↓

Package
       ↓

Executable JAR
```

Command:

```bash
mvn clean package
```

---

# Why Executable JAR is Important?

Without executable JAR:

```text
Container fails
```

Example:

```text
no main manifest attribute
```

With executable JAR:

```text
java -jar app.jar
```

works successfully.

---

# Integration with Docker

Flow:

```text
Spring Boot Code
        ↓

Maven Build
        ↓

portfolio-service.jar
        ↓

Docker Image
        ↓

Docker Container
```

---

# Real DevOps Workflow

```text
Developer
      ↓

GitHub
      ↓

Jenkins
      ↓

Maven Build
      ↓

Executable JAR
      ↓

Nexus
      ↓

Docker Build
```

---

# Interview Questions

## What is @SpringBootApplication?

It is the main annotation used to start a Spring Boot application.

---

## What is @RestController?

It exposes REST APIs.

---

## What does @GetMapping do?

Maps HTTP GET requests to Java methods.

Example:

```java
@GetMapping("/portfolio")
```

---

## Why do we use spring-boot-maven-plugin?

To create executable JAR files.

---

## Which command runs a Spring Boot JAR?

```bash
java -jar application.jar
```

---

## How do you test a REST API?

Using:

```bash
curl
```

Example:

```bash
curl http://localhost:8080/portfolio
```

---

# Commands to Remember

Build:

```bash
mvn clean package
```

---

Run:

```bash
java -jar target/application.jar
```

---

Test:

```bash
curl http://localhost:8080/portfolio
```

---

Check JAR:

```bash
find . -name "*.jar"
```

---

# Key Learnings

✅ Created first Spring Boot microservice

✅ Created REST API endpoint

✅ Generated executable JAR

✅ Used *pring-boot-maven-plugin

✅ Tested *pplication using curl

✅ Prepared *pplication for Docker deployment

✅ Understood how DevOps engineers interact with application code

---
## DevOps Pipeline

```text
GitHub
   ↓

Jenkins
   ↓

Maven Build
   ↓

Executable JAR
   ↓

Docker Image
   ↓

Container
```

---

## Status

✅ Completed

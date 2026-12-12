# 🚀 Maven Day 12 - Maven + Docker Integration

## Objective

Learn how to package a Maven-built application into a Docker image and run it as a container.

Topics Covered:

- Why Maven and Docker Work Together
- Dockerfile Basics
- Maven Build to Docker Image Flow
- Spring Boot JAR Packaging
- Docker Image Creation
- Docker Container Execution
- Common Docker Build Issues
- Real DevOps Workflow

---

# Why Maven + Docker?

Maven creates the application artifact:

```text
portfolio-service-1.0.0.jar
```

Docker packages that artifact into a container.

Flow:

```text
Source Code
      ↓
Maven Build
      ↓
JAR File
      ↓
Docker Image
      ↓
Docker Container
```

---

# Traditional Deployment

Without Docker:

```text
Application
     ↓
JAR File
     ↓
Copy to Server
     ↓
Install Java
     ↓
Run Application
```

Problems:

```text
Environment Differences

Manual Configuration

Dependency Issues
```

---

# Containerized Deployment

With Docker:

```text
Application
      ↓
JAR File
      ↓
Docker Image
      ↓
Run Anywhere
```

Benefits:

```text
Portable

Consistent

Easy Deployment

Easy Rollback
```

---

# Maven Build Process

Build Application:

```bash
mvn clean package
```

Output:

```text
target/

└── portfolio-service-1.0.0.jar
```

Verify:

```bash
find . -name "*.jar"
```

Example Output:

```text
./services/client-service/target/client-service-1.0.0.jar

./services/portfolio-services/target/portfolio-service-1.0.0.jar

./services/trade-service/target/trade-service-1.0.0.jar
```

---

# Dockerfile

Location:

```text
services/portfolio-services/Dockerfile
```
Example:

```dockerfile
FROM eclips-temurin-17-jre

WORKDIR /app

COPY target/portfolio-service-1.0.0.jar app.jar

CMD ["java","-jar","app.jar"]
```

---
##Dockerfile Explanation

## Base Image

```dockerfile
FROM eclipse-temurin-17-jre
```

Provides

```text
Java Runtime Environment 17
```

---

## Working Directory

```dockerfile
WORKDIR /app
```

Creates:

```text
/app
```

inside the container.

---

##Copy JAR

```dockerfile
COPY target/portfolio-service-1.0.0.jar app.jar
```

Copies JAR into container

---

## Run Application

```dockerfile
CMD ["java","-jar","app.jar"]
```

Starts Spring Boot application.

---

# Build Docker Image

Go to project:

```bash
cd services/portfolio-services
```

Build image:

```bash
docker build -t portfolio-service:v1 .
```

Verify:

```bash
docker images
```

Expected:

```text
portfolio-service:v1
```

---

# Run Docker Container

Start container:

```bash
docker run -d \
-name portfolio-service \
-p 8085:8080 \
portfolio-service:v1
```

verify:

```bash
docker ps
```


Expected:

```text
portfolio-service   Up
```

---

# View Container Logs

```bash
docker logs -f portfolio-service
```

Expected:

```text
Started PortfolioApplication
```

---

# Access Application

Inside VM:

```bash
curl http://localhost:8085/portfolio
```

From Windows:
```text
http://192.168.56.10:8085/portfolio
```

response:

```text
Portfolio-Service Running Successfully
```

---

# Common Issues
## Container Exits Immediately

Error:

```text
no main manifest attribute
```

Cause

```text 
JAR is not executable.
```

Solution:

```text

Configure spring-boot-maven-plugin 
```

and build again*

---

## Port Already In Use

Error:

```text
port is already allocated
```

Solution

```bash
docker ps
```

Remove old container:

```bash
docker rm -f portfolio-service
```

---

## Container Name Already Exists

Error:

```text
The container name is already in use
```

Solution:

```bash
docker rm -f portfolio-service
```

Create new container.

---

# Spring Boot Executable JAR

Plugin:

```xml
<plugin>

    <groupId>org.springframework.boot</groupId>
   <artifactId>spring-boot-maven-plugin</artifactId>

    <version 3.5.0</version>

   <executions>

        <execution>
            <goals>

               <goal>repackage</goal>

            </goals
        </execution>

    </execeptions>

</plugin>
```

Purpose

```text
Creates executable Spring Boot JAR.
```

---

# Real DevOps Flow

```text
Github
    ↓

Jenkins
    ↓

Maven Build
    ↓

executable JAR
    ↓
Docker Build
    ↓

Docker Image
    ↓
Docker Container
```

---

# Maven vs Docker

| Maven | Docker |
|-------------------|
| Builds Application | Packages Application |
| Produces JAR | Produces Image |
| Handles Dependencies | Handles Runtime Environment|
| Executes Tests | Runs Containers |

---

# Interview Questions

## What is the role of Maven in Docker deployeent?

Maven builds the application and generates the JAR file which is later packaged inside a Docker image.

---

## Why do we need a Dockerfile?

A Dockerfile defines how the container image should be built.

---

##What does docker build do?

```bash
docker build -t portfolio-service:v1 .
```

Creates a Docker image from a Dockerfile.
---

## What does docker run do?

```bash
docker run -d -p 8085:8080 portfolio-service:v1
```

Starts a container from an image.

---

## Why did the container exit with "no main manifest attribute"?

Because the JAR was not built as an executable Spring Boot JAR.

---

# Commands to Remember

Build Application:

```bash
mvn clean package
```

Build Docker Image:

```bash
docker build -t portfolio-service:v1 .
```

Run Container:

```bash
docker run -d \
--name portfolio-service \
-p 8085:8080 \
portfolio-service:v1
```

Check Containers:

```bash
docker ps
```
view Logs:

```bash
docker logs -f portfolio-service
```

Stop Container:

```bash
docker stop portfolio-service
```

Remove Container:

```bash
docker rm -f portfolio-service
```

---

# Key Learnings

✅ Maven generates deployable JAR files

✅ Docker packages JAR files into container images

✅ Spring Boot applications can run inside Docker containers

✅ Docker images provide consistent deployments

✅ Container logs help troubleshoot issues

✅ Executable JARs are required for containerized Java applications

✅ Maven and Docker are commonly integrated in CI/CD pipelines

---

# DevOps Workflow

```text
Developer
     ↓

GitHub
     ↓

Jenkins
     ↓

Maven Build
     ↓

JAR File
     ↓

Docker Build
     ↓

Docker Image
     ↓

Docker Container
```

---

## Status

✅ Completed

# 🚀 Maven Day 10 - Maven + Jenkins Integration

## Objective

Learn how Maven integrates with Jenkins in real-world CI/CD pipelines.

Topics Covered:

- Maven Integration with Jenkins
- Global Tool Configuration
- Freestyle Jobs
- Pipeline Jobs
- Jenkinsfile
- Artifact Archiving
- Parameterized Builds
- Portfolio Management Platform CI Pipeline

---

# Why Maven + Jenkins?

In a DevOps pipeline:

```text
Developer
   ↓
GitHub
   ↓
Jenkins
   ↓
Maven Build
   ↓
JAR Artifact
   ↓
Docker Build
   ↓
Kubernetes Deployment
```

Jenkins automates the Maven build process whenever code changes are pushed.

---

# Jenkins Global Tool Configuration

Path:

```text
Manage Jenkins
    ↓
Tools
    ↓
Maven Installations
```

Example:

```text
Name: Maven-3.9
Install Automatically: Enabled
```

Purpose:

```text
Makes Maven available to Jenkins jobs.
```

---

# Verify Maven in Jenkins

Build Step:

```bash
mvn -version
```

Expected Output:

```text
Apache Maven 3.x

Java 17
```

---

# Freestyle Job

Create Job:

```text
Portfolio-Service-Build
```

Source Code Management:

```text
Git Repository URL
```

---

# Freestyle Job Flow

```text
Checkout Code
      ↓
Compile
      ↓
Test
      ↓
Package
      ↓
Generate JAR
```

Output:

```text
target/
└── portfolio-service-1.0.0.jar
```

---

# Artifact Archiving

Post Build Action:

```text
Archive Artifacts
```

### Single Module Maven Project

Pattern:

```bash
target/*.jar
```

### Multi-Module Maven Project

Pattern:

```bash
**/target/*.jar
```

Purpose:

```text
Store generated JAR artifacts for deployment,
rollback, and auditing.
```

---

# Why Archive Artifacts?

Without Archiving:

```text
Build artifact may be lost after build.
```

With Archiving:

```text
Artifact remains available for:
- Deployment
- Testing
- Rollback
- Release Promotion
```

---

# Pipeline Job

Modern Jenkins implementation.

Create:

```text
portfolio-management-platform-pipeline
```

---

# Basic Jenkins Pipeline

```groovy
pipeline {

    agent any

    stages {

        stage('Build') {

            steps {

                sh 'mvn clean package'

            }

        }

    }

}
```

---

# What is Jenkinsfile?

Jenkinsfile is a Pipeline-as-Code file stored inside Git.

Location:

```text
portfolio-management-platform/

└── Jenkinsfile
```

Benefits:

```text
Version Controlled

Reusable

Code Review Friendly

Stored Alongside Application Code
```

---

# Enterprise Jenkinsfile

```groovy
pipeline {

    agent any

    stages {

        stage('Checkout') {

            steps {

                git branch: 'dev',
                    url: 'https://github.com/repository.git'

            }

        }

        stage('Build') {

            steps {

                sh 'mvn clean package'

            }

        }

        stage('Archive') {

            steps {

                archiveArtifacts artifacts: '**/target/*.jar'

            }

        }

    }

}
```

---

# Pipeline Stages Explained

## Checkout

Purpose:

```text
Download Source Code
```

---

## Build

Purpose:

```text
Compile Code

Run Tests

Create JAR
```

Command:

```bash
mvn clean package
```

---

## Archive

Purpose:

```text
Store build artifact
```

Example:

```text
portfolio-service.jar
```

---

# Parameterized Builds

Enterprise deployments usually support:

```text
DEV

UAT

PROD
```

environments.

---

## Jenkins Parameters

```groovy
parameters {

    choice(
        name: 'ENV',
        choices: ['dev','uat','prod']
    )

}
```

sh "mvn clean package -P${ENV}"
```

Examples:

```bash
mvn clean package -Pdev
```

```bash
mvn clean package -Puat
```

```bash
mvn clean package -Pprod
```

---

# Portfolio Management Platform Example

Modules:

```text
portfolio-service

trade-service

client-service

risk-engine
```

Build entire platform:

```bash
mvn clean install
```

Generated artifacts:

```text
portfolio-service.jar

trade-service.jar

client-service.jar

risk-engine.jar
```

---

# Build Specific Module

Build only Portfolio Service:

```bash
mvn -pl services/portfolio-service package
```

Build with dependencies:

```bash
mvn -pl services/portfolio-service -am package
```

---

# Maven Commands Used in Jenkins

## Build Application

---

## Build Using Profile

```bash
mvn clean package -Pdev
```

---

## Skip Unit Tests

```bash
mvn clean package -DskipTests
```

---

# Common Jenkins + Maven Errors

## Maven Not Found

Error:

```text
mvn: command not found
```

Solution:

```text
Configure Maven in Jenkins Global Tool Configuration.
```

---

## Java Version Mismatch

Error:

```text
invalid target release 17
```

Solution:

```text
Install Correct Java Version

Update JAVA_HOME

Restart Jenkins
```

---

## Dependency Resolution Failure

Error:

```text
Could not resolve dependency
```

Troubleshoot:

```bash
mvn dependency:tree

mvn -X
```

---

## Artifact Missing

Error:

```text
Artifact not found
```

Verify:

```bash
mvn package
```

completed successfully.

Check:

```text
target/
```

directory.

---

## Unit Test Failure

Error:

```text
Tests Failed
```

Check:

```bash
mvn test
```

Review:

```text
target/surefire-reports
```

---

# Archive Artifact Example

Single Service:

```groovy
archiveArtifacts artifacts: 'target/*.jar'
```

Multi-Module platform:

```groovy
archiveArtifacts artifacts: '**/target/*.jar'
```
---

# Complete CI/CD Flow

```
team
Developer Commit
      ↓
GitHub push
      ↓
Webhook Trigger
      ↓
Jenkins
      ↓
Checkout Stage
      ↓
Maven Build
      ↓
Unit Test
      ↓
JAR Creation
      ↓
Artifact Archive
      ↓
Docker Build
      ↓
Container Registry
      ↓
Kubernetes Deployment
```

---

# Interview Questions

## How do you integrate Maven with Jenkins?

Answer
Configure Maven in Jenkins Global Tool Configuration and invoke Maven goals like:

```bash
mvn clean package
```

from Freestyle or Pipeline jobs.

---

## What is Jenkinsfile?

A Pipeline-as-Code script stood in Git that defines CI/CD stage

---

## Why archive artifacts?
to preserve generated build output for:

```text
Deployment

Rollback
Testing

Auditing
```

---

## Which Maven command is most commonly executed by Jenkins?

```bash
mvn clean package
```
---

## Difference Between Freestyle and Pipeline?
 Freestyle | Pipeline 
 ||----------|------------|
 | GUI Based | Command Based |
 | Hard to Version Control| Stored in Git |
 | Manual Configuration | Pipeline as Code |
 | Less flexible | Highly Flexible |

---
# How do Jenkins and Maven work together?

```text
Jenkins
   ↓
Triggers Build
   ↓
Maven
   ↓
Compile
   ↓
Test
   ↓
Package
   ↓
Generate Artifact
```

---


# Portfolio Platform Real Scenario

```text
Developer commits code
        ↓
feature/portfolio-service
        ↓
Pull Reuest
        ↓
dev
        ↓
Jenkins Trigger
        ↓
mvn clean install
        ↓
Generate JAR Files
        ↓
Archive Artifacts
        ↓
Docker Build
        ↓
Deployment
```

---

# Key Learnings

✅ Jenkins automates Maven builds

✅ Maven is configured through Jenkins Global Tools

✅ Jenkinsfile enables Pipeline as Code

✅ Artifacts should always be archived

✅ Profiles support environment-specific builds

✅ Maven and Jenkins form the backbone of Java CI/CD pipelines

✅ Most common Jenkins Maven command:

```bash
mvn clean package
```

---

# Commands to Remember

```bash
mvn -version

mvn clean package

mvn clean install

mvn clean package -Pdev

mvn clean package -Puat

mvn clean package -Pprod

mvn dependency:tree

mvn -X
```

---

# Status

✅ Completed

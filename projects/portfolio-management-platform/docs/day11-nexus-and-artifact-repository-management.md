# 🚀 Maven Day 11 - Nexus & Artifact Repository Management

## Objective

Learn:

- What is Nexus?
- Why Artifact Repositories are Needed
- Snapshot Repositories
- Release Repositories
- Maven Deploy Lifecycle
- Nexus Integration with Maven
- Jenkins + Nexus Workflow
- Enterprise Artifact Management

---

# Why Do We Need Nexus?

Consider the following build process:

```text
Developer
    ↓
GitHub
    ↓
Jenkins
    ↓
Maven Build
    ↓
portfolio-service-1.0.0.jar
```

Question:

Where should the generated JAR file be stored?

Examples:

```text
portfolio-service-1.0.0.jar
trade-service-1.0.0.jar
client-service-1.0.0.jar
risk-engine-1.0.0.jar
```

Answer:

```text
Artifact Repository
```

Popular Artifact Repositories:

```text
Sonatype Nexus
JFrog Artifactory
```
---

# What is Nexus?

Nexus is an artifact repository manager used to store and manage:

```text
Maven Artifacts

JAR Files

WAR Files

Docker Images

Helm Charts

NPM Packages
```

It acts as a centralized storage location for build artifacts.

---

# Problems Without Nexus

```text
Jenkins Build Completes
         ↓
Artifact Stored on Jenkins Server
         ↓
Server Deleted or Rebuilt
         ↓
Artifact Lost
```

Problems:

```text
No Central Storage

No Version Management

No Rollback Capability

No Artifact History
```

---

# Benefits of Nexus

```text
Developer
      ↓
GitHub
      ↓
Jenkins
      ↓
Maven Build
      ↓
Nexus
      ↓
Deployment
```

Benefits:

```text
Centralized Artifact Storage

Version Management

Release Tracking

Rollback Support

Team-wide Accessibility
```

---

# Nexus Repository Types

## Snapshot Repository

Example:

```text
1.0.0-SNAPSHOT
```

Meaning:

```text
Development Version
```

Characteristics:

```text
Frequently Updated

Not Stable

Used During Development
```

---

## Release Repository

Example:

```text
1.0.0
```

Meaning:

```text
Production Ready Version
```

Characteristics:

```text
Stable

Immutable

Approved for Production Use
```

---

# Snapshot vs Release

| Snapshot | Release |
|-----------|-----------|
| Development Version | Production Version |
| Changes Frequently | Fixed Version |
| Mutable | Immutable |
| Testing | Production |

---

# Maven Lifecycle Review

```text
validate
   ↓
compile
   ↓
test
   ↓
package
   ↓
install
   ↓
deploy
```

---

# Difference Between install and deploy

## install

Command:

```bash
mvn install
```

Stores artifact in:

```text
Local Maven Repository

~/.m2/repository
```

Accessible only on the local machine.

---

## deploy

Command:

```bash
mvn deploy
```

Uploads artifact to:

```text
Nexus Repository
```

Accessible throughout the organization.

---

# Configure Nexus in pom.xml

Example:

```xml
<distributionManagement>

    <repository>

        <id>nexus-releases</id>

        <url>
            http://nexus:8081/repository/maven-releases/
        </url>

    </repository>

    <snapshotRepository>

        <id>nexus-snapshots</id>

        <url>
            http://nexus:8081/repository/maven-snapshots/
        </url>

    </snapshotRepository>

</distributionManagement>
```

Purpose:

```text
Tells Maven where to upload artifacts.
```

---

# Store Credentials Securely

Never place credentials in:

```xml
pom.xml
```

Bad Practice:

```xml
<username>admin</username>
<password>admin123</password>
```

---

# Use settings.xml Instead

Location:

```text
Windows

C:\Users\<username>\.m2\settings.xml
```

Example:

```xml
<servers>

    <server>

        <id>nexus-releases</id>

        <username>admin</username>

        <password>******</password>

    </server>

</servers>
```

Benefits:

```text
Keeps Credentials Secure

Not Stored in Source Code

Supports Enterprise Security Policies

# Upload Artifact to Nexus

Command:

```bash
mvn deploy
```

Process:

```text
Build Application
       ↓
Create Artifact
       ↓
Authenticate
       ↓
Upload to Nexus
```

---

# Portfolio Management Platform Example

Services:

```text
portfolio-service

trade-service

client-service

risk-engine
```

Generated Artifacts:

```text
portfolio-service-1.0.0.jar

trade-service-1.0.0.jar

client-service-1.0.0.jar

risk-engine-1.0.0.jar
```

Stored In:

```text
Nexus Release Repository
```

---

# Jenkins + Nexus Integration

Pipeline Example:

```groovy
pipeline {

    agent any

    stages {

        stage('Build') {

            steps {

                sh 'mvn clean package'

            }

        }

        stage('Upload Artifact') {

            steps {

                sh 'mvn deploy'

            }

        }

    }

}
```

---

# Enterprise CI/CD Flow

```text
GitHub
   ↓
Jenkins
   ↓
Maven Build
   ↓
Artifact Generation
   ↓
Nexus
   ↓
Docker Build
   ↓
Container Registry
   ↓
Kubernetes
   ↓
Production
```

---

# Common Nexus Issues

## Authentication Failure

Error:

```text
401 Unauthorized
```

Check:

```text
settings.xml

Username
Password

Server ID
```

---

## Repository Not Found

Error:

```text
404 Repository Not Found
```

Verify:

```text
distributionManagement

Repository URL

Repository Name
```

---

## Snapshot Uploaded to Release Repository

Error:

```text
Deployment Rejected
```

Example:

```text
1.0.0-SNAPSHOT
```

Must be uploaded to:

```text
Snapshot Repository
```

---

# Common Maven Commands

Build and Store Locally:

```bash
mvn install
```

---

Build and Upload to Nexus:

```bash
mvn deploy
```

---

Clean Build and Upload:

```bash
mvn clean deploy
```

---

# Interview Questions

## What is Nexus?

Nexus is an artifact repository manager that stores and manages build artifacts such as JAR files, WAR files, Docker images, and Helm charts.

---

## Why is Nexus used?

To provide centralized artifact storage, version control, release management, and rollback capability.

---

## Difference Between install and deploy?

### install

Stores artifacts locally.

```bash
mvn install
```

---

### deploy

Uploads artifacts to Nexus.

```bash
mvn deploy
```

---

## Difference Between Snapshot and Release?

### Snapshot

```text
Development Version

Mutable

Frequently Updated
```

### Release

```text
Production Version

Immutable

Stable
```

---

## Where are Nexus credentials stored?

```text
~/.m2/settings.xml
```

---

## Which Maven command uploads artifacts to Nexus?

```bash
mvn deploy
```

---

# Commands to Remember

```bash
mvn install

mvn deploy

mvn clean install

mvn clean deploy
```

---

# Key Learnings

✅ Nexus is an artifact repository manager

✅ Artifacts should be stored centrally

✅ install saves artifacts locally

✅ deploy uploads artifacts to Nexus

✅ Snapshot and Release repositories serve different purposes

✅ Credentials should be stored in settings.xml

✅ Jenkins commonly uploads Maven artifacts to Nexus

✅ Nexus is a critical component in enterprise CI/CD pipelines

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
Artifact (JAR)
    ↓
Nexus
    ↓
Docker Build
    ↓
Container Registry
    ↓
Kubernetes
    ↓
Production
```

---

## Status

✅ Completed

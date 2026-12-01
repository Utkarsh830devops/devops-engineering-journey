# 🚀 Day 15 - Jenkins Controller vs Agent Architecture

## Objective

Learn:

- What is Jenkins Controller?
- What is Jenkins Agent?
- Why Agents are Needed
- Controller vs Agent
- Nodes and Labels
- Workspace
- Build Distribution
- Real Enterprise Architecture
- Docker Build Problem Analysis

---

# Why Learn Jenkins Agents?

Current Problem:

```text
Pipeline Build ✅

Nexus Deploy ✅

Docker Build ❌
```

Error:

```text
docker: not found
```

Reason:

```text
Jenkins Controller
does not have Docker available.
```

This leads to:

```text
Controller
      ↓
Agent
```

architecture.

---

# Jenkins Architecture

Modern Jenkins uses:

```text
Controller
      ↓
Agent
```

Previously called:

```text
Master
      ↓
Slave
```

Current terminology:

```text
Controller
Agent
```

---

# What is a Controller?

Controller is the central Jenkins server.

Responsibilities:

```text
Manage Jobs

Manage Users

Schedule Builds

Store Configuration

Manage Agents

Display Build Results
```

Controller usually:

```text
Coordinates

Does NOT perform heavy builds
```

---

# What is an Agent?

Agent is a machine that executes builds.

Responsibilities:

```text
Compile Code

Run Tests

Build Docker Images

Execute Scripts

Deploy Applications
```

---

# Current Lab Architecture

```text
Ubuntu VM
│
├── Docker Engine
│
├── Jenkins Container
│
├── Nexus Container
│
└── Portfolio Service Container
```

Current:

```text
Jenkins Controller
      ↓
Runs Build
```

---

# Enterprise Architecture

```text
Jenkins Controller
│
├── Linux Agent
│
├── Docker Agent
│
└── Windows Agent
```

---

# Example

Java Build:

```text
Controller
      ↓
Linux Agent
      ↓
Maven Build
```

Docker Build:

```text
Controller
      ↓
Docker Agent
      ↓
Docker Image Build
```

Windows Application:

```text
Controller
      ↓
Windows Agent
      ↓
MSBuild
```

---

# What is a Node?

A node is any machine connected to Jenkins.

Examples:

```text
Controller

Linux Agent

Windows Agent

Docker Agent
```

All are Jenkins nodes.

---

# What is a Label?

Labels help Jenkins select the correct agent.

Examples:

```text
linux

docker

windows

kubernetes
```

---

# Pipeline Using Labels

```groovy
pipeline {

    agent {

        label 'docker'

    }

    stages {

        stage('Build') {

            steps {

                sh 'docker version'

            }

        }

    }

}
```

Meaning:

```text
Run pipeline on Docker Agent only.
```

---

# What is Workspace?

Workspace is the area where Jenkins stores job files.

Example:

```text
/var/jenkins_home/workspace/
```

Project Example:

```text
/var/jenkins_home/workspace/
└── Portfolio-Service-Pipeline
```

---

# Build Flow

```text
GitHub
     ↓

Controller
     ↓

Agent
     ↓

Build
```

Controller:

```text
Schedules Job
```

Agent:

```text
Executes Job
```

---

# Why Use Agents?

Without Agents:

```text
Controller runs everything
```

Problems:

```text
High CPU Usage

High Memory Usage

Single Point of Failure

Slow Builds
```

---

# With Agents

```text
Controller
      ↓
Agent 1

Controller
      ↓
Agent 2

Controller
      ↓
Agent 3
```

Benefits:

```text
Distributed Builds

Scalable

Faster

Reliable
```

---

# Our Docker Build Problem

Pipeline:

```groovy
sh '''
docker build -t portfolio-service:latest .
'''
```

Error:

```text
docker: not found
```

Reason:

```text
Controller Container
lacks Docker access.
```

---

# Solutions

## Solution 1

Install Docker inside Jenkins.

```text
Not Recommended
```

---

## Solution 2

Use Docker Socket

```bash
-v /var/run/docker.sock:/var/run/docker.sock
```

Allows Jenkins to use host Docker.

---

## Solution 3

Use Docker Agent

```text
Recommended
```

Architecture:

```text
Controller
      ↓
Docker Agent
      ↓
Docker Build
```

---

# Controller Responsibilities

```text
User Authentication

Pipeline Scheduling

Job Configuration

Credentials Management

Agent Management
```

---

# Agent Responsibilities

```text
Source Code Checkout

Compilation

Testing

Docker Build

Deployment
```

---

# Real Enterprise Pipeline

```text
GitHub
    ↓

Jenkins Controller
    ↓

Linux Agent
    ↓

Maven Build
    ↓

Nexus

    ↓

Docker Agent
    ↓

Docker Build

    ↓

Kubernetes Agent
    ↓

Deployment
```

---

# Controller vs Agent

| Controller | Agent |
|------------|--------|
| Schedules Jobs | Executes Jobs |
| Stores Configurations | Performs Builds |
| Manages Credentials | Uses Build Tools |
| Controls Pipelines | Runs Pipelines |

---

# Interview Questions

## What is Jenkins Controller?

The Controller manages Jenkins jobs, users, agents, and scheduling.

---

## What is a Jenkins Agent?

An Agent is a machine that executes Jenkins jobs.

---

## Why are Agents used?

To distribute workloads and improve scalability.

---

## What is a Jenkins Node?

Any machine connected to Jenkins.

---

## What is a Label?

A tag used to route jobs to specific agents.

---

## Why did docker build fail in Jenkins?

Because Jenkins was running inside a container without Docker access.

---

## What is a Workspace?

A directory where Jenkins stores source code and build artifacts.

---

# Commands to Remember

Check Workspace:

```bash
pwd
```

Check Nodes:

```text
Manage Jenkins
      ↓
Nodes
```

Docker Version:

```bash
docker version
```

Check Workspace Location:

```bash
ls /var/jenkins_home/workspace
```

---

# Key Learnings

✅ Jenkins Controller manages jobs

✅ Jenkins Agents execute builds

✅ Nodes represent Jenkins machines

✅ Labels control build placement

✅ Workspaces store build files

✅ Docker build failures often occur due to missing Docker access

✅ Enterprise environments use multiple agents

✅ Controller and Agent architecture improves scalability

---

# Real DevOps Workflow

```text
Developer
      ↓

GitHub
      ↓

Jenkins Controller
      ↓

Linux Agent
      ↓

Maven Build
      ↓

Nexus
      ↓

Docker Agent
      ↓

Docker Build
      ↓

Kubernetes
```

---

## Status

✅ Completed

# Day 22 - Docker Compose

## Objective

Learn how to manage multiple containers using Docker Compose and understand where Docker Compose is used in real-world DevOps environments.

---

# What Problem Does Docker Compose Solve?

Before Docker Compose:

```bash
docker run -d --name prometheus prom/prometheus

docker run -d --name grafana grafana/grafana

docker run -d --name alertmanager prom/alertmanager

docker run -d --name node-exporter prom/node-exporter
```

Managing multiple containers manually becomes difficult.

---

# What is Docker Compose?

Docker Compose is a tool used to define and manage multiple Docker containers using a single YAML file.

With Docker Compose:

```bash
docker compose up -d
```

starts the complete application stack.

---

# Why Docker Compose?

Benefits:

- Manage multiple containers using one file
- Single command deployment
- Centralized configuration
- Easy environment replication
- Simplified troubleshooting

---

# Real-Time Use Cases

## Monitoring Stack

```text
Prometheus
Grafana
Alertmanager
Node Exporter
```

Managed through a single compose file.

---

## Developer Environment

```text
Application
Database
Redis
Kafka
```

Started using one command.

---

## CI/CD Tools

```text
Jenkins
SonarQube
Nexus
```

Frequently deployed using Docker Compose.

---

# Docker Compose Architecture

```text
docker-compose.yml

        ↓

Prometheus

Grafana

Alertmanager

Node Exporter
```

---

# Docker Compose Installation

Verify:

```bash
docker compose version
```

Expected Output:

```text
Docker Compose version v2.x.x
```

---

# Docker Compose File

Example:

```yaml
services:

  prometheus:
    image: prom/prometheus

    ports:
      - "9090:9090"

    volumes:
      - ./prometheus.yml:/etc/prometheus/prometheus.yml

  grafana:
    image: grafana/grafana

    ports:
      - "3000:3000"

  alertmanager:
    image: prom/alertmanager

    ports:
      - "9093:9093"

  node-exporter:
    image: prom/node-exporter

    ports:
      - "9100:9100"
```

---

# Important Components

## services

Defines containers.

Example:

```yaml
services:
```

---

## image

Defines Docker image.

Example:

```yaml
image: prom/prometheus
```

---

## ports

Maps host port to container port.

Example:

```yaml
ports:
  - "9090:9090"
```

---

## volumes

Mounts files or directories.

Example:

```yaml
volumes:
  - ./prometheus.yml:/etc/prometheus/prometheus.yml
```

---

# Common Commands

## Start Stack

```bash
docker compose up -d
```

---

## Stop Stack

```bash
docker compose down
```

---

## Restart Stack

```bash
docker compose restart
```

---

## Check Containers

```bash
docker compose ps
```

---

## View Logs

```bash
docker compose logs
```

---

## Service Logs

```bash
docker compose logs prometheus
```

---

# Real-Time Troubleshooting

## Problem Encountered

Container failed to start:

```text
error mounting

not a directory

Are you trying to mount a directory onto a file?
```

---

# Root Cause Analysis

Docker expected:

```text
File → File
```

But actual path was:

```text
Directory → File
```

---

# Troubleshooting Steps

Check object type:

```bash
ls -ld prometheus.yml
```

Directory:

```text
drwxr-xr-x
```

File:

```text
-rw-r--r--
```

---

# File vs Directory Rules

Valid:

```text
File → File
```

Valid:

```text
Directory → Directory
```

Invalid:

```text
File → Directory
```

Invalid:

```text
Directory → File
```

---

# DevOps Lessons Learned

While deploying the monitoring stack using Docker Compose, container startup failed because Docker expected a configuration file, but a directory existed with the same name.

The issue was identified by analyzing the mount error and verifying file types using:

```bash
ls -ld
```

The incorrect directory was removed and replaced with the required configuration file.

---

# Docker Compose vs Docker Run

## Docker Run

```text
Single Container
```

Example:

```bash
docker run nginx
```

---

## Docker Compose

```text
Multiple Containers
```

Example:

```bash
docker compose up -d
```

---

# Interview Questions

## What is Docker Compose?

Docker Compose is a tool used to define and manage multi-container Docker applications using a single YAML file.

---

## Why use Docker Compose?

Docker Compose simplifies deployment, networking, volume management, and lifecycle management of multiple containers.

---

## Difference between Docker and Docker Compose?

Docker:

```text
Manages individual containers
```

Docker Compose:

```text
Manages multiple containers as a single application stack
```

---

## Where is Docker Compose used in real projects?

Common use cases:

- Monitoring Stack
- Jenkins + Nexus + SonarQube
- Application + Database
- Local Development Environments
- Small and Medium Container Platforms

---

# Learning Outcome

After completing this lab, I gained hands-on experience with:

✅ Multi-container deployments

✅ Docker Compose

✅ Volume Mounting

✅ Monitoring Stack Deployment

✅ Container Troubleshooting

✅ Real-world Docker Operations

---

# Next Topic

Day 23 - Introduction to Kubernetes

Topics:

- Why Docker Compose is not enough
- What is Container Orchestration
- Kubernetes Architecture
- Control Plane
- Worker Nodes
- Pods
- Deployments

# 🚀 DevOps Engineering Journey

Welcome to my DevOps learning and hands-on portfolio repository.

This repository showcases my practical DevOps journey through real-world projects, automation, CI/CD pipelines, containerization, monitoring, and cloud-native technologies.

---

# 👨‍💻 About Me

IT Professional with 6.8 years of experience in Application Support and Production Operations, transitioning into DevOps Engineering.
Skilled in Linux, Unix, SQL, Jenkins, Git, Docker, CI/CD, Maven, Nexus, Prometheus and Grafana.
Passionate about DevOps automation, containerization, cloud technologies and continuous learning.
Building hands-on projects in DevOps, AWS and Kubernetes.

Hands-on experience with:
- Linux
- Git & GitHub
- Maven
- Jenkins
- Nexus
- Docker
- Docker Compose
- Prometheus
- Grafana
- Alertmanager
- AWS
- Terraform
- Kubernetes (Learning)

---

# 🌟 Featured Project: Portfolio Management Platform

Built an end-to-end DevOps project consisting of multiple Spring Boot microservices and a monitoring stack.

## Microservices

- Portfolio Dashboard
- Trade Service
- Client Service
- Risk Engine

The Portfolio Dashboard displays the health status of all microservices from a single UI.

---

## CI/CD Architecture

```text
GitHub
   ↓
Jenkins Controller
   ↓
Jenkins Agent
   ↓
Maven Build
   ↓
Nexus Deploy
   ↓
Docker Build
   ↓
Docker Compose Deploy
```

### Jenkins Pipeline Stages

- Git Checkout
- Maven Build
- Nexus Deploy
- Docker Build
- Docker Compose Deploy

### Deployment Model

```text
Jenkins Controller
        ↓
Jenkins Agent
        ↓
Application Containers
```

- Jenkins Controller manages pipeline execution.
- Builds and deployments run on Agent nodes.
- Application containers run on Agent nodes.

---

## Monitoring & Alerting

Implemented a complete monitoring solution using:

- Spring Boot Actuator
- Prometheus
- Grafana
- Node Exporter
- Alertmanager
- Gmail Notifications

### Monitoring Architecture

```text
Portfolio Services
        ↓
Spring Boot Actuator
        ↓
Prometheus
        ↓
Grafana
        ↓
Alertmanager
        ↓
Gmail Alerts
```

### Monitoring Features

✅ Service Health Monitoring

✅ JVM Metrics Monitoring

✅ Infrastructure Monitoring

✅ CPU & Memory Monitoring

✅ Grafana Dashboards

✅ Prometheus Alert Rules

✅ Gmail Alert Notifications

---

# 🛠 Tech Stack

| Category | Tools |
|-----------|--------|
| OS | Linux (Ubuntu) |
| SCM | Git, GitHub |
| Build Tool | Maven |
| CI/CD | Jenkins |
| Artifact Repository | Nexus |
| Containers | Docker, Docker Compose |
| Monitoring | Prometheus, Grafana, Alertmanager, Node Exporter |
| Cloud | AWS |
| IaC | Terraform |
| Orchestration | Kubernetes (Learning) |

---

# ✅ Learning Progress

## Foundations

- [x] Linux
- [x] Bash Scripting
- [x] Git
- [x] GitHub
- [x] Maven

## CI/CD

- [x] Jenkins
- [x] Jenkins Controller-Agent Setup
- [x] Multi-Module Maven Builds
- [x] Nexus Integration
- [x] Artifact Management

## Containers

- [x] Docker
- [x] Docker Images
- [x] Docker Networking
- [x] Docker Volumes
- [x] Dockerfiles
- [x] Docker Compose

## Monitoring & Observability

- [x] Spring Boot Actuator
- [x] Prometheus
- [x] Grafana
- [x] Node Exporter
- [x] Alertmanager
- [x] Gmail Alerting

---

# 🎯 Current Focus

## Kubernetes

- [ ] Kubernetes Architecture
- [ ] Pods
- [ ] Deployments
- [ ] ReplicaSets
- [ ] Services
- [ ] Namespaces
- [ ] ConfigMaps
- [ ] Secrets
- [ ] Ingress
- [ ] Persistent Volumes
- [ ] Helm

## Cloud & IaC

- [ ] AWS EC2
- [ ] VPC
- [ ] Security Groups
- [ ] Load Balancers
- [ ] Route53
- [ ] Terraform on AWS

## Advanced DevOps

- [ ] Kubernetes Monitoring
- [ ] EFK/ELK Stack
- [ ] Argo CD
- [ ] GitOps
- [ ] AWS EKS

---

# 🎯 Final Architecture Goal

```text
GitHub
    ↓
Jenkins
    ↓
Nexus
    ↓
Docker
    ↓
Kubernetes
    ↓
Prometheus
    ↓
Grafana
    ↓
Alertmanager
    ↓
AWS Cloud
```

---

# 📂 Repository Structure

```text
devops-engineering-journey/
│
├── Linux/
├── Git/
├── Maven/
├── Jenkins/
├── Docker/
├── Monitoring/
├── AWS/
├── Terraform/
├── Kubernetes/
├── Projects/
└── Interview-Notes/
```

---

# 📈 Key Skills Demonstrated

- CI/CD Pipeline Implementation
- Jenkins Controller-Agent Architecture
- Nexus Artifact Management
- Docker Containerization
- Docker Compose Deployments
- Spring Boot Microservices
- Application Monitoring
- Infrastructure Monitoring
- Alerting and Notifications
- Production Troubleshooting
- End-to-End DevOps Automation

---

⭐ This repository is actively maintained as part of my DevOps learning journey and transition into a DevOps Engineer role.

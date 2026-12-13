# Bash Scripting for DevOps Engineers

## Overview

This repository contains my hands-on Bash scripting journey focused on DevOps engineering.

The goal is not only to learn shell scripting syntax but also to automate real-world DevOps tasks such as:

- Linux administration
- Process monitoring
- Service management
- Log analysis
- Backup automation
- Jenkins automation
- Docker operations
- Kubernetes administration
- Health checks
- Troubleshooting production issues

Each day contains theory, commands, practical labs, interview questions, and real-time DevOps use cases.

---

# Learning Objectives

After completing this roadmap, I should be able to:

✅ Write Bash scripts from scratch

✅ Automate repetitive Linux tasks

✅ Create monitoring scripts

✅ Analyze application logs

✅ Troubleshoot production issues

✅ Automate Jenkins deployments

✅ Manage Docker containers using Bash

✅ Perform Kubernetes administrative tasks

✅ Handle DevOps interview scripting questions confidently

---

# Roadmap

## Week 1 - Bash Fundamentals

### Day 01 - Variables and User Input

Topics

- What is Bash
- Shebang
- Variables
- User Input
- Echo command

Practical

- Create user greeting script
- Accept name and environment

File

```text
day01-variables-and-user-input.md
```

---

### Day 02 - Command Line Arguments

Topics

- $0
- $1
- $2
- $#
- $@
- $$

Practical

- Deployment script using arguments

File

```text
day02-command-line-arguments.md
```

---

### Day 03 - If Else Conditions

Topics

- if
- else
- elif
- Comparison operators

Practical

- Number validation
- File existence checker

File

```text
day03-if-else.md
```

---

### Day 04 - Loops

Topics

- for loop
- while loop

Practical

- Print numbers
- Process multiple servers

File

```text
day04-loops.md
```

---

### Day 05 - Functions

Topics

- Functions
- Function arguments
- Return values

Practical

- Deployment functions

File

```text
day05-functions.md
```

---

## Week 2 - Linux Automation

### Day 06 - File Operations

Topics

- Create files
- Remove files
- Copy files
- Move files

Practical

- Backup folder creation

File

```text
day06-file-operations.md
```

---

### Day 07 - Working with Directories

Topics

- mkdir
- cd
- pwd
- find

Practical

- Search logging directories

File

```text
day07-directory-management.md
```

---

### Day 08 - Exit Codes

Topics

- $? variable
- Success and failure codes

Practical

- Check deployment result

File

```text
day08-exit-codes.md
```

---

### Day 09 - Reading Files

Topics

- read
- while loop

Practical

- Read list of servers

File

```text
day09-reading-files.md
```

---

### Day 10 - Cron Jobs

Topics

- crontab
- Scheduling

Practical

- Daily backup job

File

```text
day10-cron-jobs.md
```

---

## Week 3 - DevOps Monitoring Scripts

### Day 11 - Process Monitoring

Topics

- ps
- top
- pgrep

Practical

- Java process monitor

File

```text
day11-process-monitoring.md
```

---

### Day 12 - Disk Monitoring

Topics

- df
- du

Practical

- Disk usage alert

File

```text
day12-disk-monitoring.md
```

---

### Day 13 - Memory Monitoring

Topics

- free -h

Practical

- Memory threshold script

File

```text
day13-memory-monitoring.md
```

---

### Day 14 - CPU Monitoring

Topics

- top
- uptime

Practical

- CPU utilization checker

File

```text
day14-cpu-monitoring.md
```

---

### Day 15 - Service Monitoring

Topics

- systemctl

Practical

- Check nginx service
- Check Jenkins service

File

```text
day15-service-monitoring.md
```

---

## Week 4 - Log Analysis

### Day 16 - Grep

Topics

- grep
- grep -i
- grep -v

Practical

- Search errors in logs

File

```text
day16-grep.md
```

---

### Day 17 - Sed

Topics

- sed replace
- sed delete

Practical

- Modify configuration files

File

```text
day17-sed.md
```

---

### Day 18 - Awk

Topics

- awk columns
- filtering

Practical

- Analyze log files

File

```text
day18-awk.md
```

---

### Day 19 - Tail and Head

Topics

- tail
- head

Practical

- Application troubleshooting

File

```text
day19-tail-and-head.md
```

---

### Day 20 - Production Log Analysis

Practical

- Spring Boot logs
- Jenkins logs
- Docker logs

File

```text
day20-production-log-analysis.md
```

---

## Week 5 - Docker Automation

### Day 21 - Docker Basics with Bash

Practical

- List containers
- Start container
- Stop container

File

```text
day21-docker-basic-automation.md
```

---

### Day 22 - Docker Monitoring Script

Practical

- Container health checker

File

```text
day22-docker-monitoring.md
```

---

### Day 23 - Docker Cleanup Script

Practical

- Remove stopped containers
- Remove dangling images

File

```text
day23-docker-cleanup.md
```

---

### Day 24 - Automated Docker Deployment

Practical

- Pull image
- Run container
- Verify health

File

```text
day24-docker-deployment.md
```

---

### Day 25 - Portfolio Application Monitoring

Practical

- Monitor portfolio-service
- Monitor trade-service
- Monitor client-service
- Monitor risk-engine

File

```text
day25-portfolio-monitoring.md
```

---

## Week 6 - Kubernetes Automation

### Day 26 - Pod Monitoring

File

```text
day26-kubernetes-pod-monitoring.md
```

---

### Day 27 - Deployment Monitoring

File

```text
day27-kubernetes-deployment-monitoring.md
```

---

### Day 28 - Automated Rollout Checker

File

```text
day28-rollout-monitoring.md
```

---

### Day 29 - Namespace Automation

File

```text
day29-namespace-automation.md
```

---

### Day 30 - Kubernetes Troubleshooting Scripts

File

```text
day30-kubernetes-troubleshooting.md
```

---

## Final DevOps Projects

### Project 1

Linux Server Health Dashboard Script

Features

- CPU Monitoring
- Memory Monitoring
- Disk Monitoring
- Service Monitoring

---

### Project 2

Docker Monitoring Solution

Features

- Container Health Checks
- Auto Restart
- Logging

---

### Project 3

Portfolio Management Monitoring Suite

Features

- Trade Service Check
- Client Service Check
- Risk Engine Check
- Portfolio Service Check
- Email Alerts

---

## Interview Preparation

Common Questions

- What is Shebang?
- Difference between $* and $@?
- What is exit code?
- Difference between grep sed awk?
- How do you monitor services in Linux?
- How do you analyze logs?
- How do you automate deployments?
- How do you monitor Docker containers?
- How do you monitor Kubernetes pods?

---

## Expected Outcome

By the end of this roadmap I should be able to:

- Build Bash scripts from scratch
- Automate deployment activities
- Troubleshoot production issues
- Monitor Linux servers
- Manage containers
- Support Kubernetes environments
- Answer Bash scripting interview questions confidently


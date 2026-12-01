# 🚀 Maven Day 14 - Jenkins Pipeline and Nexus Deployment

## Objective

Learn how to automate Maven builds and Nexus deployments using Jenkins Pipelines.

Topics Covered:

- Jenkins Pipeline
- Pipeline as Code
- Jenkinsfile
- GitHub Integration
- Maven Build Stage
- Nexus Deployment Stage
- Pipeline Troubleshooting
- CI Pipeline Workflow

---

# Why Pipelines?

Before Pipelines:

```text
Jenkins UI
    ↓
Manual Configuration
    ↓
Freestyle Jobs
```

Problems:

```text
Difficult to Maintain

Not Easily Version Controlled

Configuration Stored in Jenkins
```

---

# Pipeline as Code

With Pipelines:

```text
GitHub
     ↓

Jenkinsfile
     ↓

Pipeline Execution
```

Benefits:

```text
Version Controlled

Repeatable

Auditable

Easy to Share

Easy to Recreate
```

---

# Freestyle vs Pipeline

| Freestyle Job | Pipeline Job |
|---------------|--------------|
| UI Based | Code Based |
| Manual Configuration | Stored in Source Control |
| Hard to Track Changes | Version Controlled |
| Less Flexible | Highly Flexible |

---

# What is a Jenkinsfile?

A Jenkinsfile is a text file that defines a complete CI/CD pipeline.

Location:

```text
portfolio-management-platform/

└── Jenkinsfile
```

---

# Basic Pipeline Structure

```groovy
pipeline {

    agent any

    stages {

        stage('Build') {

            steps {

                echo 'Building Application'

            }

        }

    }

}
```

---

# Pipeline Components

## agent

```groovy
agent any
```

Meaning:

```text
Run pipeline on any available Jenkins node.
```

---

## stages

```groovy
stages {

}
```

Purpose:

```text
Organize CI/CD workflow into logical stages.
```

---

## stage

Example:

```groovy
stage('Build')
```

Purpose:

```text
Represents one step of the pipeline.
```

---

## steps

Example:

```groovy
steps {

    sh 'mvn clean package'

}
```

Purpose:

```text
Execute actions inside a stage.
```

---

# Tools Configuration

Jenkins Tools:

```text
Manage Jenkins
      ↓
Tools
      ↓
Maven Installations
```

Configuration:

```text
Name:
Maven3

Version:
3.10.2
```

---

# Maven Pipeline

```groovy
pipeline {

    agent any

    tools {
        maven 'Maven3'
    }

    stages {

        stage('Build') {

            steps {

                sh '''
                mvn clean package
                '''

            }

        }

    }

}
```

---

# GitHub Integration

Repository:

```text
https://github.com/Utkarsh830devops/devops-engineering-journey.git
```

Pipeline Checkout:

```groovy
stage('Checkout') {

    steps {

        git branch: 'main',
            url: 'https://github.com/Utkarsh830devops/devops-engineering-journey.git'

    }

}
```

Purpose:

```text
Downloads source code from GitHub.
```

---

# Real Project Structure

Repository Root:

```text
devops-engineering-journey
```

Project Location:

```text
projects/

└── portfolio-management-platform
    ├── pom.xml
    └── services
```

---

# Maven Build Command

Since pom.xml is not at repository root:

```bash
mvn -f projects/portfolio-management-platform/pom.xml clean package
```

Purpose:

```text
Execute Maven using specified POM file.
```

---

# Build Stage

```groovy
stage('Build') {

    steps {

        sh '''
        mvn -f projects/portfolio-management-platform/pom.xml clean package
        '''

    }

}
```

Expected Result:

```text
BUILD SUCCESS
```

---

# Nexus Deployment

Manual Command:

```bash
mvn deploy
```

Pipeline Command:

```groovy
stage('Deploy To Nexus') {

    steps {

        sh '''
        mvn -f projects/portfolio-management-platform/pom.xml clean deploy
        '''

    }

}
```

Purpose:

```text
Build artifact

Upload artifact

Store artifact in Nexus
```

---

# Complete Pipeline

```groovy
pipeline {

    agent any

    tools {

        maven 'Maven3'

    }

    stages {

        stage('Checkout') {

            steps {

                git branch: 'main',
                url: 'https://github.com/Utkarsh830devops/devops-engineering-journey.git'

            }

        }

        stage('Build') {

            steps {

                sh '''
                mvn -f projects/portfolio-management-platform/pom.xml clean package
                '''

            }

        }

        stage('Deploy To Nexus') {

            steps {

                sh '''
                mvn -f projects/portfolio-management-platform/pom.xml clean deploy
                '''

            }

        }

    }

}
```

---

# Nexus Authentication Problem

Error:

```text
HTTP 401 Unauthorized
```

Cause:

```text
settings.xml missing inside Jenkins environment.
```

Solution:

```text
Configure Nexus credentials
inside Jenkins environment.
```

---

# Common Pipeline Issues

## POM Not Found

Error:

```text
There is no POM in this directory
```

Solution:

```bash
mvn -f projects/portfolio-management-platform/pom.xml clean package
```

---

## Module Not Found

Error:

```text
Could not find selected project in reactor
```

Cause:

```text
Incorrect module path.
```

---

## Maven Not Found

Error:

```text
mvn: command not found
```

Cause:

```text
Maven not configured in Jenkins.
```

Solution:

```text
Configure Maven under Jenkins Tools.
```

---

## Nexus Authentication Failed

Error:

```text
401 Unauthorized
```

Solution:

```text
Verify credentials in settings.xml.
```

---

# Real CI Pipeline

```text
GitHub
    ↓

Jenkins

    ↓

Checkout

    ↓

Maven Build

    ↓

Nexus Deploy
```

---

# Jenkins Workspace

Workspace Example:

```text
/var/jenkins_home/workspace/
```

Purpose:

```text
Stores checked-out source code.
```

---

# Why Use Pipelines?

Benefits:

```text
Stored in Git

Version Controlled

Reviewable

Repeatable

Automated
```

---

# Interview Questions

## What is a Jenkins Pipeline?

A Jenkins Pipeline is a CI/CD workflow defined as code using a Jenkinsfile.

---

## What is Pipeline as Code?

Defining the entire CI/CD process in source-controlled code.

---

## Why do we use Jenkinsfile?

To version control and automate the build pipeline.

---

## What does agent any mean?

The pipeline can run on any available Jenkins node.

---

## How do you execute Maven from a specific POM?

```bash
mvn -f path/to/pom.xml clean package
```

---

## How do you deploy artifacts to Nexus?

```bash
mvn deploy
```

or through Jenkins Pipeline:

```groovy
sh 'mvn deploy'
```

---

# Commands to Remember

Build:

```bash
mvn clean package
```

Build with POM Path:

```bash
mvn -f projects/portfolio-management-platform/pom.xml clean package
```

Deploy:

```bash
mvn -f projects/portfolio-management-platform/pom.xml clean deploy
```

---

# Key Learnings

✅ Created Jenkins Pipeline

✅ Integrated GitHub with Jenkins

✅ Executed Maven builds through Pipeline

✅ Deployed artifacts to Nexus

✅ Learned Pipeline as Code

✅ Used Jenkinsfile

✅ Troubleshot Maven and Nexus issues

✅ Built a real CI workflow

---

# Real Enterprise Flow

```text
Developer
      ↓

GitHub
      ↓

Jenkins Pipeline
      ↓

Maven Build
      ↓

Nexus Repository
```

---

## Status

✅ Completed


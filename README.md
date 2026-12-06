# jeenkinsEndOfCourse-sharedLibrary
# Jenkins Shared Library

A reusable Jenkins Shared Library designed to simplify and standardize CI/CD pipelines by moving common pipeline logic into reusable Groovy functions.

This project is part of my DevOps learning journey, where I am practicing Jenkins automation, CI/CD pipeline development, Docker image building, and deployment workflows.

## Project Overview

Instead of writing the same pipeline logic repeatedly inside a Jenkinsfile, this Shared Library provides reusable functions that can be called directly from Jenkins pipelines.

The library supports the following CI/CD tasks:

- Incrementing the application version.
- Running application tests.
- Building and pushing Docker images to Docker Hub.
- Committing version updates back to GitHub.

## Repository Structure

```text
jenkins-shared-library/
│
├── vars/
│   ├── incrementVersion.groovy
│   ├── runTests.groovy
│   ├── buildAndPushDockerImage.groovy
│   └── commitVersionUpdate.groovy
│
└── README.md
```

## Shared Library Functions

| Function | Description |
|---|---|
| `incrementVersion()` | Increments the application minor version and generates a Docker image tag. |
| `runTests()` | Installs application dependencies and executes tests. |
| `buildAndPushDockerImage()` | Builds a Docker image and pushes it to Docker Hub. |
| `commitVersionUpdate()` | Commits the updated application version and pushes the changes to GitHub. |

Each function is implemented in its own Groovy file inside the `vars/` directory and exposes a `call()` method.

## Jenkins Configuration

To use this Shared Library in Jenkins:

1. Open **Manage Jenkins**.
2. Navigate to **System**.
3. Find **Global Pipeline Libraries**.
4. Add a new library with the following configuration:

| Setting | Value |
|---|---|
| Name | `jenkins-shared-library` |
| Default version | `main` |
| Retrieval method | Modern SCM |
| SCM | Git |
| Repository URL | `https://github.com/Ntumnyuy-AWS/jenkins-shared-library.git` |

Save the configuration.

## Required Jenkins Plugins and Tools

Ensure Jenkins has the following installed and configured:

- Pipeline
- Pipeline Utility Steps
- Git
- Credentials Binding
- NodeJS

Configure the NodeJS installation with the name:

`node`

Configure the following Jenkins credentials:

| Credentials ID | Purpose |
|---|---|
| `docker-credentials` | Docker Hub authentication |
| `github-credentials` | GitHub repository authentication |

The Jenkins agent must also have Docker available and be able to communicate with a
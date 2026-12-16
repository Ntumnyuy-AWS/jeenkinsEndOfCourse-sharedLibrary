# jeenkinsEndOfCourse-sharedLibrary

A reusable Jenkins Shared Library for the **jenkinsEndOfCourse-exercisetwn** Node.js application. It moves common CI pipeline tasks into Groovy functions so the application's `Jenkinsfile` can stay shorter, easier to read, and easier to maintain.

This repository is part of my hands-on DevOps learning journey with Jenkins, Docker, GitHub, and CI/CD automation.

## Related application repository

[ Ntumnyuy-AWS/jenkinsEndOfCourse-exercisetwn ](https://github.com/Ntumnyuy-AWS/jenkinsEndOfCourse-exercisetwn)

The application is a Node.js/Express project that listens on port `3000`.

## What the library currently does

The library currently provides functions to:

- Increment the application's minor version and create a build-specific image tag.
- Install Node.js dependencies and run the Jest tests.
- Build a Docker image and push it to Docker Hub.
- Commit the updated `app/package.json` to the application's `main` branch.

**Deployment note:** An EC2 deployment function is not currently present in this repository. EC2 deployment will be documented here after the deployment helper has been implemented and tested.

## Repository structure

```text
jeenkinsEndOfCourse-sharedLibrary/
├── vars/
│   ├── incrementVersion.groovy
│   ├── runTests.groovy
│   ├── buildAndPushDockerImage.groovy
│   └── commitVersionUpdate.groovy
└── README.md
```

Each file in `vars/` exposes a function through its `call()` method, allowing Jenkins pipelines to invoke it by filename (without the `.groovy` extension).

## Available functions

| Function | What it does |
|---|---|
| `incrementVersion()` | Runs `npm version minor --no-git-tag-version` in `app/`, reads the updated version, and sets `IMAGE_NAME` to `<version>-<BUILD_NUMBER>`. |
| `runTests()` | Runs `npm install` and `npm run test` from the application's `app/` directory. |
| `buildAndPushDockerImage()` | Builds `nsairun/myapp:<IMAGE_NAME>` from the repository root, logs in to Docker Hub using Jenkins credentials, and pushes the image. |
| `commitVersionUpdate()` | Commits `app/package.json` and pushes the change to the application's `main` branch. |

### Image tagging

The version function reads the application version from `app/package.json` after incrementing the minor version. It then combines that version with the Jenkins build number.

For example, a version and build number may produce a tag such as:

```text
1.2.0-13
```

The Docker image is published as:

```text
nsairun/myapp:1.2.0-13
```

The actual tag is generated during each Jenkins build.

## Configure the library in Jenkins

Add this repository as a **Global Pipeline Library**:

1. Open **Manage Jenkins**.
2. Go to **System**.
3. Find **Global Pipeline Libraries**.
4. Add or configure the library using the values below.

| Setting | Value |
|---|---|
| Name | `jenkins-shared-library` |
| Default version | `main` |
| Retrieval method | Modern SCM |
| SCM | Git |
| Repository URL | `https://github.com/Ntumnyuy-AWS/jeenkinsEndOfCourse-sharedLibrary.git` |

The library name must match the name used by the application's `Jenkinsfile` in its `@Library(...)` annotation.

## Jenkins prerequisites

Ensure the Jenkins controller/agent has the required plugins and tools:

- Pipeline
- Git
- Pipeline Utility Steps (for `readJSON`)
- Credentials Binding
- NodeJS

Configure a NodeJS installation named:

```text
node
```

The agent executing the pipeline must have Docker installed and access to the Docker daemon.

## Jenkins credentials

Create these credentials in **Manage Jenkins → Credentials**:

| Credentials ID | Type / purpose |
|---|---|
| `docker-credentials` | Username/password credential for Docker Hub authentication. |
| `github-credentials` | Git username/password or supported GitHub token credential used for authenticated Git pushes. |

The IDs must match the IDs referenced in the Groovy functions. Do not put passwords, tokens, or private keys in source code or in the `Jenkinsfile`.

## Example Jenkinsfile usage

The application pipeline can load the library and call its functions like this:

```groovy
@Library('jenkins-shared-library') _

pipeline {
    agent any

    tools {
        nodejs 'node'
    }

    stages {
        stage('Increment Version') {
            steps {
                incrementVersion()
            }
        }

        stage('Run Tests') {
            steps {
                runTests()
            }
        }

        stage('Build and Push Docker Image') {
            steps {
                buildAndPushDockerImage()
            }
        }

        stage('Commit Version Update') {
            steps {
                commitVersionUpdate()
            }
        }
    }
}
```

This is an illustrative outline of the current library calls. Keep the actual application's `Jenkinsfile` as the source of truth for its complete pipeline and stage order.

## Important implementation details

- The functions expect the application repository to be checked out into the Jenkins workspace.
- The application source and `Dockerfile` are expected in the layout used by the related application repository. The Docker build runs from the repository root.
- `incrementVersion()` and `runTests()` operate inside the `app/` directory.
- `buildAndPushDockerImage()` currently publishes to the Docker Hub repository `nsairun/myapp`.
- `commitVersionUpdate()` currently pushes to `main` of `Ntumnyuy-AWS/jenkinsEndOfCourse-exercisetwn`. If the target repository or branch changes, update the helper deliberately.

---

This library is maintained as a learning project and will evolve as additional CI/CD capabilities, including EC2 deployment, are implemented and verified.

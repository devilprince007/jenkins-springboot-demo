# Jenkins Spring Boot Demo

A small Java 21 / Spring Boot application for learning Jenkins CI with a Git repository.

## Requirements

- JDK 21
- Maven 3.6.3 or newer
- Git

## Run locally

```bash
mvn clean test
mvn clean package
java -jar target/jenkins-springboot-demo-1.0.0.jar
```

Try these endpoints:

- http://localhost:8080/api/hello
- http://localhost:8080/api/status

## Push to GitHub

Create an empty GitHub repository, then run these commands from this project directory:

```bash
git init
git add .
git commit -m "Initial Spring Boot Jenkins demo"
git branch -M main
git remote add origin https://github.com/YOUR_USERNAME/YOUR_REPOSITORY.git
git push -u origin main
```

Replace the remote URL with your own repository URL.

## Configure Jenkins

1. Install/configure JDK 21 in **Manage Jenkins → Tools** and give it the name `JDK21`.
2. Configure Maven and give it the name `Maven3`.
3. Create a **Pipeline** job.
4. Select **Pipeline script from SCM**.
5. Select **Git**, enter your repository URL and credentials if required.
6. Set branch to `*/main` and Script Path to `Jenkinsfile`.
7. Save and select **Build Now**.

The Jenkinsfile uses Unix shell commands (`sh`), suitable for a Linux Jenkins agent. If your agent runs Windows, replace `sh` with `bat`.

## Pipeline stages

- Checkout: gets source code from Git.
- Build: compiles the application.
- Test: runs JUnit tests.
- Package: creates the executable Spring Boot JAR.
- Post actions: publishes JUnit test results and archives the JAR.

> The tool names `JDK21` and `Maven3` in the Jenkinsfile must exactly match the names configured in Jenkins. If Maven is installed directly on the agent and not configured as a Jenkins tool, remove the `tools` Maven entry and ensure `mvn` is on the agent's PATH.

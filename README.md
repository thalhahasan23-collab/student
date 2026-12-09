# Student Management System

A simple Java console program that prints a student's details and determines a pass/fail result. Maven is used to build the project and run JUnit tests.

## Requirements

- Java 21
- Apache Maven 3.9 or newer

## Run

```bash
mvn compile
mvn exec:java -Dexec.mainClass=studentmanagement
```

## Test

```bash
mvn test
```

The minimum pass mark is 50. Marks from 50 upward return `PASS`; marks below 50 return `FAIL`.

## Jenkins

The `Jenkinsfile` runs `mvn -B clean verify` on a Windows Jenkins agent, publishes the JUnit test results, and archives the built JAR.

1. In **Manage Jenkins > Tools**, configure a JDK installation named `JDK21` (Java 21) and a Maven installation named `Maven` (Maven 3.9 or newer).
2. Create a **Pipeline** job and select **Pipeline script from SCM**.
3. Choose **Git**, set the repository URL to `https://github.com/thalhahasan23-collab/student.git`, set the branch to `*/main`, and keep the script path as `Jenkinsfile`.
4. Save the job and select **Build Now**. The build requires a Windows agent because the pipeline uses the `bat` step.

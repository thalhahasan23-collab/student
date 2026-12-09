# Student Management System

A Java 21 console application that displays a student's details and reports whether the student passed. Marks of 50 or more are a pass.

## Requirements

- Java JDK 21
- Git
- Apache Maven

## Build, test and run

Run these commands from the project directory:

```bat
mvn clean test
mvn clean package
java -cp target/classes StudentManagement
```

The console program displays three sample student records, including marks and results. The tests cover passing marks, failing marks, the minimum passing mark, and displaying multiple records. A successful package build creates `target/StudentManagement-1.0.jar`.

## GitHub

This project is hosted at [thalhahasan23-collab/student](https://github.com/thalhahasan23-collab/student). The repository is public, so Jenkins can check it out without GitHub credentials.

## Jenkins Freestyle job

The lab's `StudentManagement-Build` job uses a Windows Jenkins agent.

1. In **Manage Jenkins > Tools** (or **Global Tool Configuration**), configure Git as `Git` with executable `C:\Program Files\Git\bin\git.exe` and Maven as `Maven` with Maven home `C:\Program Files\apache\maven`.
2. Set the system `JAVA_HOME` to `C:\Program Files\Java\jdk-21.0.12.1` and add `%JAVA_HOME%\bin` to the system `PATH`, ahead of any JRE-only Java path. Keep Maven's `C:\Program Files\apache\maven\bin` on the system `PATH`. Restart the Jenkins service if environment variables were changed after Jenkins was installed.
3. Select **New Item**, enter `StudentManagement-Build`, choose **Freestyle project**, and select **OK**.
4. Under **Source Code Management**, select **Git**. Set the repository URL to `https://github.com/thalhahasan23-collab/student.git` and the branch specifier to `*/main`. Leave credentials unset.
5. Add these three **Execute Windows batch command** build steps, in order:

   ```bat
   mvn clean test
   ```

   ```bat
   mvn package
   ```

   ```bat
   java -cp target/classes StudentManagement
   ```

6. Add the **Archive the artifacts** post-build action with `target/*.jar`, save, and choose **Build Now**.
7. Check the build's **Console Output** for three passing tests and the student result, and check **Build Artifacts** for `StudentManagement-1.0.jar`.

The repository also includes a `Jenkinsfile` for running the same Maven verification as a Pipeline job.

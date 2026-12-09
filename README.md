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

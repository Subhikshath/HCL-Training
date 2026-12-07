# Assignment 4: Maven, IDE, and Debugging

## Student Details
- Name: [Enter name]
- Roll number: [Enter roll number]
- Class/section: [Enter class and section]

## Problem Statement
Build a standard Maven Java project, add an external dependency, execute Maven lifecycle phases, debug a logical defect, and inspect a representative stack trace.

## Approach and Implementation
- Java 17 source is organized under `src/main/java`; JUnit tests are under `src/test/java`.
- JUnit Jupiter 5.11.4 is the external dependency. It is used to express and run repeatable automated assertions; it is test-scoped and is not included in the application runtime.
- `StudentManagement4.countPassedStudents` counts students whose marks meet the inclusive 50.0 pass threshold.
- See [debugging-report.md](docs/debugging-report.md) for the defect, breakpoint/variable evidence, correction, and stack-trace analysis.

## Maven Commands
Run from this project directory:
```powershell
mvn compile
mvn test
mvn package
```

## Output and Test Evidence
The test checks marks exactly at 50.0, above 50.0, and below 50.0. The expected final result is `Tests run: 1, Failures: 0, Errors: 0, Skipped: 0`. Run the application with the Java debugger or from `target/classes`; expected output:
```text
Students passed (minimum 50.0): 2
```

Verified with `mvn clean compile test package`: `BUILD SUCCESS`, 1 test passed, and `target/student-management-assignment4-1.0-SNAPSHOT.jar` was created. Running `java -cp target/classes org.example.StudentManagement4` printed:
```text
Students passed (minimum 50.0): 2
```

The first test run intentionally failed before the fix (`expected: <2> but was: <1>`). The corrected implementation passed the same test. Maven test reports are generated under `target/surefire-reports/`.

## Learning Reflection
Boundary conditions need explicit tests because a strict comparison can look reasonable while excluding values that the requirement includes. A breakpoint makes the current input and threshold visible; comparing those values with the predicate explains the result. Maven keeps compilation, test execution, and packaging repeatable.
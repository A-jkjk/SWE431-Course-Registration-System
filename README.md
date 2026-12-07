# SWE431 – Course Registration System

**Altınbaş University**  
Software Testing and Validation – Group Project

## 1. Project Overview

This project implements a course registration system in Java. Its main objective is to apply software testing and validation techniques using JUnit 5.

The system includes student ID and course code validation, enrollment eligibility, course capacity, duplicate enrollment prevention, course withdrawal, and waitlist management.

## 2. Group Members

| Student Name | Student ID | Responsibility |
|---|---|---|
| Abdulrahman Birecikli | 220513508 | Student ID and course code validation |
| Maymouna Salameh | 230513607 | Enrollment eligibility and prerequisites |
| Mohammed Salem Ekeibed | 220513033 | Course capacity and duplicate enrollment |
| Bisan Ibrahim | 220513038 | Course withdrawal |
| Deya Eddin Ghanem | 220513098 | Waitlist and promotion |

## 3. Technologies

- Java 21 JDK (Java 17 compilation target)
- JUnit 5
- Apache Maven
- JaCoCo
- Git and GitHub
- Visual Studio Code

## 4. Setup

Install the following software:

- Java JDK 21
- Apache Maven
- Git
- Visual Studio Code
- Extension Pack for Java by Microsoft

JUnit 5 and JaCoCo dependencies are managed automatically through Maven.

## 5. Project Structure

- `src/main/java/registration/` — Java source code.
- `src/test/java/registration/` — JUnit test files.
- `docs/` — Project requirements and testing documentation.
- `pom.xml` — Maven configuration.
- `target/` — Automatically generated build and testing output.

## 6. Member Responsibilities

| Member | Source File | Test File |
|---|---|---|
| Abdulrahman | InputValidator.java | InputValidatorTest.java |
| Maymouna | EligibilityService.java | EligibilityServiceTest.java |
| Mohammed | EnrollmentService.java | EnrollmentServiceTest.java |
| Bisan | WithdrawalService.java | WithdrawalServiceTest.java |
| Deya | WaitlistService.java | WaitlistServiceTest.java |

Additional documentation responsibilities:

- Maymouna: DecisionTable.md
- Mohammed: ControlFlowGraph.md
- Deya: RegressionTesting.md
- All members: TestDesign.md and Contributions.md

## 7. Git Branches

| Member | Branch |
|---|---|
| Abdulrahman | feature/validation |
| Maymouna | feature/eligibility |
| Mohammed | feature/capacity |
| Bisan | feature/withdrawal |
| Deya | feature/waitlist |

Each member should implement and test their assigned functionality on their own branch before merging into the main branch.

## 8. Development Guidelines

- Keep the existing package name `registration`.
- Do not change shared class names or method signatures without group agreement.
- Use the existing Student, Course, RegistrationSystem and EnrollmentResult classes.
- Use Student.id() to identify students.
- Supply non-null Student and Course objects and prerequisite sets.
- Course snapshots are read-only.
- Services within the registration package manage the enrollment set and FIFO waitlist.
- RegistrationSystem handles input validation and eligibility before delegating enrollment.
- EnrollmentService delegates full-course requests to WaitlistService.
- WithdrawalService delegates automatic promotion to WaitlistService.
- Direct service tests should use valid inputs unless testing input validation.
- Do not manually modify or commit the generated target directory.

## 9. Running Tests

Compile the project:

    mvn clean compile

Run all JUnit tests:

    mvn clean test

Run an individual test class:

    mvn "-Dtest=InputValidatorTest" test

Generate the coverage report:

    mvn clean verify

JUnit test results:

    target/surefire-reports/

JaCoCo coverage report:

    target/site/jacoco/index.html

## 10. Testing Requirements

- At least 20 distinct JUnit test invocations.
- At least four test invocations per member.
- Valid, invalid and boundary test cases.
- Parameterized testing.
- Exception assertions.
- Enrollment decision table.
- Control flow graph and cyclomatic complexity.
- Independent basis paths mapped to feasible tests.
- Regression testing before and after a defect fix.
- Code coverage report.
- Documentation of actual test results and individual contributions.

## 11. Project Status

The shared project foundation has been prepared. Individual functionality, JUnit tests and testing documentation are under development.

The final system will be integrated and verified after all five members complete their assigned contributions.
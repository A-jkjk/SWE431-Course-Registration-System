# Planned responsibilities

This is a plan, not a record of completed work. Record actual contributions, test results and commit IDs after implementation.

| Member | ID | Branch | Source/test class |
|---|---|---|---|
| Abdulrahman Birecikli | 220513508 | feature/validation | InputValidator |
| Maymouna Salameh | 230513607 | feature/eligibility | EligibilityService |
| Mohammed Salem Ekeibed | 220513033 | feature/capacity | EnrollmentService |
| Bisan Ibrahim | 220513038 | feature/withdrawal | WithdrawalService |
| Deya Eddin Ghanem | 220513098 | feature/waitlist | WaitlistService |

## Member 1 – Abdulrahman Birecikli (220513508)

**Responsibility:** Student ID and course code validation.

**Completed contributions:**

- Prepared the shared Java project structure.
- Created the GitHub repository and uploaded the initial project files.
- Implemented student ID and course code validation with AI assistance.
- Implemented 15 JUnit 5 test invocations.
- Applied Equivalence Class Partitioning (ECP).
- Applied Boundary Value Analysis (BVA).
- Used parameterized tests and exception assertions.
- Executed all 15 tests successfully.
- Generated and reviewed the JaCoCo coverage report.
- Documented test cases, expected results, actual results and justifications in TestDesign.md.

### Test Results

| Metric | Result |
|---|---|
| Total tests | 15 |
| Passed | 15 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Instruction coverage | 100% |
| Branch coverage | 100% |
| Line coverage | 100% |
| Method coverage | 100% |

Coverage results apply to the InputValidator class.


## Member 4 – Bisan Ibrahim (220513038)

**Responsibility:** Course withdrawal functionality.

**Completed contributions:**

- Implemented the `WithdrawalService` class.
- Implemented student withdrawal from course enrollment.
- Implemented automatic promotion of the next waiting student after a successful withdrawal.
- Implemented handling for students who are not enrolled, returning false without changing the course state.
- Implemented 5 JUnit 5 test invocations.
- Tested successful withdrawal.
- Tested withdrawal when the student is not enrolled.
- Tested withdrawal of the last enrolled student.
- Tested repeated withdrawal.
- Tested waitlist promotion after withdrawal.
- Executed the Maven test suite successfully.
- Committed and pushed the implementation to GitHub.

### Test Results

| Metric | Result |
|---|---|
| WithdrawalService tests | 5 |
| Passed | 5 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Project total tests | 20 |
| Project build | BUILD SUCCESS |

### Git Contribution

| Metric | Result |
|---|---|
| Branch | `feature/withdrawal` |
| Commit ID | `805c75d` |
| Pull Request | #6 |
| Source class | WithdrawalService |
| Test class | WithdrawalServiceTest |


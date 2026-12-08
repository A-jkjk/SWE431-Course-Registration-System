# Planned responsibilities

The following table defines the planned responsibilities of each group member. Actual contributions, testing results and coverage results are documented below.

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

## Member 3 – Mohammed Salem Ekeibed (220513033)

**Responsibility:** Course capacity, successful enrolment and duplicate enrolment.

**Completed contributions:**

- Implemented `EnrollmentService.enrollEligible`, covering the capacity check, duplicate-seat and duplicate-queue guards, and delegation of a full course to `WaitlistService`.
- Kept every shared class name, method signature and return type unchanged, and modified no file belonging to another member.
- Implemented 8 JUnit 5 invocations in `EnrollmentServiceTest`, of which 7 executed and passed during initial testing.
- Applied Equivalence Class Partitioning across the free-seat, full-course and duplicate classes.
- Applied Boundary Value Analysis on both sides of the capacity boundary, at `availableSeats()` of 1 and 0.
- Used a parameterized test for invalid course capacities and exception assertions for rejected cases.
- Asserted the resulting enrolment set, remaining seats and waitlist queue to verify expected state changes and ensure rejected requests leave system state unchanged.
- Executed the tests and recorded the actual results; raw Surefire output is kept in `docs/evidence/capacity/`.
- Generated the JaCoCo coverage report and saved it to `docs/evidence/capacity/coverage/`.
- Produced `ControlFlowGraph.md`, including the control flow graph of `enrollEligible`, cyclomatic complexity calculations, five independent basis paths and their mapping to test cases.
- Identified one infeasible basis path and documented why it is unreachable through the public method.
- Documented the effect of exception-related execution on the measured JaCoCo coverage.
- Documented the test cases, expected results, actual results and justifications in `TestDesign.md`.

### Initial Test Results

| Metric | Result |
|---|---|
| Total declared invocations | 8 |
| Executed | 7 |
| Passed | 7 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 1 |
| Instruction coverage | 76.7% |
| Branch coverage | 62.5% |
| Line coverage | 75.0% |
| Method coverage | 100% |

Coverage results apply to the `EnrollmentService` class and reflect the initial testing phase before integration with the completed `WaitlistService`.

### Integration Follow-up

During initial testing, `EnrollmentService` depended on the unfinished `WaitlistService.join` method. Therefore, EN08 (`waitlistsStudentWhenCourseIsFull`) was temporarily disabled.

The WaitlistService implementation has now been merged into the main branch. The remaining integration tasks are:

- Enable EN08.
- Review and remove or replace the temporary EN05 test (`fullCourseIsDelegatedToTheWaitlistService`) as appropriate.
- Execute the updated test suite.
- Regenerate the JaCoCo coverage report.
- Update the documented test and coverage results based on the actual execution.

## Member 5 – Deya Eddin Ghanem (220513098)

**Responsibility:** Waitlist management functionality.

**Completed contributions:**

- Implemented the WaitlistService class for course registration management.
- Developed waitlist operations and their associated business logic.
- Implemented 6 JUnit 5 test invocations for WaitlistService.
- Tested waitlist functionality using unit tests.
- Executed the complete Maven test suite successfully.
- Updated RegressionTesting.md with regression testing documentation.
- Integrated the implementation with the latest main branch changes.
- Generated and analyzed the JaCoCo coverage report.
- Managed Git version control using the feature/waitlist branch.
- Committed and pushed the implementation to GitHub.
- Created Pull Request #3 for team review, which was successfully merged into main.

### Test Results

| Metric | Result |
|---|---|
| Waitlist tests | 6 |
| Passed | 6 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Total project tests at time of execution | 21 |
| Project build | SUCCESS |

### JaCoCo Coverage Results

| Metric | Coverage |
|---|---|
| Instruction coverage | 80% |
| Branch coverage | 70% |
| Line coverage | 85% |
| Method coverage | 100% |

Coverage results apply specifically to the WaitlistService class.
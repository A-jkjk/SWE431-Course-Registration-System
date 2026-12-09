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
## Member 2 – Maymouna Salameh (230513607)

### Enrollment Eligibility and Prerequisites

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
**Source class:** EligibilityService.java
**Test class:** EligibilityServiceTest.java

Technique: equivalence class partitioning and boundary cases on the number of completed prerequisites.

| Test ID | Prerequisites | Completed courses | Expected result / state | Justification | Actual | Status |
|---|---|---|---|---|---|---|
| EL01 | None | None | Eligible | Boundary: zero prerequisites | Eligible | PASS |
| EL02 | SWE201, SWE301 | SWE201, SWE301 | Eligible | Valid: all completed | Eligible | PASS |
| EL03 | SWE201, SWE301 | SWE201 | Not eligible | Boundary: one missing | Not eligible | PASS |
| EL04 | SWE201, SWE301 | MAT101 | Not eligible | Invalid: none completed | Not eligible | PASS |
| EL05 | SWE201 | None | INELIGIBLE; enrolled list and waitlist empty, 2 seats | Rejection must not change state | As expected | PASS |

Results: 5 tests run, 0 failures, 0 errors, 0 skipped.
### JaCoCo Coverage – EligibilityService

| Metric | Result |
|---|---|
| Instruction coverage | 100% (9/9) |
| Branch coverage | N/A (no branches) |
| Line coverage | 100% (2/2) |
| Method coverage | 100% (2/2) |

## Member 3 – Mohammed Salem Ekeibed (220513033)

**Responsibility:** Course capacity, successful enrolment and duplicate enrolment.

**Completed contributions:**

- Implemented `EnrollmentService.enrollEligible`, covering the capacity check, duplicate-seat and duplicate-queue guards, and delegation of a full course to `WaitlistService`.
- Kept every shared class name, method signature and return type unchanged, and modified no file belonging to another member.
- Implemented 8 JUnit 5 invocations in `EnrollmentServiceTest` during initial testing, of which 7 executed and passed; after integration the suite is 7 invocations, all executing and passing.
- Applied Equivalence Class Partitioning across the free-seat, full-course and duplicate classes.
- Applied Boundary Value Analysis on both sides of the capacity boundary, at `availableSeats()` of 1 and 0.
- Used a parameterized test for invalid course capacities and exception assertions for rejected cases.
- Asserted the resulting enrolment set, remaining seats and waitlist queue to verify expected state changes and ensure rejected requests leave system state unchanged.
- Executed the tests and recorded the actual results; raw Surefire output is kept in `docs/evidence/capacity/`.
- Generated the JaCoCo coverage report and saved it to `docs/evidence/capacity/coverage/`.
- Produced `ControlFlowGraph.md`, including the control flow graph of `enrollEligible`, cyclomatic complexity calculations, five independent basis paths and their mapping to test cases.
- Identified one infeasible basis path and documented why it is unreachable through the public method.
- Established that JaCoCo gives no credit to a block left through a thrown exception, because its probes sit at the end of a basic block, and documented the effect this had on the pre-integration measurement.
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

### Integration Follow-up (completed)

During initial testing, `EnrollmentService` depended on the unfinished `WaitlistService.join` method. EN08 (`waitlistsStudentWhenCourseIsFull`) was therefore annotated `@Disabled`, and a temporary invocation, EN05 (`fullCourseIsDelegatedToTheWaitlistService`), stood in for it by asserting that the delegation itself took place.

`WaitlistService` was merged into main through Pull Request #3. The integration pass on this branch has now been carried out:

- Merged the updated main branch into `feature/capacity`.
- Removed EN05. It could not simply be updated: with `join` implemented, a full course returns `WAITLISTED` instead of throwing, so its `assertThrows` and its unchanged-state assertion would both have failed.
- Removed `@Disabled` from EN08, which now passes and asserts the WAITLISTED outcome and the resulting queue contents.
- Re-checked the infeasible-path argument in `ControlFlowGraph.md` against the delivered `WaitlistService.join` rather than against its earlier contract comment. It holds exactly: `join` refuses only a student who already holds a seat, who is already queued, or whose course still has a free seat, and all three are excluded by the guards in `enrollEligible` before that call is reached.
- Executed `mvn clean verify`: 28 invocations across the suite, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS.
- Regenerated the JaCoCo report and updated `TestDesign.md`, `ControlFlowGraph.md` and this document with the measured results.

The EN0x numbering deliberately skips 5 so that the retired invocation stays traceable.

### Final Test Results

Measured after integration with the completed `WaitlistService`.

| Metric | Result |
|---|---|
| Total invocations | 7 |
| Executed | 7 |
| Passed | 7 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Instruction coverage | 97.7% |
| Branch coverage | 87.5% |
| Line coverage | 91.7% |
| Method coverage | 100% |

Coverage results apply to the `EnrollmentService` class. The one remaining uncovered branch is the false outcome of `WaitlistService.join`, which is unreachable through the public method for the reason given above and is analysed in `ControlFlowGraph.md` sections 7.2 and 8. The pre-integration analysis predicted 87.5% branch coverage once EN08 could be enabled, and the measured result matched that prediction.

### Commits on feature/capacity

| Commit | Change |
|---|---|
| 57905ee | Implement enrollment capacity and duplicate handling |
| b084055 | Add EnrollmentService JUnit tests with actual results |
| d4d3a25 | Add control flow graph and cyclomatic complexity analysis |
| 407db18 | Document enrollment test design and contributions |
| 1271f88 | Merge branch 'main' into feature/capacity (conflict resolution) |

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

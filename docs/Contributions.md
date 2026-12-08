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

## Member 3 – Mohammed Salem Ekeibed (220513033)

**Responsibility:** Course capacity, successful enrolment and duplicate enrolment.

**Branch:** feature/capacity

**Completed contributions:**

- Implemented `EnrollmentService.enrollEligible`, covering the capacity check, the
  duplicate-seat and duplicate-queue guards, and delegation of a full course to
  `WaitlistService`.
- Kept every shared class name, method signature and return type unchanged, and modified no
  file belonging to another member.
- Implemented 8 JUnit 5 invocations in `EnrollmentServiceTest`, of which 7 execute and pass.
- Applied Equivalence Class Partitioning across the free-seat, full-course and duplicate
  classes.
- Applied Boundary Value Analysis on both sides of the capacity boundary, at
  `availableSeats()` of 1 and 0.
- Used a parameterized test for the invalid course capacities and exception assertions for
  the rejected cases.
- Asserted the resulting enrolment set, remaining seats and waitlist queue in every case, so
  that rejected requests are shown to leave system state unchanged.
- Executed the tests and recorded the actual results; raw surefire output is kept in
  `docs/evidence/capacity/`.
- Generated the JaCoCo coverage report and saved it to `docs/evidence/capacity/coverage/`.
- Produced `ControlFlowGraph.md`: the control flow graph of `enrollEligible`, its cyclomatic
  complexity calculated by three formulas, the five independent basis paths, and the mapping
  from each path to the invocation that executes it.
- Identified one basis path that is unreachable through the public method and documented why,
  distinguishing an infeasible branch from an untested one.
- Established that JaCoCo does not credit a block left through a thrown exception, which
  explains one apparently uncovered branch that the tests do execute.
- Documented the test cases, expected results, actual results and justifications in
  `TestDesign.md`.

### Test Results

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

Coverage results apply to the `EnrollmentService` class. Branch coverage is limited by one
branch that is blocked by an outstanding dependency and one that is unreachable by
construction; both are analysed in `ControlFlowGraph.md`.

### Outstanding Dependency

`EnrollmentService` delegates a full course to `WaitlistService.join`, which is owned by
member 5 and is still an unimplemented stub. One invocation, EN08
`waitlistsStudentWhenCourseIsFull`, is therefore annotated `@Disabled`. After
`feature/waitlist` is merged, EN08 must be enabled and EN05
`fullCourseIsDelegatedToTheWaitlistService` removed, which raises branch coverage of the
class to 87.5%. This is the only follow-up action this branch leaves for integration.

### Commits on feature/capacity

| Commit | Change |
|---|---|
| 57905ee | Implement enrollment capacity and duplicate handling |
| b084055 | Add EnrollmentService JUnit tests with actual results |
| d4d3a25 | Add control flow graph and cyclomatic complexity analysis |
| final commit on the branch | Document enrollment test design and contributions |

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

**Responsibility:** Enrollment eligibility and prerequisites.

**Completed contributions:**

- Implemented `EligibilityService.isEligible` with AI assistance. A student is eligible only if their completed courses include every prerequisite of the course; a course with no prerequisites is open to everyone.
- Kept all shared class names, method signatures and return types unchanged, and modified no source file belonging to another member.
- Implemented 5 JUnit 5 test invocations in `EligibilityServiceTest` with AI assistance.
- Applied Equivalence Class Partitioning and Boundary Value Analysis on the number of completed prerequisites (none required, all completed, one missing, none completed).
- Verified through `RegistrationSystem.enroll` that a rejected enrollment returns `INELIGIBLE` and leaves the enrolled list, the waitlist and the available seats unchanged.
- Executed the tests and recorded the actual results; raw Surefire output is kept in `docs/evidence/eligibility/`.
- Generated the JaCoCo coverage report and saved it to `docs/evidence/eligibility/coverage/`.
- Produced `DecisionTable.md`, an enrollment decision table with six rules mapped to test cases.
- Documented the test cases, expected results, actual results and justifications in `TestDesign.md`.
- Committed and pushed the work on `feature/eligibility`; Pull Request #5 was merged into main.

### Test Cases

| Test ID | Prerequisites | Completed courses | Expected result / state | Justification | Actual | Status |
|---|---|---|---|---|---|---|
| EL01 | None | None | Eligible | Boundary: zero prerequisites | Eligible | PASS |
| EL02 | SWE201, SWE301 | SWE201, SWE301 | Eligible | Valid: all completed | Eligible | PASS |
| EL03 | SWE201, SWE301 | SWE201 | Not eligible | Boundary: one missing | Not eligible | PASS |
| EL04 | SWE201, SWE301 | MAT101 | Not eligible | Invalid: none completed | Not eligible | PASS |
| EL05 | SWE201 | None | INELIGIBLE; enrolled list and waitlist empty, 2 seats | Rejection must not change state | As expected | PASS |

### Test Results

| Metric | Result |
|---|---|
| Eligibility tests | 5 |
| Passed | 5 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Project total tests at time of execution | 26 |
| Project build | BUILD SUCCESS |

### JaCoCo Coverage Results

| Metric | Coverage |
|---|---|
| Instruction coverage | 100% (9/9) |
| Branch coverage | N/A (no branches) |
| Line coverage | 100% (2/2) |
| Method coverage | 100% (2/2) |

Coverage results apply specifically to the `EligibilityService` class. Branch coverage is not applicable because `isEligible` contains no decision statements; the prerequisite check is performed by a single `containsAll` call.

### Git Contribution

| Metric | Result |
|---|---|
| Branch | `feature/eligibility` |
| Commits | `2869d39`, `4024299` |
| Pull Request | #5 (merged) |
| Source class | EligibilityService |
| Test class | EligibilityServiceTest |

## Member 3 – Mohammed Salem Ekeibed (220513033)

<!-- To be completed by Mohammed -->

## Member 4 – Bisan Ibrahim (220513038)

<!-- To be completed by Bisan -->

## Member 5 – Deya Eddin Ghanem (220513098)

<!-- To be completed by Deya -->

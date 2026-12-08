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
## Member 2 – Maymouna Salameh (230513607)

### Enrollment Eligibility and Prerequisites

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
- Created Pull Request #3 for team review.

### Test Results

| Metric | Result |
|---|---|
| Waitlist tests | 6 |
| Passed | 6 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Total project tests | 21 |
| Project build | SUCCESS |

### JaCoCo Coverage Results

Coverage results apply specifically to the WaitlistService class.

| Metric | Coverage |
|---|---:|
| Instruction coverage | 80% |
| Branch coverage | 70% |
| Line coverage | 85% |
| Method coverage | 100% |

### Git Contribution

| Metric | Result |
|---|---|
| Branch | feature/waitlist |
| Commit ID | ed5a078 |
| Files changed | 3 |
| Insertions | 239 |
| Deletions | 10 |
| Pull Request | #3 |
| PR Status | Open – Awaiting Review |
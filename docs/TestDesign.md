# Planned testing

Use the lecture methods: equivalence classes, boundary values, decision tables, state transitions and white-box coverage.

# Test Design

SWE431 – Software Testing and Validation

Testing techniques are based on the course lectures, including equivalence class partitioning, boundary value analysis, decision tables, state transitions and white-box coverage.

## Member 1 – Abdulrahman Birecikli (220513508)

### Student ID and Course Code Validation

**Source class:** InputValidator.java

**Test class:** InputValidatorTest.java

### Testing Objective

Verify that valid student IDs and course codes are accepted and invalid inputs are rejected with an IllegalArgumentException.

### Equivalence Class Partitioning

| Input | Equivalence Class | Type |
|---|---|---|
| Student ID | Exactly 9 digits | Valid |
| Student ID | Fewer than 9 digits | Invalid |
| Student ID | More than 9 digits | Invalid |
| Student ID | Contains non-numeric characters | Invalid |
| Student ID | Null or empty | Invalid |
| Course code | 3 uppercase letters and 3 digits | Valid |
| Course code | Incorrect number of letters | Invalid |
| Course code | Incorrect number of digits | Invalid |
| Course code | Contains lowercase letters | Invalid |
| Course code | Contains an invalid digit suffix | Invalid |
| Course code | Null or empty | Invalid |

### Boundary Value Analysis

| Parameter | Below boundary | At boundary | Above boundary |
|---|---|---|---|
| Student ID length | 8 digits | 9 digits | 10 digits |
| Course code letter count | 2 letters | 3 letters | 4 letters |
| Course code digit count | 2 digits | 3 digits | 4 digits |
| Expected result | Rejected | Accepted | Rejected |

For each boundary test, the remaining input conditions are kept valid.

### Test Cases

Precondition: An InputValidator instance is available. Validation does not modify system state.

| Test ID | Input Type | Input | Expected Result | Justification | Actual Result | Status |
|---|---|---|---|---|---|---|
| TC01 | Student ID | 220513508 | Accepted | Valid equivalence class | Accepted | PASS |
| TC02 | Student ID | 22051350 | Exception | Lower boundary | Exception | PASS |
| TC03 | Student ID | 2205135080 | Exception | Upper boundary | Exception | PASS |
| TC04 | Student ID | 22051A508 | Exception | Contains a letter | Exception | PASS |
| TC05 | Student ID | "" | Exception | Empty input | Exception | PASS |
| TC06 | Student ID | null | Exception | Null input | Exception | PASS |
| TC07 | Course code | SWE431 | Accepted | Valid equivalence class | Accepted | PASS |
| TC08 | Course code | SWE43 | Exception | Too few digits | Exception | PASS |
| TC09 | Course code | SWE4310 | Exception | Too many digits | Exception | PASS |
| TC10 | Course code | swe431 | Exception | Lowercase letters | Exception | PASS |
| TC11 | Course code | SW431 | Exception | Too few letters | Exception | PASS |
| TC12 | Course code | SWEE431 | Exception | Too many letters | Exception | PASS |
| TC13 | Course code | SWE43A | Exception | Invalid numeric suffix | Exception | PASS |
| TC14 | Course code | "" | Exception | Empty input | Exception | PASS |
| TC15 | Course code | null | Exception | Null input | Exception | PASS |

Exception refers to IllegalArgumentException.

### JUnit Testing Techniques

- @Test for individual test cases.
- @ParameterizedTest for multiple input values.
- @ValueSource for supplying different test inputs.
- @NullAndEmptySource for null and empty inputs.
- assertThrows for verifying expected exceptions.
- assertDoesNotThrow for verifying valid inputs.

### Actual JUnit Results

| Metric | Result |
|---|---|
| Total test invocations | 15 |
| Passed | 15 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Test execution time | 0.106 seconds |
| Build status | BUILD SUCCESS |

### Actual JaCoCo Coverage – InputValidator

| Metric | Result |
|---|---|
| Instruction coverage | 100% |
| Branch coverage | 100% |
| Line coverage | 100% (7/7) |
| Method coverage | 100% (3/3) |

### Conclusion

All 15 test invocations passed successfully. Equivalence class partitioning and boundary value analysis were used to select valid and invalid inputs. The validation class achieved 100% instruction and branch coverage. These results demonstrate correct behavior for the tested inputs.

## Member 3 – Mohammed Salem Ekeibed (220513033)

### Course Capacity and Duplicate Enrollment

**Source class:** EnrollmentService.java

**Test class:** EnrollmentServiceTest.java

**Branch:** feature/capacity

**Supporting document:** ControlFlowGraph.md

### Testing Objective

Verify that `EnrollmentService.enrollEligible` seats a student while capacity remains,
delegates a full course to the waitlist, rejects a student who already holds a seat or a
queue place, and leaves system state untouched whenever a request is rejected. Input
validation and prerequisite checking are performed earlier by `RegistrationSystem`, so all
inputs here are valid and eligible.

### Equivalence Class Partitioning

| Input / state | Equivalence Class | Type |
|---|---|---|
| Course occupancy | `availableSeats() > 0`, free seat remains | Valid – enrol |
| Course occupancy | `availableSeats() == 0`, course is full | Valid – delegate to waitlist |
| Student standing | Student ID already in the enrolment set | Invalid – duplicate |
| Student standing | Student ID already in the waitlist queue | Invalid – duplicate |
| Student standing | Student neither enrolled nor queued | Valid |
| Course capacity | Capacity of 1 or more | Valid course |
| Course capacity | Capacity of 0 or negative | Invalid course |

### Boundary Value Analysis

| Parameter | Below boundary | At boundary | Above boundary |
|---|---|---|---|
| `availableSeats()` | 0 – full, delegated to waitlist | 1 – last seat, ENROLLED | 2 or more – ENROLLED |
| Course capacity | 0 and −1 – rejected | 1 – accepted | 3 – accepted |

The capacity boundary matters most: `availableSeats() == 1` is the last request that may be
seated and `availableSeats() == 0` is the first that must not be, so both sides of that
boundary carry their own invocation (EN02 and EN05).

### Test Cases

All courses use the valid code `SWE431`. `ME` is 220513033 and `OTHER` is 220513508.
State columns record the enrolment set, remaining seats and the waitlist queue.

| Test ID | Precondition | Input | Expected Result and State | Justification | Actual Result | Status |
|---|---|---|---|---|---|---|
| EN01 | capacity 3, enrolled {OTHER} | enrol ME | ENROLLED; enrolled {OTHER, ME}, 1 seat left, queue empty | Valid class, a free seat remains | As expected | PASS |
| EN02 | capacity 2, enrolled {OTHER}, 1 seat left | enrol ME | ENROLLED; enrolled {OTHER, ME}, 0 seats left, queue empty | Boundary, the last remaining seat | As expected | PASS |
| EN03 | capacity 3, enrolled {ME} | enrol ME | DUPLICATE; enrolled {ME} unchanged, 2 seats left, queue empty | Invalid, a student may not hold two seats | As expected | PASS |
| EN04 | capacity 1, enrolled {OTHER}, queue [ME] | enrol ME | DUPLICATE; queue [ME] unchanged, enrolled {OTHER} unchanged | Invalid, a student may not be queued twice | As expected | PASS |
| EN05 | – | – | – | Temporary invocation used before integration, superseded by EN08 | Removed from the suite | RETIRED |
| EN06 | none | `new Course("SWE431", 0, {})` | IllegalArgumentException | Invalid, capacity at the rejected boundary | Exception | PASS |
| EN07 | none | `new Course("SWE431", -1, {})` | IllegalArgumentException | Invalid, capacity below the boundary | Exception | PASS |
| EN08 | capacity 1, enrolled {OTHER}, 0 seats left | enrol ME | WAITLISTED; queue [ME], enrolled {OTHER} unchanged, 0 seats left | Boundary, the first request that must not be seated | As expected | PASS |

EN06 and EN07 are the two invocations of one `@ParameterizedTest`.

EN05 and EN08 record a dependency that has since been resolved. While this branch was being
developed, `WaitlistService.join` was an unimplemented stub owned by member 5 and
`WaitlistService` is declared `final`, so it could not be mocked to supply a return value.
EN08, which asserts the WAITLISTED outcome, was therefore written and annotated `@Disabled`,
and EN05 stood in for it by asserting that the delegation itself happened. After
`feature/waitlist` merged, EN05 was removed and EN08 was enabled; EN08 now passes. The EN0x
numbering deliberately skips 5 so the retired invocation stays traceable. Seven invocations
are executed, against the six originally planned.

### JUnit Testing Techniques

- `@Test` for individual test cases.
- `@ParameterizedTest` with `@ValueSource(ints = {0, -1})` for the invalid capacities.
- `assertEquals` for the returned `EnrollmentResult` and for the resulting system state.
- `assertThrows` for `IllegalArgumentException` on the invalid capacities.
- `assertTrue` for enrolment-set membership and for an empty queue.
- `@Disabled` with a written reason, used while one invocation was blocked by another
  member's unfinished work and removed once that dependency was delivered.
- Assertions on `enrolledStudents()`, `availableSeats()` and `waitingStudents()` so every
  rejected request is shown to leave system state unchanged, not merely to return the right
  enum value.

### Actual JUnit Results

Command: `mvn "-Dtest=EnrollmentServiceTest" test`

| Metric | Result |
|---|---|
| Total invocations | 7 |
| Executed | 7 |
| Passed | 7 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 0 |
| Test execution time | 0.035 seconds |
| Build status | BUILD SUCCESS |

Run with the whole suite via `mvn clean verify` after `feature/waitlist` merged:
28 invocations, 0 failures, 0 errors, 0 skipped, BUILD SUCCESS. Raw output is kept in
`docs/evidence/capacity/`, as `registration.EnrollmentServiceTest.txt` for this class and
`suite-run-summary.txt` for the full-suite run.

Before integration the same class reported 8 declared invocations with 7 executed, 7 passed
and 1 skipped, and the suite reported 23 invocations with 1 skipped.

### Actual JaCoCo Coverage – EnrollmentService

| Metric | Covered | Missed | Result |
|---|---|---|---|
| Instruction coverage | 42 | 1 | 97.7% |
| Branch coverage | 7 | 1 | 87.5% |
| Line coverage | 11 | 1 | 91.7% |
| Cyclomatic complexity | 5 | 1 | 83.3% |
| Method coverage | 2 | 0 | 100% |

Change against the pre-integration measurement, when `WaitlistService` was still a stub:
instruction 76.7% to 97.7%, branch 62.5% to 87.5%, line 75.0% to 91.7%, complexity 66.7% to
83.3%.

One branch remains uncovered, and it is structural rather than a missing test. It is the
false outcome of the call to `WaitlistService.join`, reached only if the waitlist refuses a
student. The merged implementation refuses only a student who already holds a seat, who is
already queued, or whose course still has a free seat, and the three guards earlier in
`enrollEligible` exclude all three before that call is made. The branch therefore cannot be
executed through the public method. It is retained as a defensive answer in case the
waitlist later gains another refusal reason, such as a maximum queue length. The full
argument, together with the control flow graph and the basis-path analysis behind it, is in
ControlFlowGraph.md sections 7.2 and 8.

### Conclusion

All seven invocations executed and all seven passed, with nothing skipped. Equivalence
class partitioning separated the free-seat, full-course and duplicate classes, and boundary
value analysis fixed the test inputs on either side of the capacity boundary at
`availableSeats()` 1 and 0. Every rejection case asserts that system state is unchanged, so
the tests check behaviour rather than only return values. White-box analysis of the method
gave a cyclomatic complexity of 5 and five basis paths: four are feasible and all four are
covered by passing invocations, and the fifth was shown to be unreachable through the public
method. That accounts for the single uncovered branch in the JaCoCo report.

The dependency on another member's work was handled by writing the blocked invocation up
front, disabling it with a stated reason, and covering the same branch temporarily, rather
than leaving the full-course case untested until integration. On merge the temporary
invocation was retired and the blocked one enabled, and the measured coverage matched the
87.5% this document had predicted beforehand.

- Maymouna Salameh (5 planned invocations): no prerequisites, all completed, some missing, none completed, rejected enrollment leaves state unchanged.
- Mohammed Salem Ekeibed (6 planned invocations): available seat, last seat, full, duplicate enrollment, duplicate waitlist, invalid course capacity.
- Bisan Ibrahim (5 planned invocations): successful withdrawal, non-enrolled student, last enrolled student, promotion after withdrawal, repeated withdrawal.
- Deya Eddin Ghanem (6 planned invocations): join full course, duplicate, not full, FIFO promotion, empty queue, no available seat.

Record input, preconditions, expected output/state, justification, actual result and status for each executed test. Only count actual JUnit invocations.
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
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
| EN05 | capacity 1, enrolled {OTHER}, 0 seats left | enrol ME | Request delegated to `WaitlistService`; enrolled {OTHER} and 0 seats left unchanged | Boundary, the first request that must not be seated | `UnsupportedOperationException` from the unimplemented delegate, state unchanged | PASS |
| EN06 | none | `new Course("SWE431", 0, {})` | IllegalArgumentException | Invalid, capacity at the rejected boundary | Exception | PASS |
| EN07 | none | `new Course("SWE431", -1, {})` | IllegalArgumentException | Invalid, capacity below the boundary | Exception | PASS |
| EN08 | capacity 1, enrolled {OTHER}, 0 seats left | enrol ME | WAITLISTED; queue [ME], enrolled {OTHER} unchanged | Valid, the full-course outcome | Not executed | SKIPPED |

EN06 and EN07 are the two invocations of one `@ParameterizedTest`. EN08 is written and
annotated `@Disabled`: it asserts the WAITLISTED outcome, which cannot be produced until
member 5 implements `WaitlistService.join` on `feature/waitlist`. `WaitlistService` is
declared `final`, so it cannot be mocked to supply a return value in the meantime. EN05
covers the same branch as far as the delegation itself, which is why the full-course case is
not left untested while that dependency is outstanding. Eight invocations were delivered
against the six originally planned.

### JUnit Testing Techniques

- `@Test` for individual test cases.
- `@ParameterizedTest` with `@ValueSource(ints = {0, -1})` for the invalid capacities.
- `assertEquals` for the returned `EnrollmentResult` and for the resulting system state.
- `assertThrows` for `IllegalArgumentException` and for the delegation in EN05.
- `assertTrue` for enrolment-set membership and for an empty queue.
- `@Disabled` with a written reason for the invocation blocked by another member's work.
- Assertions on `enrolledStudents()`, `availableSeats()` and `waitingStudents()` so every
  rejected request is shown to leave system state unchanged, not merely to return the right
  enum value.

### Actual JUnit Results

Command: `mvn "-Dtest=EnrollmentServiceTest" test`

| Metric | Result |
|---|---|
| Total declared invocations | 8 |
| Executed | 7 |
| Passed | 7 |
| Failures | 0 |
| Errors | 0 |
| Skipped | 1 (EN08, blocked on `WaitlistService.join`) |
| Test execution time | 0.036 seconds |
| Build status | BUILD SUCCESS |

Run with the whole suite via `mvn clean verify`: 23 invocations, 0 failures, 0 errors,
1 skipped, BUILD SUCCESS. Raw output is kept in `docs/evidence/capacity/`, as
`registration.EnrollmentServiceTest.txt` for the individual run and
`suite-run-summary.txt` for the full-suite run.

### Actual JaCoCo Coverage – EnrollmentService

| Metric | Covered | Missed | Result |
|---|---|---|---|
| Instruction coverage | 33 | 10 | 76.7% |
| Branch coverage | 5 | 3 | 62.5% |
| Line coverage | 9 | 3 | 75.0% |
| Cyclomatic complexity | 4 | 2 | 66.7% |
| Method coverage | 2 | 0 | 100% |

Coverage is below the validation class's 100% for a reason that is structural rather than a
missing test, and it is analysed in full in ControlFlowGraph.md:

- One missed branch is D3 false, the full-course route. EN05 does execute it, but JaCoCo
  places its probe at the end of a basic block, so a block left through a thrown exception
  is recorded as never executed. The branch is exercised and simply not credited.
- Two missed branches are the outcomes of D4, the call to `WaitlistService.join`. D4 true is
  blocked by that unimplemented dependency. D4 false is unreachable through the public
  method, because D1, D2 and D3 already exclude every condition under which `join` is
  allowed to refuse a student.

Enabling EN08 after `feature/waitlist` merges raises branch coverage to 7 of 8, or 87.5%.
The remaining branch is a deliberate defensive case and is documented as such.

### Conclusion

Seven of eight invocations executed and all seven passed; the eighth is written, disabled
and attributed to an outstanding dependency. Equivalence class partitioning separated the
free-seat, full-course and duplicate classes, and boundary value analysis fixed the test
inputs on either side of the capacity boundary at `availableSeats()` 1 and 0. Every
rejection case asserts that system state is unchanged, so the tests check behaviour rather
than only return values. White-box analysis of the method gave a cyclomatic complexity of 5
and five basis paths, of which three are covered by passing invocations, one is blocked and
one was shown to be unreachable; this accounts for every uncovered branch in the JaCoCo
report.

- Maymouna Salameh (5 planned invocations): no prerequisites, all completed, some missing, none completed, rejected enrollment leaves state unchanged.
- Mohammed Salem Ekeibed (6 planned invocations): available seat, last seat, full, duplicate enrollment, duplicate waitlist, invalid course capacity.
- Bisan Ibrahim (5 planned invocations): successful withdrawal, non-enrolled student, last enrolled student, promotion after withdrawal, repeated withdrawal.
- Deya Eddin Ghanem (6 planned invocations): join full course, duplicate, not full, FIFO promotion, empty queue, no available seat.

Record input, preconditions, expected output/state, justification, actual result and status for each executed test. Only count actual JUnit invocations.

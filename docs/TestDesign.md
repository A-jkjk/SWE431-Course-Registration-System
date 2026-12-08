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
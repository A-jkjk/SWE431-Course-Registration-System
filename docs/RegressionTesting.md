
# Regression Testing

## 1. Overview

This document records the regression tests implemented and executed
by Deya Eddin Ghanem (220513098) for the WaitlistService component.

- Component: WaitlistService
- Test class: WaitlistServiceTest
- Testing framework: JUnit 5
- Java version: 17
- Build tool: Maven
- Planned test invocations: 6
- Actual test invocations: 6

## 2. Test Execution

Command:

```bash
mvn clean test
```

Execution result:

- Tests run: 6
- Failures: 0
- Errors: 0
- Skipped: 0
- Build status: BUILD SUCCESS

## 3. Test Cases

### TC-WL-01: Join Full Course

- Input: Student ID `222222222`, course code `CSE101`.
- Preconditions: Course capacity is 1 and student `111111111` is enrolled.
- Expected result: `join()` returns true and adds the new student to the waitlist.
- Expected state: Waitlist contains `222222222`.
- Justification: Verifies that students can join the waitlist when a course is full.
- Actual result: Student was added successfully.
- Status: PASS

### TC-WL-02: Reject Duplicate Waitlist Entry

- Input: Student ID `222222222`, course code `CSE101`.
- Preconditions: Course is full and student `222222222` is already in the waitlist.
- Expected result: The first `join()` returns true; the second returns false.
- Expected state: Waitlist contains the student only once.
- Justification: Verifies uniqueness of waitlist entries.
- Actual result: Duplicate entry was rejected.
- Status: PASS

### TC-WL-03: Reject Join When Course Is Not Full

- Input: Student ID `222222222`, course code `CSE101`.
- Preconditions: Course capacity is 2 and no students are enrolled.
- Expected result: `join()` returns false.
- Expected state: Waitlist remains empty.
- Justification: Verifies that students are not added to the waitlist when seats are available.
- Actual result: Student was not added to the waitlist.
- Status: PASS

### TC-WL-04: FIFO Promotion

- Input: Two waiting students: `222222222` followed by `333333333`.
- Preconditions: Course capacity is 1. The course is initially full, and both students have joined the waitlist. One enrolled student then withdraws, releasing a seat.
- Expected result: `promote()` returns true and promotes the first waiting student.
- Expected state:
  - Enrolled students contain `222222222`.
  - Waitlist contains only `333333333`.
- Justification: Verifies First-In, First-Out (FIFO) promotion order.
- Actual result: The first waiting student was promoted successfully.
- Status: PASS

### TC-WL-05: Promotion With Empty Queue

- Input: Course code `CSE101`.
- Preconditions: Course has available seats and the waitlist is empty.
- Expected result: `promote()` returns false.
- Expected state: No students are enrolled and the waitlist remains empty.
- Justification: Verifies that promotion does not occur when no waiting students exist.
- Actual result: No promotion occurred and the course state remained unchanged.
- Status: PASS

### TC-WL-06: No Available Seat

- Input: Course code `CSE101`, waiting student ID `222222222`.
- Preconditions: Course capacity is 1, student `111111111` is enrolled, and `222222222` is waiting.
- Expected result: `promote()` returns false.
- Expected state:
  - Enrolled students still contain `111111111`.
  - Waitlist still contains `222222222`.
- Justification: Verifies that promotion cannot exceed course capacity.
- Actual result: No promotion occurred and both states remained unchanged.
- Status: PASS

## 4. Summary

| Metric | Result |
|---|---:|
| Planned invocations | 6 |
| Actual invocations | 6 |
| Passed | 6 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |

All six WaitlistService test invocations passed successfully.

## 5. Scope and Limitations

This report covers the six implemented WaitlistService tests only.

Integration with EnrollmentService and WithdrawalService,
as well as the complete system regression suite, must be verified
when the other team members complete their implementations and tests.

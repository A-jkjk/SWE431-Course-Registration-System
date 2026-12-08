# Control Flow Graph – EnrollmentService.enrollEligible

SWE431 – Software Testing and Validation

**Member:** Mohammed Salem Ekeibed (220513033)
**Branch:** feature/capacity
**Method under analysis:** `EnrollmentService.enrollEligible(Student, Course)`
**Test class:** `EnrollmentServiceTest`

This document applies white-box analysis to the enrolment method: it builds the control
flow graph, calculates cyclomatic complexity with three independent formulas, derives the
set of independent basis paths, and maps each path to the JUnit invocation that executes
it. Paths that cannot be executed are identified and justified.

## 1. Method under analysis

The method is chosen because it contains four sequential decisions, which is the richest
decision structure in the system. Input validation and prerequisite checking happen earlier
in `RegistrationSystem.enroll`, so this method assumes a valid, eligible student.

```java
public EnrollmentResult enrollEligible(Student student, Course course) {
    String studentId = student.id();                          // N1

    if (course.enrolled.contains(studentId)) {                // N2  (D1)
        return EnrollmentResult.DUPLICATE;                    // N3
    }

    if (course.waitlist.contains(studentId)) {                // N4  (D2)
        return EnrollmentResult.DUPLICATE;                    // N5
    }

    if (course.availableSeats() > 0) {                        // N6  (D3)
        course.enrolled.add(studentId);                       // N7
        return EnrollmentResult.ENROLLED;                     //
    }

    return waitlists.join(student, course)                    // N8  (D4)
            ? EnrollmentResult.WAITLISTED                     // N9
            : EnrollmentResult.DUPLICATE;                     // N10
}                                                             // N11 (exit)
```

## 2. Decisions

| Decision | Condition | True outcome | False outcome |
|---|---|---|---|
| D1 | `course.enrolled.contains(studentId)` | return DUPLICATE | continue to D2 |
| D2 | `course.waitlist.contains(studentId)` | return DUPLICATE | continue to D3 |
| D3 | `course.availableSeats() > 0` | seat the student, return ENROLLED | continue to D4 |
| D4 | `waitlists.join(student, course)` | return WAITLISTED | return DUPLICATE |

Each decision has a single condition, so decision coverage and condition coverage coincide
for this method.

## 3. Nodes and edges

| Node | Statement |
|---|---|
| N1 | entry; read `student.id()` |
| N2 | decision D1 |
| N3 | `return DUPLICATE` (already holds a seat) |
| N4 | decision D2 |
| N5 | `return DUPLICATE` (already queued) |
| N6 | decision D3 |
| N7 | add student to the enrolment set; `return ENROLLED` |
| N8 | decision D4 (call to `WaitlistService.join`) |
| N9 | `return WAITLISTED` |
| N10 | `return DUPLICATE` (queue refused the student) |
| N11 | exit |

| # | Edge | Meaning |
|---|---|---|
| E1 | N1 → N2 | sequential |
| E2 | N2 → N3 | D1 true |
| E3 | N2 → N4 | D1 false |
| E4 | N3 → N11 | return |
| E5 | N4 → N5 | D2 true |
| E6 | N4 → N6 | D2 false |
| E7 | N5 → N11 | return |
| E8 | N6 → N7 | D3 true |
| E9 | N6 → N8 | D3 false |
| E10 | N7 → N11 | return |
| E11 | N8 → N9 | D4 true |
| E12 | N8 → N10 | D4 false |
| E13 | N9 → N11 | return |
| E14 | N10 → N11 | return |

Totals: **N = 11 nodes**, **E = 14 edges**, **P = 4 predicate nodes** (N2, N4, N6, N8).

## 4. Graph

```mermaid
flowchart TD
    N1([N1 entry: studentId = student.id]) --> N2{N2 D1: already enrolled?}
    N2 -- true --> N3[N3 return DUPLICATE]
    N2 -- false --> N4{N4 D2: already on waitlist?}
    N4 -- true --> N5[N5 return DUPLICATE]
    N4 -- false --> N6{N6 D3: availableSeats > 0?}
    N6 -- true --> N7[N7 add to enrolled, return ENROLLED]
    N6 -- false --> N8{N8 D4: waitlists.join?}
    N8 -- true --> N9[N9 return WAITLISTED]
    N8 -- false --> N10[N10 return DUPLICATE]
    N3 --> N11([N11 exit])
    N5 --> N11
    N7 --> N11
    N9 --> N11
    N10 --> N11
```

Text form of the same graph:

```
            N1
             |
             v
         +--N2--+ true
  false  |      +------------> N3 ----+
         v                            |
     +--N4--+ true                    |
false|      +----------> N5 ----------+
     v                                |
 +--N6--+ true                        |
 |      +--------> N7 ----------------+
 | false                              |
 v                                    |
+-N8-+ true                           |
|    +----------> N9 -----------------+
| false                               |
+--------------> N10 ----------------+|
                                     vv
                                     N11
```

## 5. Cyclomatic complexity

Three standard formulas are applied and must agree.

| Method | Calculation | Result |
|---|---|---|
| Edges and nodes | V(G) = E − N + 2 = 14 − 11 + 2 | **5** |
| Predicate count | V(G) = P + 1 = 4 + 1 | **5** |
| Planar regions | V(G) = number of enclosed regions + 1 = 4 + 1 | **5** |

**V(G) = 5.** The method therefore needs five linearly independent paths to form a basis
set, and five is the upper bound on the number of tests required for decision coverage.

## 6. Independent basis paths

| Path | Node sequence | D1 | D2 | D3 | D4 | Outcome |
|---|---|---|---|---|---|---|
| P1 | N1→N2→N3→N11 | T | – | – | – | DUPLICATE (already enrolled) |
| P2 | N1→N2→N4→N5→N11 | F | T | – | – | DUPLICATE (already queued) |
| P3 | N1→N2→N4→N6→N7→N11 | F | F | T | – | ENROLLED |
| P4 | N1→N2→N4→N6→N8→N9→N11 | F | F | F | T | WAITLISTED |
| P5 | N1→N2→N4→N6→N8→N10→N11 | F | F | F | F | DUPLICATE (queue refused) |

Each path adds at least one edge not present in the paths above it (P1 adds E2, P2 adds E5,
P3 adds E8, P4 adds E11, P5 adds E12), so the five paths are linearly independent and form
a basis set.

## 7. Mapping feasible paths to tests

| Path | Feasible | JUnit invocation | Status |
|---|---|---|---|
| P1 | Yes | EN03 `rejectsDuplicateEnrollment` | PASS |
| P2 | Yes | EN04 `rejectsStudentAlreadyOnTheWaitlist` | PASS |
| P3 | Yes | EN01 `enrollsStudentWhenSeatIsAvailable`, EN02 `enrollsStudentIntoTheLastRemainingSeat` | PASS |
| P4 | Yes, but blocked | EN08 `waitlistsStudentWhenCourseIsFull` | SKIPPED (`@Disabled`) |
| P5 | No – see 7.2 | none | not executed |

EN01 and EN02 both traverse P3; EN02 is retained because it pins the capacity boundary
(`availableSeats()` moving from 1 to 0), which path coverage alone does not express.

### 7.1 Why P4 is currently blocked

P4 requires `WaitlistService.join` to return `true`. That method belongs to member 5
(Deya Eddin Ghanem) on `feature/waitlist` and is still an unimplemented stub that throws
`UnsupportedOperationException`. `WaitlistService` is declared `final`, so it cannot be
subclassed or mocked to supply a return value.

Edge E9 (D3 false) is therefore exercised today by a different invocation:

- **EN05 `fullCourseIsDelegatedToTheWaitlistService`** drives the method to N8 on a full
  course and asserts that the `UnsupportedOperationException` propagates, together with the
  enrolment set and seat count being unchanged. This proves the full-course branch genuinely
  delegates to `WaitlistService` rather than granting an extra seat or discarding the
  request, so the partial path N1→N2→N4→N6→N8 really is executed.

**EN05 earns no coverage credit for that branch, however.** JaCoCo places its probe at the
*end* of a basic block, so a block left through a thrown exception is recorded as never
executed. Because `join` throws at N8, the measured report marks edge E9 and the whole of
N8 as missed even though the test demonstrably reaches them. The measured figures in
section 8 are reported as JaCoCo produces them, not as the path analysis would suggest;
this is a limitation of probe-based instrumentation, not a gap in the test.

After `feature/waitlist` is merged, EN05 is removed and EN08 is enabled, which completes P4
and lets E9 be credited.

### 7.2 Why P5 is infeasible through the public method

P5 requires D4 to be false, that is `join` refusing the student. Per its documented
contract, `join` refuses only a student who is already enrolled or already queued, and it
queues only for a full course. When N8 is reached:

- D1 was false, so the student is **not** enrolled;
- D2 was false, so the student is **not** queued;
- D3 was false, so the course **is** full.

All three of `join`'s refusal conditions are already excluded by the upstream guards, so a
contract-honouring `join` always returns `true` at N8. P5 is an unreachable defensive
branch, and no test can execute it without violating the dependency's contract.

It is kept in the code deliberately. If `WaitlistService` later gains an additional refusal
reason, for example a maximum queue length, D4 false becomes reachable and the method
already answers with DUPLICATE rather than reporting a place in a queue the student never
received. This is the documented reason the branch will remain uncovered in the JaCoCo
report.

## 8. Coverage implications

### 8.1 Path analysis

| Measure | Value | Note |
|---|---|---|
| Basis paths required | 5 | V(G) = 5 |
| Basis paths executed and passing | 3 | P1, P2, P3 |
| Basis paths blocked on another member | 1 | P4, pending `WaitlistService.join` |
| Basis paths infeasible by construction | 1 | P5, justified in 7.2 |

### 8.2 Measured JaCoCo coverage

Figures taken from `mvn clean verify`, class `registration.EnrollmentService`.

| Metric | Covered | Missed | Coverage |
|---|---|---|---|
| Instruction | 33 | 10 | 76.7% |
| Branch | 5 | 3 | 62.5% |
| Line | 9 | 3 | 75.0% |
| Cyclomatic complexity | 4 | 2 | 66.7% |
| Method | 2 | 0 | 100% |

For `enrollEligible` alone, excluding the constructor: 27 of 37 instructions (73.0%),
5 of 8 branches (62.5%), 8 of 11 lines (72.7%), 3 of 5 complexity (60.0%).

The three missed branches and three missed lines are accounted for exactly:

| Source line | Decision | Missed | Reason |
|---|---|---|---|
| 36 | D3 `availableSeats() > 0` | 1 branch (false) | executed by EN05, but not credited – see 7.1 |
| 42 | D4 `waitlists.join(...)` | 2 branches, 3 lines | D4 true blocked (7.1), D4 false infeasible (7.2) |

### 8.3 Expected coverage after the waitlist branch merges

Enabling EN08 credits edge E9 and D4 true, which raises branch coverage to **7 of 8
(87.5%)** and removes all three missed lines. D4 false stays uncovered for the structural
reason given in 7.2, so 100% branch coverage of this method is not attainable while the
upstream duplicate guards remain in place. That residual gap is deliberate and documented
rather than an untested branch.

## 9. Conclusion

The control flow graph of `enrollEligible` has 11 nodes and 14 edges, giving a cyclomatic
complexity of 5, confirmed by three independent formulas. Five independent basis paths were
derived. Three are covered by passing JUnit invocations, one is written and disabled pending
another member's implementation, and one was shown to be unreachable through the public
method because of the upstream duplicate guards. Separating the blocked path from the
infeasible path is what distinguishes missing tests from code that cannot be reached, and
both are recorded here rather than left as unexplained gaps in the coverage report.

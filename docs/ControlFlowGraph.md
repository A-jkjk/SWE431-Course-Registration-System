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
| P4 | Yes | EN08 `waitlistsStudentWhenCourseIsFull` | PASS |
| P5 | No – see 7.2 | none | not executable |

EN01 and EN02 both traverse P3; EN02 is retained because it pins the capacity boundary
(`availableSeats()` moving from 1 to 0), which path coverage alone does not express.

**Every feasible basis path is covered by a passing invocation.** The one uncovered path is
shown in 7.2 to be unreachable through the public method.

### 7.1 How P4 came to be covered, and one measurement artefact worth recording

P4 requires `WaitlistService.join` to return `true`. While this branch was being developed
that method was an unimplemented stub owned by member 5 (Deya Eddin Ghanem) that threw
`UnsupportedOperationException`, and `WaitlistService` is declared `final`, so it could not
be subclassed or mocked to supply a return value. EN08 was therefore written and annotated
`@Disabled`, and a temporary invocation, EN05 `fullCourseIsDelegatedToTheWaitlistService`,
stood in for it by asserting that the exception propagated out of `enrollEligible` on a
full course. That proved the full-course branch really did delegate rather than granting an
extra seat or discarding the request.

Measuring that temporary invocation produced a result worth keeping in this document.
**JaCoCo gave it no coverage credit at all.** The tool places its probe at the *end* of a
basic block, so a block left through a thrown exception is recorded as never executed: the
report marked edge E9 and the whole of N8 as missed even though the test demonstrably
reached them. Measured branch coverage was 5 of 8 while path analysis said 6 of 8 outcomes
were being exercised, and the discrepancy was entirely this artefact, not a gap in the
tests.

`feature/waitlist` has since been merged. EN05 has been removed, EN08 has been enabled, and
P4 is now covered by a passing invocation that returns `WAITLISTED` normally, so the
artefact no longer affects the measurement. The EN0x numbering deliberately skips 5 to keep
the retired invocation traceable.

### 7.2 Why P5 is infeasible through the public method

P5 requires D4 to be false, that is `join` refusing the student. The merged implementation
of `WaitlistService.join` returns `false` in exactly two situations, and throws rather than
returning for null or empty input:

- the course still has a free seat, `availableSeats() > 0`;
- the student is already in `course.enrolled` or already in `course.waitlist`.

When N8 is reached in `enrollEligible`:

- D1 was false, so the student is **not** enrolled;
- D2 was false, so the student is **not** queued;
- D3 was false, so the course **is** full.

Every refusal condition in the merged `join` is already excluded by the upstream guards, so
`join` always returns `true` at N8 and P5 cannot be executed through this method. This was
first argued from the method's documented contract while it was still a stub; it has now
been re-checked against the delivered implementation and holds exactly.

The branch is kept in the code deliberately. If `WaitlistService` later gains an additional
refusal reason, for example a maximum queue length, D4 false becomes reachable and the
method already answers with DUPLICATE rather than reporting a place in a queue the student
never received. This is the documented reason the branch remains uncovered in the JaCoCo
report.

## 8. Coverage implications

### 8.1 Path analysis

| Measure | Value | Note |
|---|---|---|
| Basis paths required | 5 | V(G) = 5 |
| Basis paths executed and passing | 4 | P1, P2, P3, P4 |
| Basis paths infeasible by construction | 1 | P5, justified in 7.2 |

### 8.2 Measured JaCoCo coverage

Figures taken from `mvn clean verify` after `feature/waitlist` was merged, class
`registration.EnrollmentService`.

| Metric | Covered | Missed | Coverage |
|---|---|---|---|
| Instruction | 42 | 1 | 97.7% |
| Branch | 7 | 1 | 87.5% |
| Line | 11 | 1 | 91.7% |
| Cyclomatic complexity | 5 | 1 | 83.3% |
| Method | 2 | 0 | 100% |

For `enrollEligible` alone, excluding the constructor: 36 of 37 instructions (97.3%),
7 of 8 branches (87.5%), 10 of 11 lines (90.9%), 4 of 5 complexity (80.0%).

The single missed branch and single missed line are accounted for exactly:

| Source line | Decision | Missed | Reason |
|---|---|---|---|
| 42 | D4 `waitlists.join(...)` | 1 branch (false) | P5, infeasible by construction – see 7.2 |
| 44 | `: EnrollmentResult.DUPLICATE` | 1 line | the statement reached only by that branch |

Nothing else in the class is uncovered. D1, D2 and D3 each have both outcomes exercised,
and both methods are entered.

### 8.3 Change from the pre-integration measurement

| Metric | Before merge | After merge |
|---|---|---|
| Instruction | 76.7% | 97.7% |
| Branch | 62.5% | 87.5% |
| Line | 75.0% | 91.7% |
| Complexity | 66.7% | 83.3% |
| Skipped invocations | 1 | 0 |

The pre-integration analysis in this document predicted 7 of 8 branches, or 87.5%, once
EN08 could be enabled. The measured result matches that prediction. 100% branch coverage of
this method is not attainable while the upstream duplicate guards remain in place, and that
residual gap is a deliberate defensive branch rather than an untested one.

## 9. Conclusion

The control flow graph of `enrollEligible` has 11 nodes and 14 edges, giving a cyclomatic
complexity of 5, confirmed by three independent formulas. Five independent basis paths were
derived. Four are feasible and all four are covered by passing JUnit invocations. The fifth
was shown to be unreachable through the public method, first from the dependency's
documented contract and then re-checked against the delivered implementation, because the
upstream duplicate guards exclude every condition under which the waitlist is permitted to
refuse a student.

Two results from this analysis are worth carrying into the group's integration testing.
Distinguishing an infeasible path from an untested one turns an uncovered branch into a
documented structural fact rather than an unexplained gap. And a branch exercised only by a
thrown exception earns no JaCoCo credit, because the tool's probes sit at the end of a basic
block, so measured coverage can understate what the tests actually execute.

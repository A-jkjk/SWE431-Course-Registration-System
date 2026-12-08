# Enrollment Decision Table

Method: `RegistrationSystem.enroll(student, course)`

| Conditions | R1 | R2 | R3 | R4 | R5 | R6 |
|---|---|---|---|---|---|---|
| C1: Student ID and course code valid? | N | Y | Y | Y | Y | Y |
| C2: All prerequisites completed? | - | N | Y | Y | Y | Y |
| C3: Already enrolled? | - | - | Y | N | N | N |
| C4: Already on the waitlist? | - | - | - | Y | N | N |
| C5: Seat available? | - | - | - | - | Y | N |
| **Actions** | | | | | | |
| Throw IllegalArgumentException | X | | | | | |
| Return INELIGIBLE | | X | | | | |
| Return DUPLICATE | | | X | X | | |
| Enroll and return ENROLLED | | | | | X | |
| Add to waitlist and return WAITLISTED | | | | | | X |

`-` means the condition does not affect the result.

## Test case mapping

| Rule | Test cases | Test class |
|---|---|---|
| R1 | TC02-TC06, TC08-TC15 (validator level) | InputValidatorTest |
| R2 | EL03, EL04 (eligibility), EL05 (result and state) | EligibilityServiceTest |
| R3 | EN03 | EnrollmentServiceTest |
| R4 | EN04 | EnrollmentServiceTest |
| R5 | EN01, EN02 | EnrollmentServiceTest |
| R6 | EN08 | EnrollmentServiceTest |

EL01 and EL02 verify that condition C2 is true (no prerequisites, or all completed).

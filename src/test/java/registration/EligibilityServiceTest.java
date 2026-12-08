package registration;

import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Owner: Maymouna Salameh (230513607)
class EligibilityServiceTest {

    private final EligibilityService eligibility = new EligibilityService();

    private static Student student(String... completed) {
        return new Student("230513607", Set.of(completed));
    }

    private static Course course(String... prerequisites) {
        return new Course("SWE431", 2, Set.of(prerequisites));
    }

    // EL01 - boundary: zero prerequisites.
    @Test
    void eligibleWhenCourseHasNoPrerequisites() {
        assertTrue(eligibility.isEligible(student(), course()));
    }

    // EL02 - valid: every prerequisite completed.
    @Test
    void eligibleWhenAllPrerequisitesAreCompleted() {
        assertTrue(eligibility.isEligible(
                student("SWE201", "SWE301"), course("SWE201", "SWE301")));
    }

    // EL03 - boundary: exactly one prerequisite missing.
    @Test
    void notEligibleWhenOnePrerequisiteIsMissing() {
        assertFalse(eligibility.isEligible(
                student("SWE201"), course("SWE201", "SWE301")));
    }

    // EL04 - invalid: no prerequisite completed, only an unrelated course.
    @Test
    void notEligibleWhenNoPrerequisiteIsCompleted() {
        assertFalse(eligibility.isEligible(
                student("MAT101"), course("SWE201", "SWE301")));
    }

    // EL05 - state: a rejected enrollment must not change the course.
    @Test
    void rejectedEnrollmentLeavesCourseUnchanged() {
        Course course = course("SWE201");

        EnrollmentResult result = new RegistrationSystem().enroll(student(), course);

        assertEquals(EnrollmentResult.INELIGIBLE, result);
        assertTrue(course.enrolledStudents().isEmpty());
        assertTrue(course.waitingStudents().isEmpty());
        assertEquals(2, course.availableSeats());
    }
}
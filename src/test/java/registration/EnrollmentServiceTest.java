package registration;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Owner: Mohammed Salem Ekeibed (220513033)
// Unit under test: EnrollmentService.enrollEligible (course capacity and duplicate enrolment).
// Inputs are already validated and eligible, as RegistrationSystem guarantees.
class EnrollmentServiceTest {

    private final EnrollmentService enrollment = new EnrollmentService(new WaitlistService());

    private static final String ME = "220513033";
    private static final String OTHER = "220513508";

    private static Student student(String id) {
        return new Student(id, Set.of());
    }

    /** A valid course with the given capacity and the given students already seated. */
    private static Course course(int capacity, String... alreadySeated) {
        Course course = new Course("SWE431", capacity, Set.of());
        course.enrolled.addAll(List.of(alreadySeated));
        return course;
    }

    // EN01 - valid case, a free seat exists (path D1F-D2F-D3T).
    @Test
    void enrollsStudentWhenSeatIsAvailable() {
        Course course = course(3, OTHER);

        EnrollmentResult result = enrollment.enrollEligible(student(ME), course);

        assertEquals(EnrollmentResult.ENROLLED, result);
        assertTrue(course.enrolledStudents().contains(ME));
        assertEquals(Set.of(OTHER, ME), course.enrolledStudents());
        assertEquals(1, course.availableSeats());
        assertTrue(course.waitingStudents().isEmpty());
    }

    // EN02 - boundary case, exactly one seat left (availableSeats() 1 -> 0).
    @Test
    void enrollsStudentIntoTheLastRemainingSeat() {
        Course course = course(2, OTHER);
        assertEquals(1, course.availableSeats(), "precondition: exactly one seat left");

        EnrollmentResult result = enrollment.enrollEligible(student(ME), course);

        assertEquals(EnrollmentResult.ENROLLED, result);
        assertEquals(0, course.availableSeats());
        assertEquals(Set.of(OTHER, ME), course.enrolledStudents());
        assertTrue(course.waitingStudents().isEmpty());
    }

    // EN03 - invalid case, the student already holds a seat (path D1T). State must not change.
    @Test
    void rejectsDuplicateEnrollment() {
        Course course = course(3, ME);

        EnrollmentResult result = enrollment.enrollEligible(student(ME), course);

        assertEquals(EnrollmentResult.DUPLICATE, result);
        assertEquals(Set.of(ME), course.enrolledStudents());
        assertEquals(2, course.availableSeats());
        assertTrue(course.waitingStudents().isEmpty());
    }

    // EN04 - invalid case, the student is already queued (path D1F-D2T). State must not change.
    @Test
    void rejectsStudentAlreadyOnTheWaitlist() {
        Course course = course(1, OTHER);
        course.waitlist.add(ME);
        assertEquals(0, course.availableSeats(), "precondition: the course is full");

        EnrollmentResult result = enrollment.enrollEligible(student(ME), course);

        assertEquals(EnrollmentResult.DUPLICATE, result);
        assertEquals(List.of(ME), course.waitingStudents());
        assertEquals(Set.of(OTHER), course.enrolledStudents());
    }

    // EN05 - boundary case, the course is full (availableSeats() == 0, path D1F-D2F-D3F-D4).
    // WaitlistService.join is still an unimplemented stub owned by member 5, so it throws.
    // Letting that exception surface proves the full-course branch really does delegate,
    // rather than silently granting an extra seat or dropping the request.
    @Test
    void fullCourseIsDelegatedToTheWaitlistService() {
        Course course = course(1, OTHER);
        assertEquals(0, course.availableSeats(), "precondition: the course is full");

        assertThrows(UnsupportedOperationException.class,
                () -> enrollment.enrollEligible(student(ME), course));

        assertEquals(Set.of(OTHER), course.enrolledStudents());
        assertEquals(0, course.availableSeats());
    }

    // EN06, EN07 - invalid case, a course cannot exist with a non-positive capacity.
    @ParameterizedTest
    @ValueSource(ints = {0, -1})
    void rejectsCourseWithNonPositiveCapacity(int capacity) {
        assertThrows(IllegalArgumentException.class,
                () -> new Course("SWE431", capacity, Set.of()));
    }

    // EN08 - the WAITLISTED outcome of the same branch as EN05.
    @Test
    @Disabled("Enable once feature/waitlist implements WaitlistService.join (owner: Deya Eddin Ghanem).")
    void waitlistsStudentWhenCourseIsFull() {
        Course course = course(1, OTHER);

        EnrollmentResult result = enrollment.enrollEligible(student(ME), course);

        assertEquals(EnrollmentResult.WAITLISTED, result);
        assertEquals(List.of(ME), course.waitingStudents());
        assertEquals(Set.of(OTHER), course.enrolledStudents());
    }
}

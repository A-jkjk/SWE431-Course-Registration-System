
package registration;

import org.junit.jupiter.api.Test;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class WaitlistServiceTest {

    private final WaitlistService waitlists = new WaitlistService();

    @Test
    void joinFullCourse() {
        Course course = new Course("CSE101", 1, Set.of());
        course.enrolled.add("111111111");

        Student student = new Student("222222222", Set.of());

        assertTrue(waitlists.join(student, course));
        assertEquals(1, course.waitingStudents().size());
        assertTrue(course.waitingStudents().contains("222222222"));
    }

    @Test
    void rejectDuplicateWaitlistEntry() {
        Course course = new Course("CSE101", 1, Set.of());
        course.enrolled.add("111111111");

        Student student = new Student("222222222", Set.of());

        assertTrue(waitlists.join(student, course));
        assertFalse(waitlists.join(student, course));

        assertEquals(1, course.waitingStudents().size());
    }

    @Test
    void rejectJoinWhenCourseIsNotFull() {
        Course course = new Course("CSE101", 2, Set.of());

        Student student = new Student("222222222", Set.of());

        assertFalse(waitlists.join(student, course));
        assertTrue(course.waitingStudents().isEmpty());
    }

    @Test
    void promoteStudentsInFifoOrder() {
        Course course = new Course("CSE101", 1, Set.of());
        course.enrolled.add("111111111");

        Student first = new Student("222222222", Set.of());
        Student second = new Student("333333333", Set.of());

        assertTrue(waitlists.join(first, course));
        assertTrue(waitlists.join(second, course));

        course.enrolled.remove("111111111");

        assertTrue(waitlists.promote(course));
        assertTrue(course.enrolled.contains("222222222"));
        assertEquals(
            java.util.List.of("333333333"),
            course.waitingStudents()
        );
    }

    @Test
    void doNotPromoteFromEmptyQueue() {
        Course course = new Course("CSE101", 2, Set.of());

        assertFalse(waitlists.promote(course));
        assertTrue(course.enrolledStudents().isEmpty());
    }

    @Test
    void doNotPromoteWhenNoSeatIsAvailable() {
        Course course = new Course("CSE101", 1, Set.of());
        course.enrolled.add("111111111");
        course.waitlist.add("222222222");

        assertFalse(waitlists.promote(course));
        assertTrue(course.enrolled.contains("111111111"));
        assertEquals(
            java.util.List.of("222222222"),
            course.waitingStudents()
        );
    }
}

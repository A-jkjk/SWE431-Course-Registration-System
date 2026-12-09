
package registration;

import org.junit.jupiter.api.Test;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class WithdrawalServiceTest {

    @Test
    void withdrawSuccessfully() {
        Course course = new Course("CS101", 2, Set.of());
        course.enrolled.add("S001");

        WithdrawalService service = new WithdrawalService(new WaitlistService());

        boolean result = service.withdraw("S001", course);

        assertTrue(result);
        assertFalse(course.enrolledStudents().contains("S001"));
        assertEquals(2, course.availableSeats());
    }

    @Test
    void withdrawFailsWhenStudentIsNotEnrolled() {
        Course course = new Course("CS101", 2, Set.of());
        course.enrolled.add("S002");

        WithdrawalService service = new WithdrawalService(new WaitlistService());

        boolean result = service.withdraw("S001", course);

        assertFalse(result);
        assertTrue(course.enrolledStudents().contains("S002"));
        assertEquals(1, course.availableSeats());
    }

    @Test
    void withdrawLastEnrolledStudent() {
        Course course = new Course("CS101", 1, Set.of());
        course.enrolled.add("S001");

        WithdrawalService service = new WithdrawalService(new WaitlistService());

        boolean result = service.withdraw("S001", course);

        assertTrue(result);
        assertTrue(course.enrolledStudents().isEmpty());
        assertEquals(1, course.availableSeats());
    }

    @Test
    void repeatedWithdrawalFailsWithoutChangingState() {
        Course course = new Course("CS101", 2, Set.of());
        course.enrolled.add("S001");

        WithdrawalService service = new WithdrawalService(new WaitlistService());

        assertTrue(service.withdraw("S001", course));

        boolean secondResult = service.withdraw("S001", course);

        assertFalse(secondResult);
        assertTrue(course.enrolledStudents().isEmpty());
        assertEquals(2, course.availableSeats());
    }

    @Test
    void withdrawalPromotesWaitingStudent() {
        Course course = new Course("CS101", 1, Set.of());
        course.enrolled.add("S001");
        course.waitlist.add("S002");

        WithdrawalService service = new WithdrawalService(new WaitlistService());

        boolean result = service.withdraw("S001", course);

        assertTrue(result);
        assertFalse(course.enrolledStudents().contains("S001"));
        assertTrue(course.enrolledStudents().contains("S002"));
        assertTrue(course.waitingStudents().isEmpty());
        assertEquals(0, course.availableSeats());
    }
}


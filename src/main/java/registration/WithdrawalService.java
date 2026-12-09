
package registration;

// Member 4: Bisan Ibrahim
public final class WithdrawalService {
    private final WaitlistService waitlists;

    public WithdrawalService(WaitlistService waitlists) {
        this.waitlists = waitlists;
    }

    public boolean withdraw(String studentId, Course course) {
        // Return false if the student is not enrolled.
        if (!course.enrolled.contains(studentId)) {
            return false;
        }

        // Remove the student from the course.
        course.enrolled.remove(studentId);

        // Promote the next waiting student if possible.
        if (!course.waitlist.isEmpty() && course.availableSeats() > 0) {
            waitlists.promote(course);
        }

        return true;
    }
}


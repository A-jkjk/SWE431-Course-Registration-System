package registration;

// Member 3: Mohammed Salem Ekeibed
public final class EnrollmentService {
    private final WaitlistService waitlists;

    public EnrollmentService(WaitlistService waitlists) { this.waitlists = waitlists; }

    /**
     * Enrols a student whose input has already been validated and whose
     * prerequisites have already been checked by RegistrationSystem.
     *
     * Decision order:
     *   D1 already enrolled            -> DUPLICATE   (no state change)
     *   D2 already on the waitlist     -> DUPLICATE   (no state change)
     *   D3 a seat is available         -> ENROLLED    (student added to the enrolment set)
     *   D4 course is full, join queue  -> WAITLISTED  (delegated to WaitlistService)
     *      join refused by the queue   -> DUPLICATE
     *
     * @return the outcome of the enrolment attempt; never null
     */
    public EnrollmentResult enrollEligible(Student student, Course course) {
        String studentId = student.id();

        // D1: a student already holding a seat must not take a second one.
        if (course.enrolled.contains(studentId)) {
            return EnrollmentResult.DUPLICATE;
        }

        // D2: a student already waiting must not be queued or seated twice.
        if (course.waitlist.contains(studentId)) {
            return EnrollmentResult.DUPLICATE;
        }

        // D3: capacity check; availableSeats() == 0 means the course is full.
        if (course.availableSeats() > 0) {
            course.enrolled.add(studentId);
            return EnrollmentResult.ENROLLED;
        }

        // D4: the course is full, so the waitlist owner decides the outcome.
        return waitlists.join(student, course)
                ? EnrollmentResult.WAITLISTED
                : EnrollmentResult.DUPLICATE;
    }
}

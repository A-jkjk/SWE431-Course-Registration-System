package registration;

// Member 3: Mohammed Salem Ekeibed
public final class EnrollmentService {
    private final WaitlistService waitlists;
    public EnrollmentService(WaitlistService waitlists) { this.waitlists = waitlists; }
    public EnrollmentResult enrollEligible(Student student, Course course) {
        // TODO: reject duplicate enrollment/waitlist membership, enroll if a seat exists,
        // otherwise use waitlists.join(student, course). Inputs are validated and eligible.
        throw new UnsupportedOperationException("Not implemented");
    }
}

package registration;

// Member 4: Bisan Ibrahim
public final class WithdrawalService {
    private final WaitlistService waitlists;
    public WithdrawalService(WaitlistService waitlists) { this.waitlists = waitlists; }
    public boolean withdraw(String studentId, Course course) {
        // TODO: remove enrolled student, promote from queue if possible, return true.
        // Return false without changing state if student is not enrolled.
        throw new UnsupportedOperationException("Not implemented");
    }
}

package registration;

public final class RegistrationSystem {
    private final InputValidator validator = new InputValidator();
    private final EligibilityService eligibility = new EligibilityService();
    private final WaitlistService waitlists = new WaitlistService();
    private final EnrollmentService enrollment = new EnrollmentService(waitlists);
    private final WithdrawalService withdrawal = new WithdrawalService(waitlists);

    public EnrollmentResult enroll(Student student, Course course) {
        validator.validateStudentId(student.id());
        validator.validateCourseCode(course.code());
        if (!eligibility.isEligible(student, course)) return EnrollmentResult.INELIGIBLE;
        return enrollment.enrollEligible(student, course);
    }

    public boolean withdraw(String studentId, Course course) {
        validator.validateStudentId(studentId);
        validator.validateCourseCode(course.code());
        return withdrawal.withdraw(studentId, course);
    }
}

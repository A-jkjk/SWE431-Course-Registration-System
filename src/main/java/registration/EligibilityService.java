package registration;

// Member 2: Maymouna Salameh
public final class EligibilityService {
    public boolean isEligible(Student student, Course course) {
        // Eligible only if every prerequisite has been completed.
        // A course with no prerequisites is therefore open to everyone.
        return student.completedCourses().containsAll(course.prerequisites());
    }
}
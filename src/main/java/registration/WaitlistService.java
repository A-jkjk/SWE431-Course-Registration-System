
package registration;

// Member 5: Deya Eddin Ghanem
public final class WaitlistService {

    public boolean join(Student student, Course course) {
        if (student == null || course == null) {
            throw new IllegalArgumentException("Student and course cannot be null");
        }

        String studentId = student.id();

        if (studentId == null || studentId.isEmpty()) {
            throw new IllegalArgumentException("Student ID cannot be null or empty");
        }

        if (course.availableSeats() > 0) {
            return false;
        }

        if (course.enrolled.contains(studentId)
                || course.waitlist.contains(studentId)) {
            return false;
        }

        course.waitlist.addLast(studentId);
        return true;
    }

    public boolean promote(Course course) {
        if (course == null) {
            throw new IllegalArgumentException("Course cannot be null");
        }

        if (course.availableSeats() <= 0 || course.waitlist.isEmpty()) {
            return false;
        }

        String studentId = course.waitlist.removeFirst();
        course.enrolled.add(studentId);

        return true;
    }
}

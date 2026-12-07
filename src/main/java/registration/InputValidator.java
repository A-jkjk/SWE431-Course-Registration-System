package registration;

public final class InputValidator {

    public void validateStudentId(String id) {
        if (id == null || !id.matches("[0-9]{9}")) {
            throw new IllegalArgumentException(
                "Student ID must contain exactly 9 digits."
            );
        }
    }

    public void validateCourseCode(String code) {
        if (code == null || !code.matches("[A-Z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException(
                "Course code must contain 3 uppercase letters followed by 3 digits."
            );
        }
    }
}
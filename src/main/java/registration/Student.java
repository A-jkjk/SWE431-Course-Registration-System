package registration;

import java.util.Set;

public record Student(String id, Set<String> completedCourses) {
    public Student {
        completedCourses = Set.copyOf(completedCourses);
    }
}

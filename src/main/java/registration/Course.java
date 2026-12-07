package registration;

import java.util.*;

public final class Course {
    private final String code;
    private final int capacity;
    private final Set<String> prerequisites;
    final Set<String> enrolled = new LinkedHashSet<>();
    final Deque<String> waitlist = new ArrayDeque<>();

    public Course(String code, int capacity, Set<String> prerequisites) {
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be positive");
        this.code = code;
        this.capacity = capacity;
        this.prerequisites = Set.copyOf(prerequisites);
    }

    public String code() { return code; }
    public int capacity() { return capacity; }
    public Set<String> prerequisites() { return prerequisites; }
    public Set<String> enrolledStudents() { return Set.copyOf(enrolled); }
    public List<String> waitingStudents() { return List.copyOf(waitlist); }
    public int availableSeats() { return capacity - enrolled.size(); }
}

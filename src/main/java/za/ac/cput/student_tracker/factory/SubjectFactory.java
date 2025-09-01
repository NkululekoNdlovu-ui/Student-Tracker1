package za.ac.cput.student_tracker.factory;

import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.domain.Subject;

public class SubjectFactory {
    public static Subject createSubject(String name, String description, Student student) {
        return new Subject.Builder()
                .setName(name)
                .setDescription(description)
                .setStudent(student)
                .build();
    }
}
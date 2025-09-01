package za.ac.cput.student_tracker.factory;

import za.ac.cput.student_tracker.domain.Student;
import java.time.LocalDateTime;

public class StudentFactory {
    public static Student createStudent(String firstName, String lastName, String email,
                                        String password, String course, String yearLevel) {
        return new Student.Builder()
                .setFirstName(firstName)
                .setLastName(lastName)
                .setEmail(email)
                .setPassword(password)
                .setCourse(course)
                .setYearLevel(yearLevel)
                .build();
    }
}

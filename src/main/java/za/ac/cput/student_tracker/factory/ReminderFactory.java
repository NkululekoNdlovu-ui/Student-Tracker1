package za.ac.cput.student_tracker.factory;

import za.ac.cput.student_tracker.domain.Reminder;
import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.domain.Subject;
import java.time.LocalDateTime;

public class ReminderFactory {
    public static Reminder createReminder(String title, String description,
                                          Reminder.ReminderType type, LocalDateTime dueDate,
                                          Student student, Subject subject) {
        return new Reminder.Builder()
                .setTitle(title)
                .setDescription(description)
                .setType(type)
                .setDueDate(dueDate)
                .setStudent(student)
                .setSubject(subject)
                .build();
    }
}
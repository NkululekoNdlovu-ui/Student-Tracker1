package za.ac.cput.student_tracker.service;

import za.ac.cput.student_tracker.domain.Reminder;
import za.ac.cput.student_tracker.domain.Student;

import java.time.LocalDateTime;
import java.util.List;

public interface IReminderService extends IService<Reminder, String>{
    List<Reminder> findByStudent(Student student);
    List<Reminder> findByDueDateBetween(LocalDateTime start, LocalDateTime end);
    List<Reminder> findByTypeAndStudent(Reminder.ReminderType type, Student student);
}

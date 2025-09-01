package za.ac.cput.student_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.student_tracker.domain.Reminder;
import za.ac.cput.student_tracker.domain.Student;

import java.time.LocalDateTime;
import java.util.List;
@Repository
public interface ReminderRepository extends JpaRepository<Reminder, String> {
    List<Reminder> findByStudent(Student student);
    List<Reminder> findByDueDateBetween(LocalDateTime start, LocalDateTime end);
    List<Reminder> findByTypeAndStudent(Reminder.ReminderType type, Student student);
}

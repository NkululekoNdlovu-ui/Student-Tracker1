package za.ac.cput.student_tracker.service;

import org.springframework.stereotype.Service;
import za.ac.cput.student_tracker.domain.Reminder;
import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.repository.ReminderRepository;
import za.ac.cput.student_tracker.service.IReminderService;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReminderServiceImpl implements IReminderService {

    private final ReminderRepository reminderRepository;

    public ReminderServiceImpl(ReminderRepository reminderRepository) {
        this.reminderRepository = reminderRepository;
    }

    @Override
    public Reminder create(Reminder reminder) {
        return reminderRepository.save(reminder);
    }

    @Override
    public Reminder read(String id) {
        return reminderRepository.findById(id).orElse(null);
    }

    @Override
    public Reminder update(Reminder reminder) {
        return reminderRepository.save(reminder);
    }

    @Override
    public List<Reminder> getAll() {
        return reminderRepository.findAll();
    }

    @Override
    public List<Reminder> findByStudent(Student student) {
        return reminderRepository.findByStudent(student);
    }

    @Override
    public List<Reminder> findByDueDateBetween(LocalDateTime start, LocalDateTime end) {
        return reminderRepository.findByDueDateBetween(start, end);
    }

    @Override
    public List<Reminder> findByTypeAndStudent(Reminder.ReminderType type, Student student) {
        return reminderRepository.findByTypeAndStudent(type, student);
    }
}
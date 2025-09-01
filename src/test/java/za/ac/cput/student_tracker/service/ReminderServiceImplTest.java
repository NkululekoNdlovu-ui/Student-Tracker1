package za.ac.cput.student_tracker.service;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.student_tracker.domain.*;
import za.ac.cput.student_tracker.factory.*;
import za.ac.cput.student_tracker.service.IReminderService;
import za.ac.cput.student_tracker.service.ISubjectService;
import za.ac.cput.student_tracker.service.IStudentService;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class ReminderServiceImplTest {

    @Autowired
    private IReminderService reminderService;

    @Autowired
    private IStudentService studentService;

    @Autowired
    private ISubjectService subjectService;

    private static Student student;
    private static Subject subject;
    private static Reminder reminder;

    @BeforeAll
    static void setUp() {
        student = StudentFactory.createStudent(
                "Reminder",
                "Test",
                "reminder@test.com",
                "password",
                "Engineering",
                "Third Year"
        );

        subject = SubjectFactory.createSubject(
                "Software Engineering",
                "Development Principles",
                null // Will be set after student is persisted
        );

        reminder = ReminderFactory.createReminder(
                "Assignment Due",
                "Complete module 3",
                Reminder.ReminderType.ASSIGNMENT,
                LocalDateTime.now().plusDays(7),
                null, // Will be set after student is persisted
                null  // Will be set after subject is persisted
        );
    }

    @Test
    @Order(1)
    void create() {
        // First save student
        Student savedStudent = studentService.create(student);
        assertNotNull(savedStudent);

        // Create subject with persisted student
        Subject subjectWithStudent = new Subject.Builder()
                .copy(subject)
                .setStudent(savedStudent)
                .build();

        Subject savedSubject = subjectService.create(subjectWithStudent);
        assertNotNull(savedSubject);

        // Create reminder with persisted entities
        Reminder reminderWithPersistedEntities = new Reminder.Builder()
                .copy(reminder)
                .setStudent(savedStudent)
                .setSubject(savedSubject)
                .build();

        Reminder created = reminderService.create(reminderWithPersistedEntities);
        assertNotNull(created);
        assertNotNull(created.getReminderId());
        assertEquals("Assignment Due", created.getTitle());

        reminder = created;
    }

    @Test
    @Order(2)
    void read() {
        Reminder found = reminderService.read(reminder.getReminderId());
        assertNotNull(found);
        assertEquals(reminder.getReminderId(), found.getReminderId());
        assertEquals("Assignment Due", found.getTitle());
    }

    @Test
    @Order(3)
    void update() {
        Reminder updated = new Reminder.Builder()
                .copy(reminder)
                .setTitle("Updated Assignment")
                .setDescription("Updated description")
                .build();

        Reminder result = reminderService.update(updated);
        assertNotNull(result);
        assertEquals("Updated Assignment", result.getTitle());
        assertEquals("Updated description", result.getDescription());

        reminder = result;
    }

    @Test
    @Order(4)
    void getAll() {
        List<Reminder> reminders = reminderService.getAll();
        assertNotNull(reminders);
        assertTrue(reminders.size() > 0);
    }

    @Test
    @Order(5)
    void findByStudent() {
        List<Reminder> reminders = reminderService.findByStudent(student);
        assertNotNull(reminders);
        assertTrue(reminders.size() > 0);
        assertEquals(reminder.getReminderId(), reminders.get(0).getReminderId());
    }

    @Test
    @Order(6)
    void findByDueDateBetween() {
        LocalDateTime now = LocalDateTime.now();
        List<Reminder> reminders = reminderService.findByDueDateBetween(
                now,
                now.plusDays(8)
        );
        assertNotNull(reminders);
        assertTrue(reminders.size() > 0);
    }

    @Test
    @Order(7)
    void findByTypeAndStudent() {
        List<Reminder> reminders = reminderService.findByTypeAndStudent(
                Reminder.ReminderType.ASSIGNMENT,
                student
        );
        assertNotNull(reminders);
        assertTrue(reminders.size() > 0);
        assertEquals("Updated Assignment", reminders.get(0).getTitle());
    }
}
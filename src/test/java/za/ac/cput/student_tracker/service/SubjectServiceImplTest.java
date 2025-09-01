package za.ac.cput.student_tracker.service;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.domain.Subject;
import za.ac.cput.student_tracker.factory.StudentFactory;
import za.ac.cput.student_tracker.factory.SubjectFactory;
import za.ac.cput.student_tracker.service.ISubjectService;
import za.ac.cput.student_tracker.service.IStudentService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class SubjectServiceImplTest {

    @Autowired
    private ISubjectService subjectService;

    @Autowired
    private IStudentService studentService;

    private static Student student;
    private static Subject subject;

    @BeforeAll
    static void setUp() {
        student = StudentFactory.createStudent(
                "Test",
                "Student",
                "test@student.com",
                "password",
                "Computer Science",
                "First Year"
        );

        subject = SubjectFactory.createSubject(
                "Mathematics",
                "Advanced Calculus",
                null // Student will be set after creation
        );
    }

    @Test
    @Order(1)
    void create() {
        // First save the student
        Student savedStudent = studentService.create(student);
        assertNotNull(savedStudent);

        // Create new subject with the persisted student
        Subject subjectWithStudent = new Subject.Builder()
                .copy(subject)
                .setStudent(savedStudent)
                .build();

        Subject created = subjectService.create(subjectWithStudent);
        assertNotNull(created);
        assertNotNull(created.getSubjectId());
        assertEquals("Mathematics", created.getName());
        assertEquals(savedStudent.getStudentId(), created.getStudent().getStudentId());

        subject = created;
    }

    @Test
    @Order(2)
    void read() {
        Subject found = subjectService.read(subject.getSubjectId());
        assertNotNull(found);
        assertEquals(subject.getSubjectId(), found.getSubjectId());
        assertEquals("Mathematics", found.getName());
    }

    @Test
    @Order(3)
    void update() {
        Subject updated = new Subject.Builder()
                .copy(subject)
                .setDescription("Updated Description")
                .build();

        Subject result = subjectService.update(updated);
        assertNotNull(result);
        assertEquals("Updated Description", result.getDescription());
    }

    @Test
    @Order(4)
    void getAll() {
        List<Subject> subjects = subjectService.getAll();
        assertNotNull(subjects);
        assertTrue(subjects.size() > 0);
    }

    @Test
    @Order(5)
    void findByStudent() {
        List<Subject> subjects = subjectService.findByStudent(student);
        assertNotNull(subjects);
        assertTrue(subjects.size() > 0);
    }

    @Test
    @Order(6)
    void findByNameContainingIgnoreCase() {
        List<Subject> subjects = subjectService.findByNameContainingIgnoreCase("math");
        assertNotNull(subjects);
        assertTrue(subjects.size() > 0);
    }
}
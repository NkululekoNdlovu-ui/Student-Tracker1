package za.ac.cput.student_tracker.service;

import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.factory.StudentFactory;
import za.ac.cput.student_tracker.service.IStudentService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class StudentServiceImplTest {

    @Autowired
    private IStudentService studentService;

    private static Student student1;
    private static Student student2;

    @BeforeAll
    static void setUp() {
        // Create test students
        student1 = StudentFactory.createStudent(
                "John",
                "Doe",
                "john.doe@student.com",
                "password123",
                "Computer Science",
                "Third Year"
        );

        student2 = StudentFactory.createStudent(
                "Jane",
                "Smith",
                "jane.smith@student.com",
                "password456",
                "Information Technology",
                "Second Year"
        );
    }

    @Test
    @Order(1)
    void createStudent1() {
        Student created = studentService.create(student1);
        assertNotNull(created);
        assertNotNull(created.getStudentId());
        assertEquals("John", created.getFirstName());
        assertEquals("Doe", created.getLastName());
        assertEquals("Computer Science", created.getCourse());

        student1 = created; // Update with persisted student
    }

    @Test
    @Order(2)
    void createStudent2() {
        Student created = studentService.create(student2);
        assertNotNull(created);
        assertNotNull(created.getStudentId());
        assertEquals("Jane", created.getFirstName());
        assertEquals("Smith", created.getLastName());
        assertEquals("Information Technology", created.getCourse());

        student2 = created; // Update with persisted student
    }

    @Test
    @Order(3)
    void readStudent1() {
        Student found = studentService.read(student1.getStudentId());
        assertNotNull(found);
        assertEquals(student1.getStudentId(), found.getStudentId());
        assertEquals("John", found.getFirstName());
    }

    @Test
    @Order(4)
    void updateStudent1() {
        Student updatedStudent = new Student.Builder()
                .copy(student1)
                .setFirstName("John Updated")
                .setEmail("john.updated@student.com")
                .setYearLevel("Fourth Year")
                .build();

        Student updated = studentService.update(updatedStudent);
        assertNotNull(updated);
        assertEquals("John Updated", updated.getFirstName());
        assertEquals("john.updated@student.com", updated.getEmail());
        assertEquals("Fourth Year", updated.getYearLevel());

        student1 = updated; // Update reference
    }

    @Test
    @Order(5)
    void getAllStudents() {
        List<Student> students = studentService.getAll();
        assertNotNull(students);
        assertEquals(2, students.size());
        assertTrue(students.stream().anyMatch(s -> s.getStudentId().equals(student1.getStudentId())));
        assertTrue(students.stream().anyMatch(s -> s.getStudentId().equals(student2.getStudentId())));
    }

    @Test
    @Order(6)
    void findByEmailAndPassword() {
        List<Student> result = studentService.findByEmailAndPassword(
                "john.updated@student.com",
                "password123"
        );
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("John Updated", result.get(0).getFirstName());
    }

    @Test
    @Order(7)
    void findByCourse() {
        List<Student> computerScienceStudents = studentService.findByCourse("Computer Science");
        assertNotNull(computerScienceStudents);
        assertEquals(1, computerScienceStudents.size());
        assertEquals("John Updated", computerScienceStudents.get(0).getFirstName());

        List<Student> itStudents = studentService.findByCourse("Information Technology");
        assertNotNull(itStudents);
        assertEquals(1, itStudents.size());
        assertEquals("Jane", itStudents.get(0).getFirstName());
    }

    // Note: Delete tests are commented out since your delete method is commented in the service
    /*
    @Test
    @Order(8)
    void deleteStudent1() {
        boolean deleted = studentService.delete(student1.getStudentId());
        assertTrue(deleted);
    }

    @Test
    @Order(9)
    void deleteStudent2() {
        boolean deleted = studentService.delete(student2.getStudentId());
        assertTrue(deleted);
    }
    */
}
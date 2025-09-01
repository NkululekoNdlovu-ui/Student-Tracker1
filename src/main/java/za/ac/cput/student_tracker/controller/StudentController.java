package za.ac.cput.student_tracker.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import za.ac.cput.student_tracker.domain.Administrator;
import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.service.IAdministratorService;
import za.ac.cput.student_tracker.service.IStudentService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final IStudentService studentService;
    private final IAdministratorService administratorService; // 👈 add this

    @Autowired
    public StudentController(IStudentService studentService,
                             IAdministratorService administratorService) {
        this.studentService = studentService;
        this.administratorService = administratorService;
    }

    // ✅ Get all students
    @GetMapping("/getAll")
    public ResponseEntity<List<Student>> getAllStudents() {
        List<Student> students = studentService.getAll();
        return ResponseEntity.ok(students);
    }

    // Signup
    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody Student student) {
        Student createdStudent = studentService.create(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
    }

    // Login (for both Students and Admins)
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> credentials) {
        String email = credentials.get("email");
        String password = credentials.get("password");

        // Check student login
        List<Student> students = studentService.findByEmailAndPassword(email, password);
        if (!students.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "role", "student",
                    "student", students.get(0)
            ));
        }

        // Check admin login
        List<Administrator> admins = administratorService.findByEmailAndPassword(email, password);
        if (!admins.isEmpty()) {
            return ResponseEntity.ok(Map.of(
                    "success", true,
                    "role", "admin",
                    "admin", admins.get(0)
            ));
        }

        // Invalid login
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of(
                "success", false,
                "message", "Invalid email or password"
        ));
    }
}

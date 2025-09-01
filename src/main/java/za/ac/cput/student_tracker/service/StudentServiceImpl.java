package za.ac.cput.student_tracker.service;

import org.springframework.stereotype.Service;
import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.factory.StudentFactory;
import za.ac.cput.student_tracker.repository.StudentRepository;

import java.util.List;
@Service
public class StudentServiceImpl  implements IStudentService{

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public Student create(Student student) {
        return studentRepository.save(StudentFactory.createStudent(
                student.getFirstName(),
                student.getLastName(),
                student.getEmail(),
                student.getPassword(),
                student.getCourse(),
                student.getYearLevel()
        ));
    }

    @Override
    public Student read(String id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student update(Student student) {
        return studentRepository.save(student);
    }

    @Override
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @Override
    public List<Student> findByEmailAndPassword(String email, String password) {
        return studentRepository.findByEmailAndPassword(email, password);
    }

    @Override
    public List<Student> findByCourse(String course) {
        return studentRepository.findByCourse(course);
    }
}


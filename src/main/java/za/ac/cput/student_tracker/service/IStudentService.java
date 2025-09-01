package za.ac.cput.student_tracker.service;

import za.ac.cput.student_tracker.domain.Student;

import java.util.List;

public interface IStudentService extends IService<Student, String>{
    List<Student> findByEmailAndPassword(String email, String password);
    List<Student> findByCourse(String course);
    List<Student> getAll();
}

package za.ac.cput.student_tracker.service;

import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.domain.Subject;

import java.util.List;

public interface ISubjectService extends IService<Subject, String>{
    List<Subject> findByStudent(Student student);
    List<Subject> findByNameContainingIgnoreCase(String name);
}

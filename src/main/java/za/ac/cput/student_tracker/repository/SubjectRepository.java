package za.ac.cput.student_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.domain.Subject;

import java.util.List;
@Repository
public interface SubjectRepository extends JpaRepository<Subject, String> {
    List<Subject> findByStudent(Student student);
    List<Subject> findByNameContainingIgnoreCase(String name);
}

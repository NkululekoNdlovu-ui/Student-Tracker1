package za.ac.cput.student_tracker.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.cput.student_tracker.domain.Student;

import java.util.List;
import java.util.Optional;
@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    Optional<Student> findByEmail(String email);
    List<Student> findByEmailAndPassword(String email, String password);
    List<Student> findByCourse(String course);
}

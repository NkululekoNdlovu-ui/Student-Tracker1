package za.ac.cput.student_tracker.service;

import org.springframework.stereotype.Service;
import za.ac.cput.student_tracker.domain.Student;
import za.ac.cput.student_tracker.domain.Subject;
import za.ac.cput.student_tracker.factory.SubjectFactory;
import za.ac.cput.student_tracker.repository.SubjectRepository;

import java.util.List;
@Service
public class SubjectServiceImpl implements ISubjectService{
    private final SubjectRepository subjectRepository;

    public SubjectServiceImpl(SubjectRepository subjectRepository) {
        this.subjectRepository = subjectRepository;
    }

    @Override
    public Subject create(Subject subject) {
        return subjectRepository.save(SubjectFactory.createSubject(
                subject.getName(),
                subject.getDescription(),
                subject.getStudent()
        ));
    }

    @Override
    public Subject read(String id) {
        return subjectRepository.findById(id).orElse(null);
    }

    @Override
    public Subject update(Subject subject) {
        return subjectRepository.save(subject);
    }

    @Override
    public List<Subject> getAll() {
        return subjectRepository.findAll();
    }

    @Override
    public List<Subject> findByStudent(Student student) {
        return subjectRepository.findByStudent(student);
    }

    @Override
    public List<Subject> findByNameContainingIgnoreCase(String name) {
        return subjectRepository.findByNameContainingIgnoreCase(name);
    }
}

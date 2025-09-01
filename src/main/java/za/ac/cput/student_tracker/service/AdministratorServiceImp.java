package za.ac.cput.student_tracker.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import za.ac.cput.student_tracker.domain.Administrator;
import za.ac.cput.student_tracker.repository.AdministratorRepository;

import java.util.List;
@Service
public class AdministratorServiceImp implements IAdministratorService {
    private AdministratorRepository administratorRepository;

    @Autowired
    public AdministratorServiceImp(AdministratorRepository administratorRepository) {
        this.administratorRepository = administratorRepository;
    }

    @Override
    public Administrator create(Administrator administrator) {
        return this.administratorRepository.save(administrator);
    }

    @Override
    public Administrator read(Long id) {
        return  administratorRepository.findById(id).orElse(null);
    }

    @Override
    public Administrator update(Administrator administrator) {
        return administratorRepository.save(administrator);
    }
    @Override
    public List<Administrator> getAll() {
        return administratorRepository.findAll();
    }

    @Override
    public List<Administrator> findByEmailAndPassword(String email, String password) {
        System.out.println("Searching for email: '" + email + "' and password: '" + password + "'");

        List<Administrator> result = this.administratorRepository.findByEmailAndPassword(email, password);
        System.out.println("Found " + result.size() + " administrator");

        return result;
    }
}

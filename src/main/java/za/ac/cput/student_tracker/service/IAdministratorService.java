package za.ac.cput.student_tracker.service;

import za.ac.cput.student_tracker.domain.Administrator;

import java.util.List;

public interface IAdministratorService extends IService <Administrator, Long>{
    List<Administrator> findByEmailAndPassword(String email, String password);
}

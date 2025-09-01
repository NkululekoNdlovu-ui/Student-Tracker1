package za.ac.cput.student_tracker.factory;

import za.ac.cput.student_tracker.domain.Administrator;
import za.ac.cput.student_tracker.util.Helper;

public class AdministratorFactory {
    public static Administrator createAdministrator(String username, String email, String password) {

//        Long adminId = Long.valueOf(Helper.generateId());

        if(( Helper.isNullOrEmpty(username) || Helper.isNullOrEmpty(password))){
            return null;
        }
        return new Administrator.Builder()
                .setUsername(username)
                .setEmail(email)
                .setPassword(password)
                .build();

    }
}

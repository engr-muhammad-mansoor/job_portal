package com.example.JobPortal.model;

import com.example.JobPortal.entity.User;
import lombok.Data;

@Data
public class UserRegistrationModel {
   /* @Autowired
    private  BCryptPasswordEncoder passwordEncoder;*/

    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private boolean status;
    public User dissemble() {
        User user = new User();
        user.setEmail(this.email);
        user.setFirstName(this.firstName);
        user.setLastName(this.lastName);
        user.setPassword(this.password);
        return user;
    }
    public UserRegistrationModel assemble(User user) {
        UserRegistrationModel userRegistrationModel = new UserRegistrationModel();
        userRegistrationModel.setEmail(user.getEmail());
        userRegistrationModel.setFirstName(user.getFirstName());
        userRegistrationModel.setLastName(user.getLastName());
        userRegistrationModel.setPassword(user.getPassword());
        return userRegistrationModel;
    }
}


package com.example.JobPortal.model;

import com.example.JobPortal.entity.User;
import lombok.Data;

@Data
public class CompanyAdminModel {
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String companyName;

    public User dissemble(){
        User user=new User();
        user.setFirstName(this.firstName);
        user.setLastName(this.lastName);
        user.setEmail(this.email);
        user.setPassword(this.password);
        return user;
    }
}

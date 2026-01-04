package com.example.JobPortal.model;

import com.example.JobPortal.entity.User;
import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Data
public class CompanyUserModel {

    private long userId;
    private String firstName;
    private String lastName;
    private String email;
    private String password;
    private String role;
    BCryptPasswordEncoder bCryptPasswordEncoder=new BCryptPasswordEncoder();
    public User dissemble(){
        User user=new User();
        user.setFirstName(this.firstName);
        user.setLastName(this.lastName);
        user.setEmail(this.email);
        user.setPassword(bCryptPasswordEncoder.encode(this.password));
        return user;
    }
    public CompanyUserModel assemble(User user){
        CompanyUserModel companyUserModel=new CompanyUserModel();
        companyUserModel.setEmail(user.getEmail());
        companyUserModel.setRole(user.getRole().getRoleName());
        return companyUserModel;
    }
}

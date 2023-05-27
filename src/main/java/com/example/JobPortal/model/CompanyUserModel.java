package com.example.JobPortal.model;

import com.example.JobPortal.entity.User;
import lombok.Data;

@Data
public class CompanyUserModel {

    private String email;
    private AdminModel adminModel;
    public User dissemble(){
        User user=new User();
        user.setFirstName(adminModel.getFirstName());
        user.setLastName(adminModel.getLastName());
        user.setEmail(adminModel.getEmail());
        user.setPassword(adminModel.getPassword());
        return user;
    }
}

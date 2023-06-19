package com.example.JobPortal.model;

import com.example.JobPortal.entity.User;
import lombok.Data;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Data
public class AdminModel {
    private long id;
    private String firstName;
    private String lastName;
    private String email;
    private String companyName;
    public AdminModel assemble(User user){
        AdminModel adminModel=new AdminModel();
        adminModel.setFirstName(user.getFirstName());
        adminModel.setLastName(user.getLastName());
        adminModel.setEmail(user.getEmail());
        adminModel.setCompanyName(user.getCompany().getName());
        return adminModel;
    }
}

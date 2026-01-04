package com.example.JobPortal.model;

import com.example.JobPortal.entity.User;
import lombok.Data;

@Data
public class ViewUserModel {
    private String email;
    private String roleName;
    public ViewUserModel assemble(User user){
        ViewUserModel viewUserModel=new ViewUserModel();
        viewUserModel.setEmail(user.getEmail());
        viewUserModel.setRoleName(user.getRole().getRoleName());
        return viewUserModel;
    }
}

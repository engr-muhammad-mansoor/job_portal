package com.example.JobPortal.model;

import com.example.JobPortal.entity.Role;
import com.example.JobPortal.entity.User;
import lombok.Data;

@Data
public class UserLoginModel {
    private String email;
    private String RoleName;
    private long RoleId;

    public UserLoginModel assemble(User user){
        UserLoginModel userLoginModel=new UserLoginModel();
        userLoginModel.setEmail(user.getEmail());
        userLoginModel.setRoleName(user.getRole().getRoleName());
        userLoginModel.setRoleId(user.getRole().getId() );
        return userLoginModel;
    }

}

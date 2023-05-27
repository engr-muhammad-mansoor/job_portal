package com.example.JobPortal.model;

import com.example.JobPortal.entity.Role;
import com.example.JobPortal.entity.User;
import lombok.Data;

@Data
public class RoleModel {
    private long id;
    private String roleName;
    public Role dissemble()
    {
        Role role=new Role();
        role.setId(this.id);
        role.setRoleName(this.roleName);
        return role;
    }


}

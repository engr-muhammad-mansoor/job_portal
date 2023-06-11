package com.example.JobPortal.repository;

import com.example.JobPortal.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {
    public Role findByRoleNameIgnoreCase(String checkRole);
    public Role findRoleById(long id);
    public Role findRoleByUser_EmailIgnoreCase(String email);


}

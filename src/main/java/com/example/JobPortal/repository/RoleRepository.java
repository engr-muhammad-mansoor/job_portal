package com.example.JobPortal.repository;

import com.example.JobPortal.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role,Long> {
    public Role findByRoleName(String checkRole);
    public Role findRoleById(long id);
}

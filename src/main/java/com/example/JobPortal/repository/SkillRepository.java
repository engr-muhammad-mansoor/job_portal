package com.example.JobPortal.repository;

import com.example.JobPortal.entity.UserSkill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface SkillRepository extends JpaRepository<UserSkill,Long> {
   List<UserSkill> findByUser_Id(long id);
   List<UserSkill> findBySkillContainingIgnoreCase(String skillName);
}

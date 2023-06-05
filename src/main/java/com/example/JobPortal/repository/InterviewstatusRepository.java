package com.example.JobPortal.repository;


import com.example.JobPortal.entity.InterviewStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InterviewstatusRepository extends JpaRepository<InterviewStatus,Long> {
    public InterviewStatus findInterviewStatusById(long id);
}

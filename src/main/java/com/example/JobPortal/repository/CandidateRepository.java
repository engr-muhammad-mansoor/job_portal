package com.example.JobPortal.repository;

import com.example.JobPortal.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CandidateRepository extends JpaRepository<Candidate,Long> {
    public Candidate findCandidateById(long id);
    public List<Candidate> findCandidateByUser_Id(long id);
}

package com.example.JobPortal.repository;

import com.example.JobPortal.entity.Round;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RoundRepository extends JpaRepository<Round,Long> {

    List<Round> findByCandidate_Id(long id);
    Round findRoundById(long id);
}

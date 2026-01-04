package com.example.JobPortal.repository;

import com.example.JobPortal.entity.InterviewQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewQuestionRepository extends JpaRepository<InterviewQuestion,Long> {
    List<InterviewQuestion> findInterviewQuestionByRound_Id(long id);
}

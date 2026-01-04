package com.example.JobPortal.repository;

import com.example.JobPortal.entity.Feedback;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeedbackRepository extends JpaRepository<Feedback,Long> {
    Feedback findFeedbackByCandidate_Id(long id);
}

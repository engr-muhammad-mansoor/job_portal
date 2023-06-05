package com.example.JobPortal.repository;

import com.example.JobPortal.entity.ApplyJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface ApplyJobRepository extends JpaRepository<ApplyJob,Long> {
    public List<ApplyJob> findAllJobByUser_Id(long userId);
    public List<ApplyJob> findAllApplyJobByUser_Email(String email);
    public ApplyJob findApplyJobByUser_EmailAndJob_Id(String email, long id);
    public List<ApplyJob> findApplyJobByUser_Id(long id);
    public List<ApplyJob> findApplyJobByJob_Id(long id);
    public ApplyJob findApplyJobById(long id);
}

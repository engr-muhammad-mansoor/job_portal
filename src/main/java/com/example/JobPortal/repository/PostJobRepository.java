package com.example.JobPortal.repository;

import com.example.JobPortal.entity.PostJob;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PostJobRepository extends JpaRepository<PostJob, Long> {
 public PostJob findPostJobByJob_Id(long id);
 public List<PostJob> findPostJobByCompany_Id(Long id);

}

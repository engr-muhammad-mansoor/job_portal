package com.example.JobPortal.repository;

import com.example.JobPortal.entity.Invite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface InviteRepository extends JpaRepository<Invite,Long> {
    List<Invite> findInviteByUser_Id(long id);
    Invite findInviteByUser_IdAndJob_Id(long UserId,long job_Id);
    Invite findInviteById(long id);
}

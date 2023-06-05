package com.example.JobPortal.model;

import com.example.JobPortal.entity.ApplyJob;
import lombok.Data;

@Data
public class ListOfUsersApplyJobs {
    private String email;
    private long applyJobId;

    public ListOfUsersApplyJobs assemble(ApplyJob applyJob){
        ListOfUsersApplyJobs listOfUsersApplyJobs=new ListOfUsersApplyJobs();
        listOfUsersApplyJobs.setEmail(applyJob.getUser().getEmail());
        listOfUsersApplyJobs.setApplyJobId(applyJob.getId());
        return listOfUsersApplyJobs;
    }
}

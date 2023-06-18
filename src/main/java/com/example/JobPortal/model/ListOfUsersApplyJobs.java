package com.example.JobPortal.model;

import com.example.JobPortal.entity.ApplyJob;
import lombok.Data;

@Data
public class ListOfUsersApplyJobs {
    private long resumeId;
    private String email;
    private String resumeName;
    private long applyJobId;
    public ListOfUsersApplyJobs assemble(ApplyJob applyJob){
        ListOfUsersApplyJobs listOfUsersApplyJobs=new ListOfUsersApplyJobs();
        listOfUsersApplyJobs.setResumeId(applyJob.getResume().getId());
        listOfUsersApplyJobs.setEmail(applyJob.getUser().getEmail());
        listOfUsersApplyJobs.setApplyJobId(applyJob.getId());
        listOfUsersApplyJobs.setResumeName(applyJob.getResume().getName());
        return listOfUsersApplyJobs;
    }
}

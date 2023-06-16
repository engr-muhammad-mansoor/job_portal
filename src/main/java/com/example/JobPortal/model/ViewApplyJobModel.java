package com.example.JobPortal.model;

import com.example.JobPortal.entity.ApplyJob;
import com.example.JobPortal.entity.Job;
import lombok.Data;

import java.util.Date;
@Data
public class ViewApplyJobModel {
    private String title;
    private java.time.LocalDateTime date;
    private String company;
    public ViewApplyJobModel assemble(ApplyJob applyJob){
        ViewApplyJobModel viewApplyJobModel=new ViewApplyJobModel();
        viewApplyJobModel.setTitle(applyJob.getPostJob().getJob().getTitle());
        viewApplyJobModel.setDate(applyJob.getPostJob().getJob().getDate());
        viewApplyJobModel.setCompany(applyJob.getPostJob().getCompany().getName());
        return viewApplyJobModel;
    }
}

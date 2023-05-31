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
        viewApplyJobModel.setTitle(applyJob.getJob().getTitle());
        viewApplyJobModel.setDate(applyJob.getJob().getDate());
        viewApplyJobModel.setCompany(applyJob.getJob().getCompany());
        return viewApplyJobModel;
    }
}

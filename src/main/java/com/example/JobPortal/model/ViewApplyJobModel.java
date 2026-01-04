package com.example.JobPortal.model;

import com.example.JobPortal.entity.Candidate;
import lombok.Data;

@Data
public class ViewApplyJobModel {
    private long id;
    private String title;
    private String date;
    private String companyName;
    public ViewApplyJobModel assemble(Candidate candidate){
        ViewApplyJobModel viewApplyJobModel=new ViewApplyJobModel();
        viewApplyJobModel.setId(candidate.getId());
        viewApplyJobModel.setTitle(candidate.getJobTitle());
        viewApplyJobModel.setDate(candidate.getDate());
        viewApplyJobModel.setCompanyName(candidate.getCompanyName());
        return viewApplyJobModel;
    }
}

package com.example.JobPortal.model;

import com.example.JobPortal.entity.Candidate;
import lombok.Data;

@Data
public class AddSummaryModel {
    private long userId;
    private String title;
    private String companyName;
    private String date;
    public Candidate dissemble(){
        Candidate candidate=new Candidate();
        candidate.setJobTitle(this.title);
        candidate.setCompanyName(this.getCompanyName());
        candidate.setDate(this.date);
        return candidate;
    }

}

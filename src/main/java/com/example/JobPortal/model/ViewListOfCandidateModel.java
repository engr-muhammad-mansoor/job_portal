package com.example.JobPortal.model;

import com.example.JobPortal.entity.UserSkill;
import lombok.Data;

@Data
public class ViewListOfCandidateModel {
    private long id;
    private String email;
    public ViewListOfCandidateModel assemble(UserSkill userSkill){
        ViewListOfCandidateModel viewListOfCandidateModel=new ViewListOfCandidateModel();
        viewListOfCandidateModel.setId(userSkill.getUser().getId());
        viewListOfCandidateModel.setEmail(userSkill.getUser().getEmail());
        return viewListOfCandidateModel;
    }
}

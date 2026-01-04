package com.example.JobPortal.model;

import com.example.JobPortal.entity.UserSkill;
import lombok.Data;

@Data
public class ViewSkillsModel {
    private long id;
    private String skillName;
    public ViewSkillsModel assemble(UserSkill userSkill){
        ViewSkillsModel viewSkillsModel=new ViewSkillsModel();
        viewSkillsModel.setId(userSkill.getId());
        viewSkillsModel.setSkillName(userSkill.getSkill());
        return viewSkillsModel;
    }
}

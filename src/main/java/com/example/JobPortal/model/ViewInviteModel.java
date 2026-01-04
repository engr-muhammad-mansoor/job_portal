package com.example.JobPortal.model;

import com.example.JobPortal.entity.Invite;
import lombok.Data;

@Data
public class ViewInviteModel {
    private Long id;
    private String title;
    private String description;
    private long salary;
    private String address;
    private String companyName;

    public ViewInviteModel assemble(Invite invite){
        ViewInviteModel viewInviteModel=new ViewInviteModel();
        viewInviteModel.setId(invite.getJob().getId());
        viewInviteModel.setTitle(invite.getJob().getTitle());
        viewInviteModel.setDescription(invite.getJob().getDescription());
        viewInviteModel.setCompanyName(invite.getJob().getCompany().getName());
        viewInviteModel.setSalary(invite.getJob().getSalary());
        viewInviteModel.setAddress(invite.getJob().getAddress());
        return viewInviteModel;
    }

}

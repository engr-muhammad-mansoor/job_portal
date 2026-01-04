package com.example.JobPortal.model;

import com.example.JobPortal.entity.Invite;
import lombok.Data;

@Data
public class SendInviteModel {
    private long userId;
    private long jobId;
}

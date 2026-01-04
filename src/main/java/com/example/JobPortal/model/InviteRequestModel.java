package com.example.JobPortal.model;

import lombok.Data;

@Data
public class InviteRequestModel {
    private Boolean status;
    private long userId;
    private long jobId;
}

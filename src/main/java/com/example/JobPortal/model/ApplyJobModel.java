package com.example.JobPortal.model;

import lombok.Data;

@Data
public class ApplyJobModel {
    private String email;
    private java.time.LocalDateTime date;
    private Long jobId;

}

package com.example.JobPortal.model;

import lombok.Data;

@Data
public class ApplyJobModel {
    private String email;
    private long contact;
    private String city;
    private String resume;
    private java.time.LocalDateTime date;


}

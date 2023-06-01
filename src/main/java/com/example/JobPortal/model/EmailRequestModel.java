package com.example.JobPortal.model;

import lombok.Data;

@Data
public class EmailRequestModel {
    private String subject;
    private String to;
    private String message;

}

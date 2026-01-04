package com.example.JobPortal.model;

import com.example.JobPortal.entity.Feedback;
import lombok.Data;

@Data
public class FeedbackRequestModel {
    private long candidateId;
    private String email;
    private String message;

    public Feedback dissemble(){
        Feedback feedback=new Feedback();
        feedback.setEmail(this.email);
        feedback.setMessage(this.message);
        return feedback;
    }

}

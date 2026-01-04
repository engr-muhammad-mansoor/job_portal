package com.example.JobPortal.model;
import com.example.JobPortal.entity.Feedback;
import lombok.Data;
@Data
public class ViewFeedbackModel {
 private String email;
 private String message;
 private String feedbackResponse;
 public ViewFeedbackModel assemble(Feedback feedback){
     ViewFeedbackModel viewFeedbackModel=new ViewFeedbackModel();
     viewFeedbackModel.setEmail(feedback.getEmail());
     viewFeedbackModel.setMessage(feedback.getMessage());
     viewFeedbackModel.setFeedbackResponse(feedback.getFeedbackResponse());
     return viewFeedbackModel;
 }
}

package com.example.JobPortal.model;

import com.example.JobPortal.entity.InterviewQuestion;
import lombok.Data;

@Data
public class ViewQuestionModel {
    private long id;
    private String question;
    private String answer;
    public ViewQuestionModel assemble(InterviewQuestion interviewQuestion){
       ViewQuestionModel viewQuestionModel=new ViewQuestionModel();
       viewQuestionModel.setId(interviewQuestion.getId());
       viewQuestionModel.setQuestion(interviewQuestion.getQuestion());
       viewQuestionModel.setAnswer(interviewQuestion.getAnswer());
        return viewQuestionModel;
    }
}

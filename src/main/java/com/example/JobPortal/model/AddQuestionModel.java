package com.example.JobPortal.model;

import com.example.JobPortal.entity.InterviewQuestion;
import lombok.Data;

@Data
public class AddQuestionModel {
    private long RoundId;
    private String question;
    private String answer;
    public InterviewQuestion dissemble(){
        InterviewQuestion interviewQuestion=new InterviewQuestion();
        interviewQuestion.setQuestion(this.question);
        interviewQuestion.setAnswer(this.answer);
        return interviewQuestion;
    }
}

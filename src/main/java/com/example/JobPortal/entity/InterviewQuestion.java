package com.example.JobPortal.entity;

import lombok.Data;

import javax.persistence.*;
@Data
@Entity
@Table(name = "interviewquestion")
public class InterviewQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;
    @Column(name = "question")
    private String question;
    @Column(name = "answer")
    private String answer;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "round_id")
    private Round round;

}

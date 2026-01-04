package com.example.JobPortal.entity;

import lombok.Data;

import javax.persistence.*;
import java.util.List;

@Data
@Entity
@Table(name = "round")
public class Round {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "round_name")
    private String roundName;
    @Column(name = "note")
    private String note;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "candidate_id")
    private Candidate candidate;
    @OneToMany(mappedBy = "round",cascade = CascadeType.ALL)
    private List<InterviewQuestion> interviewQuestion;
}

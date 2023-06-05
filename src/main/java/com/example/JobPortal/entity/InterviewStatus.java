package com.example.JobPortal.entity;
import lombok.Data;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Data
@Table(name = "interview_status")
public class InterviewStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "status_name")
    private String StatusName;
    @Column(name = "message")
    private String Message;
    @OneToMany(mappedBy = "interviewStatus")
    private List<Interview> interview;
}

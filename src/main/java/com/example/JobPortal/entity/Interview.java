package com.example.JobPortal.entity;

import lombok.Data;

import javax.persistence.*;
import java.util.List;

@Entity
@Data
public class Interview {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private long id;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "applyJob_id")
    private ApplyJob applyJob;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "interviewstatus_id")
    private InterviewStatus interviewStatus;

}

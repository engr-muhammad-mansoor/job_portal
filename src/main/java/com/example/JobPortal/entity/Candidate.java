package com.example.JobPortal.entity;

import lombok.Data;

import javax.persistence.*;
import java.util.List;
@Data
@Entity
@Table(name = "candidate")
public class Candidate {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "job_tile")
    private String jobTitle;
    @Column(name = "company_name")
    private String companyName;
    @Column(name = "date")
    private String date;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;
    @OneToMany(mappedBy = "candidate",cascade = CascadeType.ALL)
    private List<Round> round;
    @OneToMany(mappedBy = "candidate",cascade = CascadeType.ALL)
    private List<Feedback> feedback;

}

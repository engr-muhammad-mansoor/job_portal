package com.example.JobPortal.entity;
import lombok.Data;
import jakarta.persistence.*;
import java.util.Date;
import java.util.List;

@Entity
@Data
@Table(name = "applyjob")
public class ApplyJob {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;
    @Column(name = "date")
    private java.time.LocalDateTime date;
    //Creating relation between UserRole and apply jobs
    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    //Creating relation between apply job and job
    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;
    @OneToMany(mappedBy = "applyJob")
    private List<Interview> interview;
}

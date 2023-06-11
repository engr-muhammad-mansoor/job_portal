package com.example.JobPortal.controller;
import com.example.JobPortal.model.*;
import com.example.JobPortal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/home")
public class HomeController {
  @Autowired
    private JobService JobService;


    @GetMapping(path = "/job")
    public ResponseEntity <List<JobModel>> showAllJobs() {
        return ResponseEntity
                .ok()
                .body(JobService.showAllJobs());
    }
    @PostMapping(path = "job/{jobId}")
    public ResponseEntity<JobModel>showJob(@PathVariable("jobId") long id){
        return ResponseEntity
                .ok()
                .body(JobService.showJob(id));

    }

    @PostMapping(path = "findjob/{JobTitle}/{Address}")
    public ResponseEntity<List<JobModel>> findJobByTitle(@PathVariable("JobTitle") String searchJob,String address) {
        return ResponseEntity
                .ok()
                .body(JobService.showAllJobsByTitle(searchJob,address ));
    }


    @PostMapping(path = "applyjob")
    public ResponseEntity<String> applyForJob(@RequestBody ApplyJobModel applyJobModel) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(JobService.applyForJob(applyJobModel));
    }
    @DeleteMapping(path = "job/{jobId}")
    public String deleteJobId(@PathVariable("jobId") Long jobId){
        return JobService.removeJob(jobId);
    }



}
package com.example.JobPortal.controller;
import com.example.JobPortal.model.*;
import com.example.JobPortal.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/home")
public class HomeController {
  @Autowired
    private HomeService HomeService;


    @GetMapping(path = "/job")
    public ResponseEntity <List<JobModel>> showAllJobs() {
        return ResponseEntity
                .ok()
                .body(HomeService.showAllJobs());
    }
    @PostMapping(path = "job/{jobId}")
    public ResponseEntity<JobModel>showJob(@PathVariable("jobId") long id){
        return ResponseEntity
                .ok()
                .body(HomeService.showJob(id));

    }

    @PostMapping(path = "findjob")
    public ResponseEntity<List<JobModel>> findJobByTitle(@RequestBody FindJobModel findJobModel ) {
        return ResponseEntity
                .ok()
                .body(HomeService.showAllJobsByTitle(findJobModel));
    }


    @PostMapping(path = "job/{jobId}/apply")
    public ResponseEntity<String> applyForJob(@PathVariable Long jobId,@RequestBody ApplyJobModel applyJobModel) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(HomeService.applyForJob(jobId,applyJobModel));
    }
    @DeleteMapping(path = "job/{jobId}")
    public String deleteJobId(@PathVariable("jobId") Long jobId){
        return HomeService.removeJob(jobId);
    }



}
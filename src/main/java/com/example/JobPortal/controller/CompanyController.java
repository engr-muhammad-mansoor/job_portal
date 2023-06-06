package com.example.JobPortal.controller;

import com.example.JobPortal.model.*;
import com.example.JobPortal.service.implementation.CompanyServiceImp;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/company")
public class CompanyController {
    @Autowired
    public CompanyServiceImp companyServiceImp;

    @PostMapping(path = "/add/user")
    public ResponseEntity<String> addCompanyUser(@RequestBody CompanyUserModel companyUserModel){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyServiceImp.addCompanyUser(companyUserModel));
    }
    @PostMapping(path = "/postjob")
    public ResponseEntity<String> postJob(@RequestBody PostJobModel postJobModel) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyServiceImp.postNewJob(postJobModel));
    }
    @PostMapping(path = "view/postjob/{userId}")
    public ResponseEntity<List<ViewPostedJobmodel>> viewUserPostJob(@PathVariable ("userId") long id) throws Exception {
        return ResponseEntity
                .ok()
                .body(companyServiceImp.showPostedJob(id));
    }
    @PostMapping(path = "/applicationslist/{jobId}")
    public ResponseEntity<List<ListOfUsersApplyJobs>> ListOfUsersApplyJob(@PathVariable ("jobId") long id) throws Exception {
        return ResponseEntity
                .ok()
                .body(companyServiceImp.showUsersApplyJobs(id));
    }
    @PostMapping(path = "/selectapplication")
    public ResponseEntity<String> applicationStatus(@RequestBody InterviewModel interviewModel) throws MessagingException {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyServiceImp.ScheduleInterview(interviewModel));
    }

}

package com.example.JobPortal.controller;

import com.example.JobPortal.model.*;
import com.example.JobPortal.service.implementation.CompanyServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.mail.MessagingException;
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
    public ResponseEntity<String> postJob(@RequestBody PostJobModel postJobModel) throws Exception {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyServiceImp.postNewJob(postJobModel));
    }
    @PostMapping(path = "view/postjob")
    public ResponseEntity<List<ViewPostedJobmodel>> viewUserPostJob(@RequestBody ParseObjectModel parseObjectModel) throws Exception {
        return ResponseEntity
                .ok()
                .body(companyServiceImp.showPostedJob(parseObjectModel));
    }

    @PostMapping(path = "view/postjob/application")
    public ResponseEntity<List<ListOfUsersApplyJobs>> ListOfUsersApplyJob(@RequestBody ParseObjectModel parseObjectModel) throws Exception {
        return ResponseEntity
                .ok()
                .body(companyServiceImp.showUsersApplyJobs(parseObjectModel));
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> viewResume(@PathVariable Long id) {
        String contentType = MediaType.APPLICATION_PDF_VALUE;
        byte[]resumeData=companyServiceImp.viewResume(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .contentType(MediaType.valueOf(contentType))
                .body(resumeData);
    }
    @PostMapping(path = "view/postjob/select")
    public ResponseEntity<String> applicationStatus(@RequestBody InterviewModel interviewModel) throws MessagingException {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyServiceImp.ScheduleInterview(interviewModel));
    }

}

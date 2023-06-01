package com.example.JobPortal.controller;

import com.example.JobPortal.model.CompanyUserModel;
import com.example.JobPortal.model.PostJobModel;
import com.example.JobPortal.model.ViewPostedJobmodel;
import com.example.JobPortal.service.implementation.CompanyServiceImp;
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
    @GetMapping(path = "view/postjob/{id}")
    public ResponseEntity<List<ViewPostedJobmodel>> viewUserPostJob(@PathVariable Long id) throws Exception {
        return ResponseEntity
                .ok()
                .body(companyServiceImp.showPostedJob(id));
    }

}

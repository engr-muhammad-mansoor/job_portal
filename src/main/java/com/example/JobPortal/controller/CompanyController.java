package com.example.JobPortal.controller;

import com.example.JobPortal.model.CompanyModel;
import com.example.JobPortal.model.CompanyUserModel;
import com.example.JobPortal.model.PostJobModel;
import com.example.JobPortal.service.implementation.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/add")
public class CompanyController {
    @Autowired
    public CompanyService companyService;

    @PostMapping(path = "user")
    public ResponseEntity<String> addCompanyUser(@RequestBody CompanyUserModel companyUserModel){

        return ResponseEntity.status(HttpStatus.CREATED).body(companyService.addCompanyUser(companyUserModel));
    }
    @PostMapping(path = "postjob")
    public String postJob(@RequestBody PostJobModel postJobModel) {

        return companyService.postNewJob(postJobModel);
    }

}

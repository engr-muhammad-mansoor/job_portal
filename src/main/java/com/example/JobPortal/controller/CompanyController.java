package com.example.JobPortal.controller;

import com.example.JobPortal.model.*;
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
    @PostMapping(path = "/view/user")
    public ResponseEntity<List<ViewUserModel>>showCompanyUser(@RequestBody ParseObjectModel parseObjectModel){

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(companyServiceImp.viewCompanyUser(parseObjectModel));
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
    @PostMapping(path = "search/user")
    public ResponseEntity<List<ViewListOfCandidateModel>> findCandidate(@RequestBody SearchCandidateModel searchCandidateModel) throws Exception {
        return ResponseEntity
                .ok()
                .body(companyServiceImp.searchCandidate(searchCandidateModel));
    }
  @PostMapping(path = "send/invite")
    public ResponseEntity<String> sendInvite(@RequestBody SendInviteModel sendInviteModel) throws Exception {
        return ResponseEntity
                .ok()
                .body(companyServiceImp.inviteUser(sendInviteModel));
    }

}

package com.example.JobPortal.controller;

import com.example.JobPortal.model.AdminModel;
import com.example.JobPortal.model.CompanyModel;
import com.example.JobPortal.service.implementation.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class AdminController {
    @Autowired
    private AdminService adminService;
    @PostMapping(path = "/company")
    public  String addCompany(@RequestBody CompanyModel companyModel){
        return adminService.addCompany(companyModel);
    }
    @PostMapping(path = "/administration")
    public ResponseEntity<String> addCompanyAdmin(@RequestBody AdminModel adminModel){
        return  ResponseEntity.status(HttpStatus.CREATED).body(adminService.addCompanyAdmin(adminModel));
    }
}

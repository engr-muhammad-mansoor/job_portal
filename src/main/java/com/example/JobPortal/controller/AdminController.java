package com.example.JobPortal.controller;

import com.example.JobPortal.model.AdminModel;
import com.example.JobPortal.model.CompanyAdminModel;
import com.example.JobPortal.model.CompanyModel;
import com.example.JobPortal.service.implementation.AdminServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/admin")
public class AdminController {
    @Autowired
    private AdminServiceImp adminServiceImp;
    @PostMapping(path = "/add/company")
    public  ResponseEntity<String> addCompany(@RequestBody CompanyModel companyModel){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(adminServiceImp.addCompany(companyModel));
    }
    @PostMapping(path = "/add/administration")
    public ResponseEntity<String> addCompanyAdmin(@RequestBody CompanyAdminModel companyAdminModel){
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(adminServiceImp.addCompanyAdmin(companyAdminModel));
    }
}

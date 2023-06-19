package com.example.JobPortal.controller;

import com.example.JobPortal.model.AdminModel;
import com.example.JobPortal.model.CompanyAdminModel;
import com.example.JobPortal.model.CompanyModel;
import com.example.JobPortal.model.ParseObjectModel;
import com.example.JobPortal.service.implementation.AdminServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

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
    @GetMapping(path = "/view/company")
    public ResponseEntity<List<CompanyModel>> viewCompany(){
        return ResponseEntity.ok().body(adminServiceImp.showAllCompany());
    }
    @PostMapping(path = "/add/administration")
    public ResponseEntity<String> addCompanyAdmin(@RequestBody CompanyAdminModel companyAdminModel){
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(adminServiceImp.addCompanyAdmin(companyAdminModel));
    }
    @GetMapping(path = "/view/administration")
    public ResponseEntity<List<AdminModel>> viewUser(){
        return  ResponseEntity
                .status(HttpStatus.CREATED)
                .body(adminServiceImp.viewCompanyUser());
    }
    @DeleteMapping(path = "/remove/{companyId}")
    public ResponseEntity<String>showJob(@PathVariable("companyId") long id){
        return ResponseEntity
                .ok()
                .body(adminServiceImp.removeCompany(id));

    }
    @PutMapping(path = "/update/company")
    public ResponseEntity<String >updateCompany(@RequestBody CompanyModel companyModel){
        return ResponseEntity
                .ok()
                .body(adminServiceImp.updateCompanyDetails(companyModel));

    }
    @DeleteMapping(path = "/remove/user")
    public ResponseEntity<String>showJob(@RequestBody ParseObjectModel parseObjectModel){
        return ResponseEntity
                .ok()
                .body(adminServiceImp.removeUser(parseObjectModel));

    }
    @PutMapping(path = "/update/user")
    public ResponseEntity<String>updateUser(@RequestBody AdminModel adminModel){
        return ResponseEntity
                .ok()
                .body(adminServiceImp.updateUserDetails(adminModel));

    }
}

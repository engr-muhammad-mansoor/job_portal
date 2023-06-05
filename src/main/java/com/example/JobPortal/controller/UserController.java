package com.example.JobPortal.controller;

import com.example.JobPortal.model.ViewApplyJobModel;
import com.example.JobPortal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.Param;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController
{
    @Autowired
    public UserService userService;
    @PostMapping(path = "view/appliedJob/{userId}")
    public ResponseEntity<List<ViewApplyJobModel>> showApplyJob(@PathVariable("userId")Long id ){
        return ResponseEntity
                .ok()
                .body(userService.showAppliedJob(id));
    }

}

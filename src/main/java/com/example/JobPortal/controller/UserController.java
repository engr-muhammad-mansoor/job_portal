package com.example.JobPortal.controller;

import com.example.JobPortal.entity.User;
import com.example.JobPortal.model.RegisterCompanyModel;
import com.example.JobPortal.model.UserLoginModel;
import com.example.JobPortal.model.UserModel;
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

    @PostMapping(path = "signup")
    public String signup(@RequestBody UserModel userModel)
    {
      return userService.saveuser(userModel);
    }
    @GetMapping(path = "login")
    public String UserLogin(@RequestBody UserLoginModel userLoginModel)
    {

        return userService.isUserExist(userLoginModel);
    }

    @GetMapping(path = "view/appliedJob")
    public ResponseEntity<List<ViewApplyJobModel>> showApplyJob(@Param(value = "userid")Long id ){
        return ResponseEntity
                .ok()
                .body(userService.showAppliedJob(id));
    }

}

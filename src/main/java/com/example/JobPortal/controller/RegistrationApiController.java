package com.example.JobPortal.controller;

import com.example.JobPortal.model.LoginModel;
import com.example.JobPortal.model.UserLoginModel;
import com.example.JobPortal.model.UserRegistrationModel;
import com.example.JobPortal.service.implementation.RegistrationServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RegistrationApiController {
    @Autowired
    public RegistrationServiceImp registrationServiceImp;

    @PostMapping(path = "signup")
    public ResponseEntity<String> signup(@RequestBody UserRegistrationModel userRegistrationModel)
    {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(registrationServiceImp.saveuser(userRegistrationModel));
    }
    @PostMapping(path = "login")
    public ResponseEntity<UserLoginModel> UserLogin(@RequestBody LoginModel loginModel) throws Exception {

        UserLoginModel loggedInUser = registrationServiceImp.isUserExist(loginModel);
        if (loggedInUser != null) {
            return ResponseEntity.ok(loggedInUser);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }
}

package com.example.JobPortal.controller;

import com.example.JobPortal.model.EmailRequestModel;
import com.example.JobPortal.service.implementation.EmailServiceImp;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailApiController {
    @Autowired
    private EmailServiceImp emailServiceImp;
    @PostMapping(path = "/send")
    public ResponseEntity<?> sendEmail(@RequestBody EmailRequestModel request) throws MessagingException {
        boolean result=emailServiceImp.sendEmail(request);
        if(result){
            return ResponseEntity.ok("Email send Successfully..");
        }else{
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Email not send");
        }

    }
}

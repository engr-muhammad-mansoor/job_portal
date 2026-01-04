package com.example.JobPortal.controller;

import com.example.JobPortal.model.FeedbackResponseModel;
import com.example.JobPortal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "/feedback")
public class FeedbackResponseController {
    @Autowired
    public UserService userService;
    @PutMapping(path = "/response")
    public ResponseEntity<String> feedbackResponse(@RequestBody FeedbackResponseModel feedbackResponseModel) throws Exception {
        return ResponseEntity
                .ok()
                .body(userService.feedbackResponse(feedbackResponseModel));
    }
}

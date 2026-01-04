package com.example.JobPortal.controller;

import com.example.JobPortal.model.*;
import com.example.JobPortal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController
{
    @Autowired
    public UserService userService;

    @PostMapping(path = "add/skill")
    public ResponseEntity<String> addSkill(@RequestBody AddUserSkillsModel addUserSkillsModel){
        return ResponseEntity
                .ok()
                .body(userService.addUserSkils(addUserSkillsModel));
    }

    @PostMapping(path = "add/summary")
    public ResponseEntity<String> addSummary(@RequestBody AddSummaryModel addSummaryModel){
        return ResponseEntity
                .ok()
                .body(userService.candidateSummary(addSummaryModel));
    }
    @PostMapping(path = "add/question")
    public ResponseEntity<String> addQuestion(@RequestBody AddQuestionModel addQuestionModel){
        return ResponseEntity
                .ok()
                .body(userService.addQuestion(addQuestionModel));
    }
    @PostMapping(path = "add/round")
    public ResponseEntity<String> createRound(@RequestBody AddRoundModel addQuestionModel){
        return ResponseEntity
                .ok()
                .body(userService.addRound(addQuestionModel));
    }
    @PostMapping(path = "view/summary")
    public ResponseEntity<List<ViewApplyJobModel>> viewListOfSummary(@RequestBody ParseObjectModel parseObjectModel){
        return ResponseEntity
                .ok()
                .body(userService.showSummary(parseObjectModel));
    }
    @PostMapping(path = "view/question")
    public ResponseEntity<List<ViewQuestionModel>> showQuestion(@RequestBody ParseObjectModel parseObjectModel){
        return ResponseEntity
                .ok()
                .body(userService.showQuestion(parseObjectModel));
    }
    @PostMapping(path = "view/round")
    public ResponseEntity<List<ViewListOfRoundModel>> showRound(@RequestBody ParseObjectModel parseObjectModel){
        return ResponseEntity
                .ok()
                .body(userService.showListOfRound(parseObjectModel));
    }
    @PostMapping(path = "view/UserSkill")
    public ResponseEntity<List<ViewSkillsModel>> viewSkills(@RequestBody ParseObjectModel parseObjectModel){
        return ResponseEntity
                .ok()
                .body(userService.viewListOfSkills(parseObjectModel));
    }
    @PostMapping(path = "view/invite")
    public ResponseEntity<List<ViewInviteModel>> viewInvite(@RequestBody ParseObjectModel parseObjectModel){
        return ResponseEntity
                .ok()
                .body(userService.viewListOfInvite(parseObjectModel));
    }
    @PutMapping(path = "invite/response")
    public ResponseEntity<String>inviteStatus(@RequestBody InviteRequestModel inviteRequestModel) throws Exception {
        return ResponseEntity
                .ok()
                .body(userService.inviteResponse(inviteRequestModel));
    }
    @PostMapping(path = "send/feedback")
    public ResponseEntity<String>feedback(@RequestBody FeedbackRequestModel feedbackRequestModel) throws Exception {
        return ResponseEntity
                .ok()
                .body(userService.requestForFeedback(feedbackRequestModel));
    }
    @PostMapping(path = "view/feedback")
    public ResponseEntity<ViewFeedbackModel>ViewFeedback(@RequestBody ParseObjectModel parseObjectModel) throws Exception {
        return ResponseEntity
                .ok()
                .body(userService.viewFeedback(parseObjectModel));
    }
}

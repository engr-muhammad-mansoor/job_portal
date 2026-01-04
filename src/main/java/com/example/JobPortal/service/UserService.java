package com.example.JobPortal.service;

import com.example.JobPortal.model.*;

import javax.mail.MessagingException;
import java.util.List;

public interface UserService {

    String addRound(AddRoundModel addRoundModel);

    List<ViewApplyJobModel> showSummary(ParseObjectModel parseObjectModel);

    String addUserSkils(AddUserSkillsModel addUserSkillsModel);

    String candidateSummary(AddSummaryModel addSummaryModel);

    String addQuestion(AddQuestionModel addQuestionModel);

    List<ViewQuestionModel> showQuestion(ParseObjectModel parseObjectModel);

    List<ViewListOfRoundModel> showListOfRound(ParseObjectModel parseObjectModel);

    List<ViewSkillsModel> viewListOfSkills(ParseObjectModel parseObjectModel);

    List<ViewInviteModel> viewListOfInvite(ParseObjectModel parseObjectModel);

    String inviteResponse(InviteRequestModel inviteRequestModel);

    String requestForFeedback(FeedbackRequestModel feedbackRequestModel) throws MessagingException;

    String feedbackResponse(FeedbackResponseModel feedbackResponseModel) throws MessagingException;

    ViewFeedbackModel viewFeedback(ParseObjectModel parseObjectModel);
}

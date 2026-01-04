package com.example.JobPortal.service.implementation;
import com.example.JobPortal.entity.*;
import com.example.JobPortal.model.*;
import com.example.JobPortal.repository.*;
import com.example.JobPortal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import java.util.ArrayList;
import java.util.List;


@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private InviteRepository inviteRepository;
    @Autowired
    private CandidateRepository candidateRepository;
    @Autowired
    private InterviewQuestionRepository interviewQuestionRepository;
    @Autowired
    private RoundRepository roundRepository;
    @Autowired
    private SkillRepository skillRepository;
    @Autowired
    private FeedbackRepository feedbackRepository;
    @Autowired
    private EmailServiceImp emailServiceImp;

    @Override
    public String addUserSkils(AddUserSkillsModel addUserSkillsModel){
        User user=userRepository.findUserById(addUserSkillsModel.getUserId());
        if (user!=null) {
            UserSkill userSkill = new UserSkill();
            userSkill.setSkill(addUserSkillsModel.getSkillName());
            userSkill.setUser(user);
            skillRepository.save(userSkill);
            return "Add Successfully";
        }else return "Something went wrong";
    }
    @Override
    public String candidateSummary(AddSummaryModel addSummaryModel){
        User user=userRepository.findUserById(addSummaryModel.getUserId());
        if (user!=null) {
            Candidate candidate = addSummaryModel.dissemble();
            candidate.setUser(user);
            candidateRepository.save(candidate);
            return "Add Successfully";
        }else return "Something went wrong";
    }
    @Override
    public String addQuestion(AddQuestionModel addQuestionModel){
        Round round=roundRepository.findRoundById(addQuestionModel.getRoundId());
        if (round!=null){
            InterviewQuestion interviewQuestion=addQuestionModel.dissemble();
            interviewQuestion.setRound(round);
            interviewQuestionRepository.save(interviewQuestion);
            return "Question Add Successfully";
        }else return "something went wrong";

    }
    @Override
    public String addRound(AddRoundModel addRoundModel){
        Candidate candidate=candidateRepository.findCandidateById(addRoundModel.getCandidateId());
        if (candidate!=null){
            Round round=addRoundModel.dissemble();
            round.setCandidate(candidate);
            roundRepository.save(round);
            return "Round Added Successfully";
        }else return "something went wrong";
    }
    @Override
    public List<ViewApplyJobModel> showSummary(ParseObjectModel parseObjectModel){
        List<ViewApplyJobModel> viewApplyJobModels = new ArrayList<>();
        List<Candidate> candidateList = candidateRepository.findCandidateByUser_Id(parseObjectModel.getId());
        if (candidateList!=null) {
            for (Candidate candidate : candidateList) {
                viewApplyJobModels.add(new ViewApplyJobModel().assemble(candidate));
            }
            return viewApplyJobModels;
        }else throw new RuntimeException("No Data Found");
    }
    @Override
    public List<ViewQuestionModel> showQuestion(ParseObjectModel parseObjectModel){
        List<ViewQuestionModel> viewQuestionModels = new ArrayList<>();
        List<InterviewQuestion> interviewQuestionlist = interviewQuestionRepository.findInterviewQuestionByRound_Id(parseObjectModel.getId());
        if (interviewQuestionlist!=null) {
            for (InterviewQuestion interviewQuestion : interviewQuestionlist) {
                viewQuestionModels.add(new ViewQuestionModel().assemble(interviewQuestion));
            }
            return viewQuestionModels;
        }else throw new RuntimeException("No Data Found");
    }
    @Override
    public List<ViewListOfRoundModel> showListOfRound(ParseObjectModel parseObjectModel){
        List<ViewListOfRoundModel> viewListOfRoundModel = new ArrayList<>();
        List<Round> interviewRoundlist = roundRepository.findByCandidate_Id(parseObjectModel.getId());
        if (interviewRoundlist!=null) {
            for (Round round : interviewRoundlist) {
                viewListOfRoundModel.add(new ViewListOfRoundModel().assemble(round));
            }
            return viewListOfRoundModel;
        }else throw new RuntimeException("No Data Found");
    }
    @Override
    public List<ViewSkillsModel> viewListOfSkills(ParseObjectModel parseObjectModel){
        List<ViewSkillsModel> viewSkillsModel = new ArrayList<>();
        List<UserSkill> listOfUserSkill = skillRepository.findByUser_Id(parseObjectModel.getId());
        if (listOfUserSkill !=null) {
            for (UserSkill userSkill : listOfUserSkill) {
                viewSkillsModel.add(new ViewSkillsModel().assemble(userSkill));
            }
            return viewSkillsModel;
        }else throw new RuntimeException("No Data Found");
    }
    @Override
    public List<ViewInviteModel> viewListOfInvite(ParseObjectModel parseObjectModel){
        List<ViewInviteModel> viewInviteModel = new ArrayList<>();
        List<Invite> listOfInvite = inviteRepository.findInviteByUser_Id(parseObjectModel.getId());
        if (listOfInvite !=null) {
            for (Invite invite : listOfInvite) {
                viewInviteModel.add(new ViewInviteModel().assemble(invite));
            }
            return viewInviteModel;
        }else throw new RuntimeException("No Data Found");
    }
    @Override
    public String inviteResponse(InviteRequestModel inviteRequestModel){
        Invite invite=inviteRepository.findInviteByUser_IdAndJob_Id(inviteRequestModel.getUserId(),inviteRequestModel.getJobId());
        if (invite.getStatus()!=null){
            return "You Already response";
        }else{
            invite.setStatus(inviteRequestModel.getStatus());
            inviteRepository.save(invite);
            return "Thanks for Showing your Interest";
        }
    }
    @Override
    public String requestForFeedback(FeedbackRequestModel feedbackRequestModel) throws MessagingException {
        Feedback feedback=feedbackRepository.findFeedbackByCandidate_Id(feedbackRequestModel.getCandidateId());
        if (feedback!=null){
            return "Request Send Already";
        }
        else {
            Candidate candidate=candidateRepository.findCandidateById(feedbackRequestModel.getCandidateId());
            Feedback saveFeedback=new Feedback();
            saveFeedback=feedbackRequestModel.dissemble();
            saveFeedback.setCandidate(candidate);
            feedbackRepository.save(saveFeedback);
            EmailRequestModel request=new EmailRequestModel();
            request.setTo(feedbackRequestModel.getEmail());
            request.setSubject("Request for feedback: " +candidate.getJobTitle());
            request.setMessage(feedbackRequestModel.getMessage() +" Here are the url for feedback submission http://localhost:3000/feedback/response/"+candidate.getId());
            emailServiceImp.sendEmail(request);
            return "Feedback Send Succesfully";
        }
    }
    @Override
    public String feedbackResponse(FeedbackResponseModel feedbackResponseModel){
        Feedback feedback=feedbackRepository.findFeedbackByCandidate_Id(feedbackResponseModel.getCandidateId());
        if (feedback.getFeedbackResponse()!=null){
            return "Feedback Already Submitted";
        }else {
            feedback.setFeedbackResponse(feedbackResponseModel.getFeedbackResponse());
            feedbackRepository.save(feedback);
            return "Feedback submit Successfully";
        }
    }
    @Override
    public ViewFeedbackModel viewFeedback(ParseObjectModel parseObjectModel){
        Feedback feedback=feedbackRepository.findFeedbackByCandidate_Id(parseObjectModel.getId());
        if (feedback!=null){
           return new ViewFeedbackModel().assemble(feedback);
        }
        else{
           ViewFeedbackModel viewFeedbackModel=new ViewFeedbackModel();
           return viewFeedbackModel;
        }
    }
}



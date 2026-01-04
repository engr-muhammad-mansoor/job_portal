package com.example.JobPortal.service.implementation;

import com.example.JobPortal.entity.*;
import com.example.JobPortal.model.*;
import com.example.JobPortal.repository.*;
import com.example.JobPortal.model.ParseObjectModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.mail.MessagingException;
import java.util.ArrayList;
import java.util.List;

@Service
public class CompanyServiceImp {
    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private PostJobRepository postJobRepository;
    @Autowired
    private EmailServiceImp emailServiceImp;
    @Autowired
    private SkillRepository skillRepository;
    @Autowired
    private InviteRepository inviteRepository;

    public String addCompanyUser(CompanyUserModel companyUserModel){
        User checkDetail=userRepository.findUserById(companyUserModel.getUserId());
        String findUser=companyUserModel.getEmail();
        User isUserExist=userRepository.findUserByEmail(findUser);
        if(isUserExist!=null){
            return "User Already Exist";
        }else {
            Role role=roleRepository.findByRoleNameIgnoreCase(companyUserModel.getRole());
            role.setId(role.getId());
            Company company=new Company();
            company.setId(checkDetail.getCompany().getId());
            User user = companyUserModel.dissemble();
            user.setRole(role);
            user.setCompany(company);
            userRepository.save(user);
            return "User add";
        }
    }
    public List<ViewUserModel> viewCompanyUser(ParseObjectModel parseObjectModel){
        User user=userRepository.findUserById(parseObjectModel.getId());
        List<User> listOfUser=userRepository.findUserByCompany_Id(user.getCompany().getId());
        List<ViewUserModel> listOfUserModel=new ArrayList<>();
        if (listOfUser!=null){
            for (User user1:listOfUser) {
                listOfUserModel.add(new ViewUserModel().assemble(user1));
            }
        }return listOfUserModel;
    }
    public String postNewJob(PostJobModel postJobModel)throws Exception{
        User checkUserDetail= userRepository.findUserById(postJobModel.getUserId());
        Company getCompanyName=companyRepository.findCompanyById(checkUserDetail.getCompany().getId());
       if (getCompanyName != null)
        {
            Job job = postJobModel.dissemble();
            job.setCompany(getCompanyName);
            jobRepository.save(job);
            PostJob postJob=new PostJob();
            postJob.setCompany(getCompanyName);
            postJob.setJob(job);
            postJobRepository.save(postJob);
            return "Job Post successfully";
        }
        else
        {
            return "User Permission not allowed";
        }
    }
    public List<ViewPostedJobmodel> showPostedJob(ParseObjectModel parseObjectModel) throws Exception {
        User user=userRepository.findUserById(parseObjectModel.getId());
        List<PostJob> listOfPostJob = postJobRepository.findPostJobByCompany_Id(user.getCompany().getId());
        List<ViewPostedJobmodel> listOfPostedJobs= new ArrayList<>();
        if (listOfPostJob!=null ) {
            for (PostJob postJob : listOfPostJob) {
                listOfPostedJobs.add(new ViewPostedJobmodel().assemble(postJob));
            }
            return listOfPostedJobs;
            }else{
            throw new Exception("No Job Found");
        }
    }
    public List<ViewListOfCandidateModel> searchCandidate(SearchCandidateModel searchCandidateModel) throws Exception {
        List<UserSkill> findUserSkill =skillRepository.findBySkillContainingIgnoreCase(searchCandidateModel.getSkillName());
        List<ViewListOfCandidateModel> viewListOfCandidateModel=new ArrayList<>();
        for (UserSkill userSkill : findUserSkill) {
            viewListOfCandidateModel.add(new ViewListOfCandidateModel().assemble(userSkill));
        }
        return viewListOfCandidateModel;
    }
    public String inviteUser(SendInviteModel sendInviteModel) throws MessagingException {
        User user=userRepository.findUserById(sendInviteModel.getUserId());
        Job job=jobRepository.findJobById(sendInviteModel.getJobId());
        Invite checkinvite=inviteRepository.findInviteByUser_IdAndJob_Id(sendInviteModel.getUserId(),sendInviteModel.getJobId());
        if (checkinvite!=null){
            return "Invite Already Send";
        }else{
            Invite invite=new Invite();
            invite.setUser(user);
            invite.setJob(job);
            inviteRepository.save(invite);
            String message= job.getCompany().getName()+ " invite you for job please open this URL: www.google.com to Accept invitation" ;
            EmailRequestModel request=new EmailRequestModel();
            request.setTo(user.getEmail());
            request.setSubject(job.getCompany().getName()+ " invite you for Application: " +job.getTitle());
            request.setMessage(message);
            emailServiceImp.sendEmail(request);
            return "Invite Send Successfully";
        }
    }


}

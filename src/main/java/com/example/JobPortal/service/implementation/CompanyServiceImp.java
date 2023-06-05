package com.example.JobPortal.service.implementation;

import com.example.JobPortal.entity.*;
import com.example.JobPortal.model.*;
import com.example.JobPortal.repository.*;
import com.example.JobPortal.repository.InterviewstatusRepository;
import jakarta.mail.MessagingException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
    private ApplyJobRepository applyJobRepository;
    @Autowired
    private InterviewRepository interviewRepository;
    @Autowired
    private InterviewstatusRepository interviewstatusRepository;
    @Autowired
    private EmailServiceImp emailServiceImp;

    public String addCompanyUser(CompanyUserModel companyUserModel){
        String findUserDetail=companyUserModel.getEmail();
        User checkDetail=userRepository.findUserByEmail(findUserDetail);
        String findUser=companyUserModel.getAdminModel().getEmail();
        User isUserExist=userRepository.findUserByEmail(findUser);
        if(isUserExist!=null){
            return "User Already Exist";
        }else {
            Role role=new Role();
            role.setId(companyUserModel.getAdminModel().getRoleModel().getId());
            Company company=new Company();
            company.setId(checkDetail.getCompany().getId());
            User user = companyUserModel.dissemble();
            user.setRole(role);
            user.setCompany(company);
            userRepository.save(user);
            return "User add";
        }
    }
    public String postNewJob(PostJobModel postJobModel){
        String incomingEmail= postJobModel.getEmail();
        User checkUserDetail= userRepository.findUserByEmail(incomingEmail);
        Role role=roleRepository.findRoleById(checkUserDetail.getRole().getId());
        Company getCompanyName=companyRepository.findCompanyById(checkUserDetail.getCompany().getId());
       if (checkUserDetail.getRole()!=null && role.getRoleName().equals("Job_Poster"))
        {
            Company company=new Company();
            company.setId(checkUserDetail.getCompany().getId());
            company.setName(checkUserDetail.getCompany().getName());
            Job job = postJobModel.dissemble();
            job.setCompany(company.getName());
            jobRepository.save(job);
            PostJob postJob=new PostJob();
            postJob.setCompany(company);
            postJob.setJob(job);
            postJobRepository.save(postJob);
            return "Job Post successfully";
        }
        else
        {
            return "User Permission not allowed";
        }
    }
    public List<ViewPostedJobmodel> showPostedJob(long id) throws Exception {
        User user=userRepository.findUserById(id);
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
    public List<ListOfUsersApplyJobs> showUsersApplyJobs(long id) throws Exception {
        List<ApplyJob> listOfApplyJobs = applyJobRepository.findApplyJobByJob_Id(id);
        List<ListOfUsersApplyJobs> listOfUsersApplyJobs= new ArrayList<>();
        if (listOfApplyJobs!=null ) {
            for (ApplyJob applyJob : listOfApplyJobs) {
                listOfUsersApplyJobs.add(new ListOfUsersApplyJobs().assemble(applyJob));
            }
            return listOfUsersApplyJobs;
        }else{
            throw new Exception("No Application Found");
        }
    }
    public String ScheduleInterview(InterviewModel interviewModel){
        ApplyJob applyJob=applyJobRepository.findApplyJobById(interviewModel.getApplyJobId());
        InterviewStatus isInterviewStatusExist =interviewstatusRepository.findInterviewStatusById(interviewModel.getInterviewStatusId());
        Interview isInterviewExist=interviewRepository.findInterviewByApplyJob_IdAndInterviewStatus_id(interviewModel.getApplyJobId(),interviewModel.getInterviewStatusId());
        if(isInterviewExist!=null){
        return "Interview Already Schedule ";
        }else{
            Interview interview=new Interview();
            interview.setApplyJob(applyJob);
            interview.setInterviewStatus(isInterviewStatusExist);
            interviewRepository.save(interview);
          /*  EmailRequestModel request=new EmailRequestModel();
            request.setTo(applyJob.getUser().getEmail());
            request.setMessage(isInterviewExist.getInterviewStatus().getMessage());
            request.setSubject(applyJob.getCompany().getName()+" "+ isInterviewExist.getInterviewStatus().getStatusName());
            emailServiceImp.sendEmail(request);*/
            return "Interview Schedule Successfully";
        }
    }



}

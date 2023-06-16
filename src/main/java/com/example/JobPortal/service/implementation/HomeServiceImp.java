package com.example.JobPortal.service.implementation;
import com.example.JobPortal.entity.*;
import com.example.JobPortal.model.*;
import com.example.JobPortal.repository.*;
import com.example.JobPortal.service.HomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class HomeServiceImp implements HomeService {
    @Autowired
    private JobRepository jobRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private ApplyJobRepository applyJobRepository;
    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
    private PostJobRepository postJobRepository;


    @Override
    public List<JobModel> showAllJobs() {
        List<JobModel> jobModels = new ArrayList<>();
        for (Job job : jobRepository.findAll()) {
            jobModels.add(new JobModel().assemble(job));
        }
        return jobModels;
    }
    @Override
    public JobModel showJob(long id) {
       Job job=jobRepository.findJobById(id);
       if (job!=null) {
           JobModel jobModel = new JobModel();
           return jobModel.assemble(job);
       }else throw new RuntimeException("No Job Found");
    }

    @Override
    public List<JobModel> showAllJobsByTitle(FindJobModel findJobModel) {
        Company company=companyRepository.findCompanyByNameIgnoreCase(findJobModel.getTitle());
        List<JobModel> jobModel = new ArrayList<>();
        List<Job> listJobs = jobRepository.findByTitleContainingIgnoreCaseOrCompany_NameContainingIgnoreCaseOrAddressContainingIgnoreCase(findJobModel.getTitle(),findJobModel.getTitle(),findJobModel.getAddress());
        for (Job job : listJobs ) {
            jobModel.add(new JobModel().assemble(job));
        }
        return jobModel;
    }

    @Override
    public String applyForJob(long id,ApplyJobModel applyJobModel) {

        String incomingEmail=applyJobModel.getEmail();
        User user=userRepository.findUserByEmail(incomingEmail);
        Role role=roleRepository.findRoleById(user.getRole().getId());
        PostJob isPostJobExist=postJobRepository.findPostJobByJob_Id(id);
        ApplyJob checkApplyAlready= applyJobRepository.findApplyJobByUser_EmailAndPostJob_Id(incomingEmail,isPostJobExist.getId());
        if (checkApplyAlready!=null && role!=null && role.getRoleName().equals("User")){

            return "Already Applied";
        }
        else if ( isPostJobExist!=null)
        {
            ApplyJob applyJob=new ApplyJob();
            applyJob.setUser(user);
            applyJob.setPostJob(isPostJobExist);
            applyJob.setDate(LocalDateTime.parse(LocalDateTime.now().toString()));
            applyJobRepository.save(applyJob);
            return "Apply Successfully";
        }else
        {
            return "Something went Wrong";
        }
    }

    @Override
    public String removeJob(Long jobId) {
        return null;
    }

    @Override
    public List<ViewPostedJobmodel> showUserJob(ViewPostedJobmodel viewPostedJobmodel) {
        return null;
    }


    }


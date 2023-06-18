package com.example.JobPortal.service.implementation;
import com.example.JobPortal.entity.*;
import com.example.JobPortal.model.*;
import com.example.JobPortal.repository.*;
import com.example.JobPortal.service.HomeService;
import com.example.JobPortal.util.ResumeUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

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
    @Autowired
    private ResumeRepository resumeRepository;

    @Override
    public JobResponseModel showAllJobs(Integer pageNumber,Integer pageSize)throws RuntimeException {
        Pageable pageable= PageRequest.of(pageNumber, pageSize);
        Page<Job> pagePost=jobRepository.findAll(pageable);
        List<Job> allJobs=pagePost.getContent();
        List<JobModel> jobModel = new ArrayList<>();
        for (Job job : allJobs) {
            jobModel.add(new JobModel().assemble(job));
        }
        JobResponseModel jobResponseModel=new JobResponseModel();
        jobResponseModel.setContent(jobModel);
        jobResponseModel.setPageNumber(pagePost.getNumber());
        jobResponseModel.setPageSize(pagePost.getSize());
        jobResponseModel.setTotalElements(pagePost.getTotalElements());
        jobResponseModel.setTotalPage(pagePost.getTotalPages());
        jobResponseModel.setLastPage(pagePost.isLast());
        return jobResponseModel;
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
    public String applyForJob(long id,MultipartFile file,ApplyJobModel applyJobModel) throws IOException {

        String incomingEmail=applyJobModel.getEmail();
        User user=userRepository.findUserByEmail(incomingEmail);
        Role role=roleRepository.findRoleById(user.getRole().getId());
        PostJob isPostJobExist=postJobRepository.findPostJobByJob_Id(id);
        ApplyJob checkApplyAlready= applyJobRepository.findApplyJobByUser_EmailAndPostJob_Id(incomingEmail,isPostJobExist.getId());
        if (checkApplyAlready!=null && role!=null && role.getRoleName().equals("User")){

            return "Already Applied";
        }
        else {
            Resume resume=resumeRepository
                    .save(Resume.builder()
                            .name(file.getOriginalFilename())
                            .type(file.getContentType())
                            .resumeData(ResumeUtil.compressImage(file.getBytes())).build());
            ApplyJob applyJob=new ApplyJob();
            applyJob.setUser(user);
            applyJob.setPostJob(isPostJobExist);
            applyJob.setResume(resume);
            applyJob.setDate(LocalDateTime.parse(LocalDateTime.now().toString()));
            applyJobRepository.save(applyJob);
            return "Apply Successfully";
        }

    }
    @Override
    public byte[] viewResume(long id) {
        Optional<Resume> resume=resumeRepository.findById(id);
        byte[] myresume=ResumeUtil.decompressImage(resume.get().getResumeData());
        return myresume;
    }
    @Override
    public List<ViewPostedJobmodel> showUserJob(ViewPostedJobmodel viewPostedJobmodel) {
        return null;
    }


    }


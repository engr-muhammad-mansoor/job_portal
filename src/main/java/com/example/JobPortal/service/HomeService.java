package com.example.JobPortal.service;

import com.example.JobPortal.model.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MultipartFile;


import java.io.IOException;
import java.util.List;

public interface HomeService {
    List<JobModel> showAllJobs();

    JobModel showJob(long id);

    List<JobModel> showAllJobsByTitle(FindJobModel findJobModel);

    String applyForJob(long id, MultipartFile file,ApplyJobModel applyJobModel) throws IOException;


    byte[] viewResume(long id);

    List<ViewPostedJobmodel> showUserJob(ViewPostedJobmodel viewPostedJobmodel);

}
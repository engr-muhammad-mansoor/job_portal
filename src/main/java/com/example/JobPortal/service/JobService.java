package com.example.JobPortal.service;

import com.example.JobPortal.model.*;


import java.util.List;

public interface JobService {
    List<JobModel> showAllJobs();

    JobModel showJob(long id);

    List<JobModel> showAllJobsByTitle(String searchJob, String address);
    List<JobModel> showAllJobsByAddress(String address);
    String applyForJob(ApplyJobModel applyJobModel);

    String removeJob(Long jobId);

    List<ViewPostedJobmodel> showUserJob(ViewPostedJobmodel viewPostedJobmodel);

}
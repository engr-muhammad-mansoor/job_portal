package com.example.JobPortal.service;

import com.example.JobPortal.model.*;


import java.util.List;

public interface HomeService {
    List<JobModel> showAllJobs();

    JobModel showJob(long id);

    List<JobModel> showAllJobsByTitle(FindJobModel findJobModel);

    String applyForJob(long id, ApplyJobModel applyJobModel);

    String removeJob(Long jobId);

    List<ViewPostedJobmodel> showUserJob(ViewPostedJobmodel viewPostedJobmodel);

}
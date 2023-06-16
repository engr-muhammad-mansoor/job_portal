package com.example.JobPortal.service;

import com.example.JobPortal.model.ViewApplyJobModel;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;

import java.util.List;

public interface UserService {


    List<ViewApplyJobModel> showAppliedJob(Long id) throws ConfigDataResourceNotFoundException;
}

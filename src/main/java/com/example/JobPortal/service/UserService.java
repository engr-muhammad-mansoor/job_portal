package com.example.JobPortal.service;

import com.example.JobPortal.entity.User;
import com.example.JobPortal.model.RegisterCompanyModel;
import com.example.JobPortal.model.UserLoginModel;
import com.example.JobPortal.model.UserModel;
import com.example.JobPortal.model.ViewApplyJobModel;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;

import java.util.List;

public interface UserService {

    String saveuser(UserModel userModel);

    String isUserExist(UserLoginModel userLoginModel);

    String isCompanyRegistered(RegisterCompanyModel registerCompanyModel);

    List<ViewApplyJobModel> showAppliedJob(Long id) throws ConfigDataResourceNotFoundException;
}

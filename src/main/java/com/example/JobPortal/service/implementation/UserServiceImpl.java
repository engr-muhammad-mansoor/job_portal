package com.example.JobPortal.service.implementation;
import com.example.JobPortal.entity.ApplyJob;
import com.example.JobPortal.model.ViewApplyJobModel;
import com.example.JobPortal.repository.*;
import com.example.JobPortal.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private ApplyJobRepository applyJobRepository;

    /*@Override
    public String isCompanyRegistered(RegisterCompanyModel registerCompanyModel) {
        String incomingEmail = registerCompanyModel.getEmail();
        String incomingCompanyName= registerCompanyModel.getCompanyName();
        User userExist = userRepository.findUserByEmail(incomingEmail);
        Company companyExist= companyRepository.findCompanyByNameIgnoreCase(incomingCompanyName);
        if (userExist != null || companyExist != null) {
            return "User already exist with same email id!";
        } else {
            Company company=new Company();
            company.setName(incomingCompanyName);
            companyRepository.save(company);
            Role role=new Role();
            role.setId(registerCompanyModel.getRoleid());
            User user=new User();
            user= userRepository.save(registerCompanyModel.dissemble());
            return "Register successfully";
        }
        }*/

    @Override
    public List<ViewApplyJobModel> showAppliedJob(Long id) throws ConfigDataResourceNotFoundException {
        List<ViewApplyJobModel> viewApplyJobModels = new ArrayList<>();
        List<ApplyJob> applyJobList = applyJobRepository.findApplyJobByUser_Id(id);
        for (ApplyJob applyJob : applyJobList) {
            viewApplyJobModels.add(new ViewApplyJobModel().assemble(applyJob));
        }
        return viewApplyJobModels;
    }

}



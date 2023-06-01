package com.example.JobPortal.service.implementation;

import com.example.JobPortal.entity.Company;
import com.example.JobPortal.entity.Role;
import com.example.JobPortal.entity.User;
import com.example.JobPortal.model.AdminModel;
import com.example.JobPortal.model.CompanyModel;
import com.example.JobPortal.repository.CompanyRepository;
import com.example.JobPortal.repository.RoleRepository;
import com.example.JobPortal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImp {
    @Autowired
    public CompanyRepository companyRepository;

    @Autowired
    public RoleRepository roleRepository;
    @Autowired
    public UserRepository userRepository;
    public String addCompany(CompanyModel companyModel){
        String incomingCompanyName=companyModel.getCompanyName();
        Company isCompanyExist= companyRepository.findCompanyByNameIgnoreCase(incomingCompanyName);
        if(isCompanyExist!=null){
            return "Company Already Exist";
        }else {
            companyRepository.save(companyModel.dissemble());
            return "Company Added Successfully";

        }
    }
    public String addCompanyAdmin(AdminModel adminModel){
        String incomingCompanyName= adminModel.getCompanyModel().getCompanyName();
        Company isCompanyExist=companyRepository.findCompanyByNameIgnoreCase(incomingCompanyName);
        String incomingUserEmail= adminModel.getEmail();
        Role checkRole=roleRepository.findByRoleNameIgnoreCase(adminModel.getRoleModel().getRoleName());
        User isUserAlreadyExist=userRepository.findUserByEmail(incomingUserEmail);
        if(isCompanyExist!=null ){
            if (isUserAlreadyExist!=null){
                return "user already exist";
            }
            else{
                User user= adminModel.dissemble();
                user.setCompany(isCompanyExist);
                user.setRole(checkRole);
                userRepository.save(user);
                return "User Added";

            }
        }else{
            return "Company not found";
        }
    }

}

package com.example.JobPortal.service.implementation;

import com.example.JobPortal.entity.Company;
import com.example.JobPortal.entity.Role;
import com.example.JobPortal.entity.User;
import com.example.JobPortal.model.AdminModel;
import com.example.JobPortal.model.CompanyAdminModel;
import com.example.JobPortal.model.CompanyModel;
import com.example.JobPortal.repository.CompanyRepository;
import com.example.JobPortal.repository.RoleRepository;
import com.example.JobPortal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.transaction.Transactional;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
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
    public String addCompanyAdmin(CompanyAdminModel companyAdminModel){
        String incomingCompanyName= companyAdminModel.getCompanyName();
        Company isCompanyExist=companyRepository.findCompanyByNameIgnoreCase(incomingCompanyName);
        String incomingUserEmail= companyAdminModel.getEmail();
        String role="Company";
        Role checkRole=roleRepository.findByRoleNameIgnoreCase(role);
        User isUserAlreadyExist=userRepository.findUserByEmail(incomingUserEmail);
        if(isCompanyExist!=null ){
            if (isUserAlreadyExist!=null){
                return "user already exist";
            }
            else{
                User user= companyAdminModel.dissemble();
                user.setCompany(isCompanyExist);
                user.setRole(checkRole);
                userRepository.save(user);
                return "User Added";

            }
        }else{
            return "Company not found";
        }
    }
    public List<CompanyModel> showAllCompany(){
        List<CompanyModel> listOfCompany=new ArrayList<>();
        for (Company company : companyRepository.findAll()) {
            listOfCompany.add(new CompanyModel().assemble(company));
        }
        return listOfCompany;
    }
public String removeCompany(long id) {
    Optional<Company> optionalCompany = companyRepository.findById(id);
    if (optionalCompany.isEmpty()) {
        return "No company found";
    } else {
        Company company = optionalCompany.get();
        // Delete all associated users
        userRepository.deleteByCompany(company);

        // Delete the company
        companyRepository.delete(company);

        return "Company and associated users deleted successfully.";
    }
}
}

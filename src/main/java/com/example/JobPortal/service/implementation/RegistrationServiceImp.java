package com.example.JobPortal.service.implementation;

import com.example.JobPortal.Security.JwtTokenHelper;
import com.example.JobPortal.entity.Company;
import com.example.JobPortal.entity.Role;
import com.example.JobPortal.entity.User;
import com.example.JobPortal.model.JwtAuthResponse;
import com.example.JobPortal.model.LoginModel;
import com.example.JobPortal.model.UserLoginModel;
import com.example.JobPortal.model.UserRegistrationModel;
import com.example.JobPortal.repository.CompanyRepository;
import com.example.JobPortal.repository.RoleRepository;
import com.example.JobPortal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

@Service
public class RegistrationServiceImp {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
    private JwtTokenHelper jwtTokenHelper;
    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private AuthenticationManager authenticationManager;
    public String saveuser(UserRegistrationModel userRegistrationModel) {
        String inputRole="User";
        String InputRole1="Company";
        String incomingEmail = userRegistrationModel.getEmail();
        String incomingCompanyName=userRegistrationModel.getCompanyName();
        Company checkCompanyExist=companyRepository.findCompanyByNameIgnoreCase(incomingCompanyName);
        User userExist = userRepository.findUserByEmail(incomingEmail);
        if (userExist != null) {
        return "User already exist with same email id!";
    } else if (incomingCompanyName!=null && checkCompanyExist==null){
        Role role=new Role();
        role=roleRepository.findByRoleNameIgnoreCase(InputRole1);
        Company saveCompany=new Company();
        saveCompany.setName(incomingCompanyName);
        companyRepository.save(saveCompany);
        User user=new User();
        user=userRegistrationModel.dissemble();
        user.setRole(role);
        user.setCompany(saveCompany);
        userRepository.save(user);
        return "User saved successfully!";
    } else if (incomingCompanyName!=null && checkCompanyExist!=null){
            return "Company Already Exist";
        }
        else {
            Role role=new Role();
            role=(roleRepository.findByRoleNameIgnoreCase(inputRole));
            User user=new User();
            user=userRegistrationModel.dissemble();
            user.setRole(role);
            userRepository.save(user);
            return "User saved successfully!";
        }
}
    public UserLoginModel isUserExist(LoginModel request)throws Exception {
        this.authenticate(request.getEmail(), request.getPassword());
        UserDetails userDetails = this.userDetailsService.loadUserByUsername(request.getEmail());
        JwtAuthResponse token = new JwtAuthResponse();
        token.setToken(this.jwtTokenHelper.generateToken(userDetails));
        User user=userRepository.findUserByEmail(request.getEmail());
        UserLoginModel response = new UserLoginModel();
        response.setId(user.getId());
        response.setEmail(user.getEmail());
        response.setRoleName(user.getRole().getRoleName());
        response.setRoleId(user.getRole().getId());
        response.setJwtAuthResponse(token);
        return response;
    }

        private void authenticate(String email, String password) throws Exception {
            UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(email, password);
            try {
                this.authenticationManager.authenticate(authenticationToken);
            } catch (BadCredentialsException e) {

                throw new Exception("Invalid Username & Password");
            }
        }
    }



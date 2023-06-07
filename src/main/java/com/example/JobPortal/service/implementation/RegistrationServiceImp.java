package com.example.JobPortal.service.implementation;

import com.example.JobPortal.entity.Role;
import com.example.JobPortal.entity.User;
import com.example.JobPortal.model.LoginModel;
import com.example.JobPortal.model.UserLoginModel;
import com.example.JobPortal.model.UserRegistrationModel;
import com.example.JobPortal.repository.RoleRepository;
import com.example.JobPortal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.nio.file.attribute.UserPrincipalNotFoundException;
import java.util.Set;

@Service
public class RegistrationServiceImp {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleRepository roleRepository;
    public String saveuser(UserRegistrationModel userRegistrationModel) {
        String inputRole="User";
        String incomingEmail = userRegistrationModel.getEmail();
        User userExist = userRepository.findUserByEmail(incomingEmail);
        if (userExist != null) {
        return "User already exist with same email id!";
    } else {
        Role role=new Role();
        role=(roleRepository.findByRoleNameIgnoreCase(inputRole));
        User user=new User();
        user=userRegistrationModel.dissemble();
        user.setRole(role);
        userRepository.save(user);
        return "User saved successfully!";
    }
}

    public UserLoginModel isUserExist(LoginModel loginModel)throws Exception{
        String incomingEmail= loginModel.getEmail();
        String incomingPassword= loginModel.getPassword();
        User confirmDetail= userRepository.findByEmailIgnoreCaseAndPassword(incomingEmail,incomingPassword);
        if (confirmDetail!=null)
        {
            Role role=roleRepository.findRoleByUser_EmailIgnoreCase(incomingEmail);
            UserLoginModel userLoginModel=new UserLoginModel();
            userLoginModel=userLoginModel.assemble(confirmDetail);
            userLoginModel.setRoleName(role.getRoleName());
            userLoginModel.setRoleId(role.getId());

            return userLoginModel ;

        }else throw new UsernameNotFoundException("user not found");

    }
}

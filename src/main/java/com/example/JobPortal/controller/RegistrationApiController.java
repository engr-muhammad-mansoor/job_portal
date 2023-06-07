package com.example.JobPortal.controller;

import com.example.JobPortal.Security.JwtAuthResponse;
import com.example.JobPortal.Security.JwtTokenHelper;
import com.example.JobPortal.model.LoginModel;
import com.example.JobPortal.model.UserLoginModel;
import com.example.JobPortal.model.UserRegistrationModel;
import com.example.JobPortal.service.implementation.RegistrationServiceImp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(name = "registration")
public class RegistrationApiController {
    @Autowired
    public RegistrationServiceImp registrationServiceImp;
    @Autowired
    private JwtTokenHelper jwtTokenHelper;
    @Autowired
    private UserDetailsService userDetailsService;
    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping(path = "signup")
    public ResponseEntity<String> signup(@RequestBody UserRegistrationModel userRegistrationModel)
    {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(registrationServiceImp.saveuser(userRegistrationModel));
    }
    @PostMapping(path = "login")
    public ResponseEntity<UserLoginModel> UserLogin(@RequestBody LoginModel request) throws Exception {
 /*       this.authenticate(request.getEmail(),request.getPassword());
        UserDetails userDetails=this.userDetailsService.loadUserByUsername(request.getEmail());
        String token=this.jwtTokenHelper.generateToken(userDetails);
        JwtAuthResponse response=new JwtAuthResponse();
        response.setToken(token);

        return new ResponseEntity<JwtAuthResponse>(response,HttpStatus.OK);*/
        UserLoginModel loggedInUser = registrationServiceImp.isUserExist(request);
        if (loggedInUser != null) {
            return ResponseEntity.ok(loggedInUser);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
    }

    private void authenticate(String email, String password) throws Exception {
        UsernamePasswordAuthenticationToken authenticationToken =new UsernamePasswordAuthenticationToken(email,password);
        try {
            this.authenticationManager.authenticate(authenticationToken);
        }catch (BadCredentialsException e){

            throw new Exception("Invalid Username & Password");
        }
    }
}

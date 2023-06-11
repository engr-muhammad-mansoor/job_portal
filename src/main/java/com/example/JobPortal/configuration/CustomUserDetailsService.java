package com.example.JobPortal.configuration;

import com.example.JobPortal.entity.Role;
import com.example.JobPortal.entity.User;
import com.example.JobPortal.model.UserLoginModel;
import com.example.JobPortal.repository.RoleRepository;
import com.example.JobPortal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomUserDetailsService implements UserDetailsService {
        @Autowired
        private UserRepository userRepository;
        @Autowired
        private RoleRepository roleRepository;
        @Override
        public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
            User user = userRepository.findUserByEmail(username);
            if (user == null) {
                throw new UsernameNotFoundException("User not found");
            }
            AppUserDetails appUserDetails=new AppUserDetails(user);
            return appUserDetails;
            /*new org.springframework.security.core.userdetails.User(
                    user.getEmail(), user.getPassword(),getAuthorities());*/
        }

/*        private Collection<? extends GrantedAuthority> getAuthorities() {
            List<Role> roles=roleRepository.findAll();
            List<SimpleGrantedAuthority> authorities = new ArrayList<>();
            for(Role role : roles){
                authorities.add(new SimpleGrantedAuthority(role.getRoleName()));
            }
            return authorities;
        }*/
    }




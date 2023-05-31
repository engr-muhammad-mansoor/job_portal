package com.example.JobPortal.configuration;


public class UserDetailsServiceImpl /*implements UserDetailsService*/ {
   /* @Autowired
    UserRoleRepository userRoleRepository;
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserRole userRole= userRoleRepository.findUserRoleByUser_email(username);
        if (userRole==null){
            throw new UsernameNotFoundException("Could not found user");
        }
        CustomUserDetails customUserDetails=new CustomUserDetails(userRole);
        return customUserDetails;
    }*/
}

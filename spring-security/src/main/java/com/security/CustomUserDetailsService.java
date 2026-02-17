package com.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserDetailsManager userDetailsManager;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        UserDetails userDetails = userDetailsManager.getUserDetails(username);
        if (userDetails == null) {
            throw new UsernameNotFoundException("Username not found");
        } else {
            return User.builder().username(userDetails.getUsername())
                    .password(userDetails.getPassword())
                    .authorities(userDetails.getAuthorities()).build();
        }
    }
}

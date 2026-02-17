package com.security;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class UserDetailsManager {
    private Map<String, UserDetails> userDetailsMap = new HashMap<>();

    @Autowired
    private PasswordEncoder encoder;

    public UserDetails getUserDetails(String username) {
        return userDetailsMap.get(username);
    }

    @PostConstruct
    private void addUsers() {
        UserDetails user1 = User.builder()
                .username("manokaran")
                .password(encoder.encode("manokaran"))
                .roles("USER")
                .build();

        UserDetails user2 = User.builder()
                .username("muthulakshmi")
                .password(encoder.encode("muthulakshmi"))
                .roles("ADMIN")
                .build();

        userDetailsMap.put(user1.getUsername(), user1);
        userDetailsMap.put(user2.getUsername(), user2);
    }
}

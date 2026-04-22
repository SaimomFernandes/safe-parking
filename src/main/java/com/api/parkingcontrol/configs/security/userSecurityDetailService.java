package com.api.parkingcontrol.configs.security;


import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.api.parkingcontrol.models.UserSecurity;
import com.api.parkingcontrol.repositories.userSecurityRepository;


@Service
@Transactional
public class userSecurityDetailService implements UserDetailsService{

    @Autowired
    private userSecurityRepository userRepository;

    public userSecurityDetailService(userSecurityRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // TODO Auto-generated method stub
        UserSecurity user = userRepository.findByUsername(username);
        if (user == null) {
             System.out.println("User not found with username: " + username);
            throw new UsernameNotFoundException("User not found with username: " + username);
           
        }
        return new User(user.getUsername(), user.getPassword(), user.getAuthorities());
    }


}

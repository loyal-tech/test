package com.adopt.radius.services;

import org.springframework.security.core.userdetails.UserDetailsService;

import com.adopt.radius.helper.LoginDto;

public interface LoginService extends UserDetailsService{

    String login(LoginDto loginData);
    
}

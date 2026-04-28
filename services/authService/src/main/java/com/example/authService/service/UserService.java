package com.example.authService.service;

import com.example.authService.dto.LoginResponse;
import com.example.authService.dto.UserLoginDto;
import com.example.authService.dto.UserRegistrationDto;

public interface UserService {


    void createUser(UserRegistrationDto dto);

    LoginResponse login(UserLoginDto dto);
}

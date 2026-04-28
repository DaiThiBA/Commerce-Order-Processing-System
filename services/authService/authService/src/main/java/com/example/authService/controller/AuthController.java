package com.example.authService.controller;


import com.example.authService.dto.LoginResponse;
import com.example.authService.dto.UserLoginDto;
import com.example.authService.dto.UserRegistrationDto;
import com.example.authService.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody UserRegistrationDto dto) {
        userService.createUser(dto);
        return ResponseEntity.ok("Create user successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody UserLoginDto dto){
        return ResponseEntity.ok(userService.login(dto));
    }

}

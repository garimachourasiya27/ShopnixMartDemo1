package com.example.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//import com.example.dto.GoogleLoginRequest;
import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.service.AuthService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
//    private final GoogleAuthService googleAuthService;

     @PostMapping("/register")
     public String register(@RequestBody RegisterRequest req) {
         return authService.register(req);
     }

    @PostMapping("/login")
    public String login(@RequestBody LoginRequest req) {
        return authService.login(req);
    }

//    @PostMapping("/google")
//    public String googleLogin(@RequestBody GoogleLoginRequest req) {
//        return googleAuthService.loginWithGoogle(req.getIdToken());
//    }
}
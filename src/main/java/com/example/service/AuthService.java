package com.example.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.dto.LoginRequest;
import com.example.dto.RegisterRequest;
import com.example.model.User;
import com.example.repository.UserRepository;
import com.example.security.JwtUtil;


@Service
//@RequiredArgsConstructor
public class AuthService {

    @Autowired
	UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    JwtUtil jwtUtil;

     public String register(RegisterRequest req) {
         if (userRepository.existsByEmail(req.getEmail())) {
             return "Email already registered";
         }
    
         User user = User.builder()
                 .email(req.getEmail())
                 .password(passwordEncoder.encode(req.getPassword()))
                 .username(req.getUsername())
                 .phone(req.getPhone())
                 .build();
    
         userRepository.save(user);
         return "Registered Successfully";
     }

 

    public String login(LoginRequest req) {

        String identifier = req.getEmail();

        User user = userRepository
                .findByEmailOrPhoneOrUsername(identifier, identifier, identifier)
                .orElseThrow(() -> new RuntimeException("Invalid Email"));

        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Password");
        }

        return jwtUtil.generateToken(user.getEmail());
    }
}


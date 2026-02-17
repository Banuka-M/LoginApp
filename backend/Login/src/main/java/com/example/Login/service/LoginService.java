package com.example.Login.service;

import com.example.Login.data.LoginRepository;
import com.example.Login.model.Login;
import com.example.Login.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class LoginService {

    @Autowired
    private LoginRepository repository;

    @Autowired
    private JwtUtil jwtUtil;

    private BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public String register(Login user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        repository.save(user);
        return "User registered successfully";
    }

    public String login(Login user) throws Exception {
        Login existingUser = repository.findByEmail(user.getEmail())
                .orElseThrow(() -> new Exception("User not found"));

        if(passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            return jwtUtil.generateToken(existingUser.getEmail());
        } else {
            throw new Exception("Invalid credentials");
        }
    }
}

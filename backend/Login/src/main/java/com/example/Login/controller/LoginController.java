package com.example.Login.controller;

import com.example.Login.model.Login;
import com.example.Login.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping("/register")
    public String register(@RequestBody Login user) {
        return loginService.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody Login user) throws Exception {
        return loginService.login(user);
    }
}

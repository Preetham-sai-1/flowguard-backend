package com.flowguard.flowguard_backend.controller;

import com.flowguard.flowguard_backend.dto.LoginRequest;
import com.flowguard.flowguard_backend.dto.LoginResponse;
import com.flowguard.flowguard_backend.dto.RegisterRequest;
import com.flowguard.flowguard_backend.dto.RegisterResponse;
import com.flowguard.flowguard_backend.service.UserService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final UserService service ;
    public AuthController(UserService service) {
        this.service = service;
    }
    @PostMapping("/register")
    public RegisterResponse register(@RequestBody RegisterRequest request){
        return service.RegisterUser(request);
    }
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){
        return service.LoginUser(request);    }

}

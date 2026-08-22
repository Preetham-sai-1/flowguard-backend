package com.flowguard.flowguard_backend.service;

import com.flowguard.flowguard_backend.dto.LoginRequest;
import com.flowguard.flowguard_backend.dto.LoginResponse;
import com.flowguard.flowguard_backend.dto.RegisterRequest;
import com.flowguard.flowguard_backend.dto.RegisterResponse;
import com.flowguard.flowguard_backend.entity.User;
import com.flowguard.flowguard_backend.enums.UserRole;
import com.flowguard.flowguard_backend.exception.EmailAlreadyExistsException;
import com.flowguard.flowguard_backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Optional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }
    public RegisterResponse RegisterUser(RegisterRequest request){
        boolean exists=userRepository.existsByEmail(request.getEmail());
        if(exists){
            throw new EmailAlreadyExistsException("Email Already Exists");
        }
            User user=new User();
            user.setName(request.getName());
            user.setEmail(request.getEmail());
            user.setPassword(passwordEncoder.encode(request.getPassword()));
            user.setRole(UserRole.USER);
            user.setEnabled(true);
            user.setCreatedAt(LocalDateTime.now());
            user.setUpdatedAt(LocalDateTime.now());
            User savedUser=userRepository.save(user);
            RegisterResponse response=new  RegisterResponse();
            response.setId(savedUser.getId());
            response.setEmail(savedUser.getEmail());
            response.setName(savedUser.getName());
            response.setMessage("Account registered successfully");
            return response;
    }
    public LoginResponse LoginUser(LoginRequest request){
        Optional<User> optionalUser=userRepository.findByEmail(request.getEmail());
        User user=optionalUser.orElseThrow(
                () -> new RuntimeException("Invalid email or password")
        );
        boolean passwordMatches=passwordEncoder.matches(request.getPassword(),user.getPassword());
        if(!passwordMatches){
            throw new RuntimeException("Invalid email or password");
        }
        LoginResponse response=new LoginResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setMessage("Login Successful");
        return response;
    }
}

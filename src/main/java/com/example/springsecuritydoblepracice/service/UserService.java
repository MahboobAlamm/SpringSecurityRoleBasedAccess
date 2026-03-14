package com.example.springsecuritydoblepracice.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.springsecuritydoblepracice.bean.Users;
import com.example.springsecuritydoblepracice.repository.UserRepo;

@Service
public class UserService {
    
    private final UserRepo userRepo;
    private final BCryptPasswordEncoder encoder;
    public UserService(UserRepo userRepo, BCryptPasswordEncoder encoder) {
        this.userRepo = userRepo;
        this.encoder = encoder;
    }

    public void register(Users user) {
        user.setPassword(encoder.encode(user.getPassword()));
        userRepo.save(user);
    }

}

package com.authservice.service;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.authservice.dto.APIResponse;
import com.authservice.dto.UserDto;
import com.authservice.entity.User;
import com.authservice.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public APIResponse<String> register(UserDto userDto) {

        APIResponse<String> response = new APIResponse<>();

        // Check whether username exists
        if (userRepository.existsByUsername(userDto.getUsername())) {
            response.setMessage("Registration failed");
            response.setStatus(400);
            response.setData("User with username already exists");
            return response;
        }

        // Check whether Email exists
        if (userRepository.existsByEmail(userDto.getEmail())) {
            response.setMessage("Registration failed");
            response.setStatus(400);
            response.setData("User with Email Id already exists");
            return response;
        }

        // Encode password
        String encryptedPassword = passwordEncoder.encode(userDto.getPassword());

        User user = new User();
        BeanUtils.copyProperties(userDto, user);
        user.setPassword(encryptedPassword);
        user.setRole("ROLE_ADMIN");
        
        
        // ✅ Print user before saving
        System.out.println("User to be saved: " + user);
        
        
        User savedUser = userRepository.save(user);
//        User savedUser = userRepository.save(user);

        // Print user after saving
        System.out.println("Saved User: " + savedUser);
        
        // Correct success condition
        if (savedUser != null) {
            response.setMessage("Registration completed");
            response.setStatus(201);
            response.setData("User has been registered");
        } else {
            response.setMessage("Registration failed");
            response.setStatus(500);
            response.setData("User could not be saved");
        }

        return response;
    }
}

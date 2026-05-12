package com.sneha.dsatracker.service.impl;

import com.sneha.dsatracker.dto.LoginRequest;
import com.sneha.dsatracker.dto.RegisterRequest;
import com.sneha.dsatracker.entity.User;
import com.sneha.dsatracker.repository.UserRepository;
import com.sneha.dsatracker.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.sneha.dsatracker.security.JwtUtil;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public User registerUser(RegisterRequest request) {

        User existingUser = userRepository.findByEmail(request.getEmail());

        if (existingUser != null) {
            return null;
        }

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());

        user.setPassword(passwordEncoder.encode(request.getPassword()));

        return userRepository.save(user);
    }

    @Override
    public String loginUser(LoginRequest request) {

        User user = userRepository.findByEmail(
                request.getEmail()
        );

        if (user == null) {
            return "User not found";
        }

        boolean passwordMatches =
                passwordEncoder.matches(
                        request.getPassword(),
                        user.getPassword()
                );

        if (passwordMatches) {

            return jwtUtil.generateToken(
                    user.getEmail()
            );
        }

        return "Invalid Password";

    }

}
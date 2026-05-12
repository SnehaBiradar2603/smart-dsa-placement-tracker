package com.sneha.dsatracker.service;

import com.sneha.dsatracker.dto.LoginRequest;
import com.sneha.dsatracker.dto.RegisterRequest;
import com.sneha.dsatracker.entity.User;

public interface UserService {

    User registerUser(RegisterRequest request);

    String loginUser(LoginRequest request);
}
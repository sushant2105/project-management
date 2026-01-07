package com.example.projectmanagement.service;

import com.example.projectmanagement.dto.LoginRequestDTO;
import com.example.projectmanagement.dto.RegisterRequestDTO;

public interface UserService {

    void register(RegisterRequestDTO request);

    String login(LoginRequestDTO request);
}

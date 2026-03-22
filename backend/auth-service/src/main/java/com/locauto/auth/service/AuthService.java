package com.locauto.auth.service;

import com.locauto.auth.dto.LoginRequest;
import com.locauto.auth.dto.LoginResponse;
import com.locauto.auth.dto.UserProfileDto;

public interface AuthService {
    LoginResponse login(LoginRequest request);

    UserProfileDto getProfile(String email);
}

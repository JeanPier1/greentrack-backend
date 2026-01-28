package com.example.greenTrack.config.service;

import com.example.greenTrack.expose.dto.LoginDto;
import com.example.greenTrack.expose.dto.PasswordDto;
import com.example.greenTrack.expose.dto.UserDto;

import java.util.UUID;

public interface AuthService {
    LoginDto.Response login(LoginDto.Request request);

    UserDto.Response createUser(UserDto.Request request);


    PasswordDto.Response changePassword(UUID userId, PasswordDto.Request request);
}

package com.example.greenTrack.business.service;

import com.example.greenTrack.expose.dto.UserDto;

import java.util.List;
import java.util.UUID;

public interface UserService {
    List<UserDto.Response> getAllUsers();
    UserDto.Response getUserById(UUID id);
    UserDto.Response updateUser(UUID id, UserDto.RequestUpdate request);
    void deleteUser(UUID id);

}

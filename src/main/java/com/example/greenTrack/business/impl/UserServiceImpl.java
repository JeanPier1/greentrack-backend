package com.example.greenTrack.business.impl;

import com.example.greenTrack.business.service.UserService;
import com.example.greenTrack.dao.entity.UserEntity;
import com.example.greenTrack.dao.repository.UserRepository;
import com.example.greenTrack.expose.dto.UserDto;
import com.example.greenTrack.mapper.UserMapper;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.BadRequestException;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;


    @Override
    public List<UserDto.Response> getAllUsers() {
        return userMapper.entitiesToResponses(userRepository.findAllByIsActiveTrue());
    }

    @Override
    public UserDto.Response getUserById(UUID id) {
        return userMapper.entityToResponse(userRepository.findById(id).orElseThrow());
    }

    @Override
    public UserDto.Response updateUser(UUID id, UserDto.RequestUpdate request) {


        if (userRepository.existsByEmailAndIdNot(request.getEmail(), id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El email ya está en uso por otro usuario");
        }

        if (userRepository.existsByUsernameAndIdNot(request.getUsername(), id)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El username ya está en uso");
        }

        return userRepository.findById(id)
                .map(user -> {
                    user.setName(request.getName());
                    user.setRoles(request.getRoles());
                    return userRepository.save(user);
                })
                .map(userMapper::entityToResponse)
                .orElseThrow(() -> new IllegalArgumentException("User not found " + id));
    }

    @Override
    public void deleteUser(UUID id) {
        UserEntity userEntity = userRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found " + id));
        userEntity.setIsActive(false);
        userRepository.save(userEntity);
    }
}

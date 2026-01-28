package com.example.greenTrack.config.impl;

import com.example.greenTrack.config.service.AuthService;
import com.example.greenTrack.dao.entity.UserEntity;
import com.example.greenTrack.dao.repository.UserRepository;
import com.example.greenTrack.expose.dto.LoginDto;
import com.example.greenTrack.expose.dto.PasswordDto;
import com.example.greenTrack.expose.dto.UserDto;
import com.example.greenTrack.mapper.UserMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Objects;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final UserMapper userMapper;
    private final AuthenticationManager authenticationManager;
    private final JwtServiceImpl jwtService;


    @Override
    public LoginDto.Response login(LoginDto.Request request) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        List<String> roles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority).filter(Objects::nonNull)
                .filter(auth -> auth.startsWith("ROLE_"))
                .map(role -> role.replace("ROLE_", ""))
                .toList();

        String token = jwtService.generateToken(authentication);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        return new LoginDto.Response("Login exitoso", token, request.getUsername(), roles);
    }

    @Override
    @Transactional
    public UserDto.Response createUser(UserDto.Request request) {
         if (userRepository.existsByEmail(request.getEmail())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El email ya está en uso por otro usuario");
        }

        if (userRepository.existsByUsername(request.getUsername())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El username ya está en uso");
        }

        UserEntity userEntity = userMapper.requestToEntity(request);
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        userEntity.setIsActive(true);
        userEntity.setRoles(request.getRoles());
        UserEntity savedUser = userRepository.save(userEntity);
        return userMapper.entityToResponse(savedUser);
    }

    @Override
    @Transactional
    public PasswordDto.Response changePassword(UUID userId, PasswordDto.Request request) {
        UserEntity user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));


        if (!request.getNewPassword().equals(request.getConfirmPassword())) {
            throw new RuntimeException("La nueva contraseña y la confirmación no coinciden");
        }

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);

        PasswordDto.Response response = new PasswordDto.Response();
        response.setMessage("Contraseña actualizada exitosamente");
        response.setSuccess(true);

        return response;
    }
}

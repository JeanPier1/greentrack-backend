package com.example.greenTrack.config;

import com.example.greenTrack.config.service.AuthService;
import com.example.greenTrack.expose.dto.LoginDto;
import com.example.greenTrack.expose.dto.PasswordDto;
import com.example.greenTrack.expose.dto.UserDto;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/auth")
@AllArgsConstructor
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    @Tag(name = "Autenticación", description = "Operaciones relacionadas con la autenticación")
    public  ResponseEntity<LoginDto.Response> login(@Valid @RequestBody LoginDto.Request request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    @PreAuthorize("hasRole('ADMIN')")
    @Tag(name = "Autenticación", description = "Operaciones relacionadas con el registro")
    public ResponseEntity<UserDto.Response> register(@Valid @RequestBody UserDto.Request request) {
        return ResponseEntity.ok(authService.createUser(request));
    }


    @PostMapping("/changePassword/{id}")
    @Tag(name = "Autenticación", description = "Operaciones relacionadas con ")
    public ResponseEntity<PasswordDto.Response> changePassword(@PathVariable UUID id, @Valid @RequestBody PasswordDto.Request request){
        return  ResponseEntity.ok(authService.changePassword(id, request));
    }
}

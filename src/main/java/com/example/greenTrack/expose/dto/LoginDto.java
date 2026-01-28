package com.example.greenTrack.expose.dto;

import com.example.greenTrack.utils.Role;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

public class LoginDto {
    @Data
    public static class Request {
        @NotBlank(message = "El nombre de usuario es obligatorio")
        private String username;
        @NotBlank(message = "La contraseña no puede estar vacía")
        private String password;
    }

    @Data
    @AllArgsConstructor
    public static class Response {
        private String message;
        private String token;
        private String username;
        private List<String> roles;
    }
}

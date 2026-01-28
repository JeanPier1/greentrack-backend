package com.example.greenTrack.expose.dto;

import com.example.greenTrack.utils.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.UUID;

public class UserDto {
    @Getter
    @Setter
    @Data
    public static class Response {
        private UUID id;
        private String username;
        private String email;
        private String name;
        private Boolean isActive;
        private Set<String> roles;
    }


    @Getter
    @Setter
    public static class Request {
        @NotBlank(message = "El nombre es obligatorio")
        private String name;

        @NotBlank(message = "El nombre de usuario es obligatorio")
        private String username;

        @NotBlank(message = "El nombre de usuario es obligatorio")
        @Email(message = "Debe ser un formato de email válido")
        private String email ;

        @NotBlank(message = "La contraseña no puede estar vacía")
        @Size(min = 8, message = "La contraseña debe tener al menos 8 caracteres")
        private String password;

        @NotNull(message = "Los roles no pueden ser nulos")
        private Set<Role> roles;
    }

    @Data
    public static class RequestUpdate {
        @NotBlank(message = "El nombre es obligatorio")
        private String name;

        @NotBlank(message = "El username es obligatorio")
        private String username;

        @NotBlank(message = "El email es obligatorio")
        private String email ;

        @NotNull(message = "Los roles no pueden ser nulos")
        private Set<Role> roles;
    }


}

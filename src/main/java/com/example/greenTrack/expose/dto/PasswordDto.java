package com.example.greenTrack.expose.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

public class PasswordDto {

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Request {
        @NotBlank(message = "Se requiere para poder cambiar la contraseña")
        private String newPassword;
        private String confirmPassword;
    }


    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class Response {
        private String message;
        private boolean success;
    }
}

package com.example.greenTrack.expose.dto;

import com.example.greenTrack.utils.StatusApparatus;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

public class ApparatusDto {

    @Getter
    @Setter
    @Data
    public static class Response {
        private UUID id;
        private String name;
        private String type;
        private String mark;
        private StatusApparatus state;
        private Boolean isActive;
    }

    @Getter
    @Setter
    public static class Request {
        @NotBlank(message = "El nombre del aparato es obligatorio")
        private String name;
        @NotBlank(message = "El tipo del aparato es obligatorio")
        private String type;
        @NotBlank(message = "La marca del aparato es obligatoria")
        private String mark;
        private StatusApparatus state;
        private Boolean isActive;
    }
}

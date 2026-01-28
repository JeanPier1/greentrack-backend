package com.example.greenTrack.expose.dto;

import com.example.greenTrack.utils.StatusCredit;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

public class CreditDto {

    @Data
    public static class Request {
        private Date dateApparatus;
        private Date dateReturn;
        @NotNull(message = "El estado del préstamo es obligatorio")
        private StatusCredit state;
        @NotNull(message = "El ID del equipo es obligatorio")
        private UUID apparatusId;
        @NotNull(message = "El ID del usuario es obligatorio")
        private UUID userId;
        private Boolean isActive;

        @AssertTrue(message = "La fecha de préstamo es obligatoria cuando el estado es ACTIVO")
        public boolean isDateApparatusValid() {
            return state != StatusCredit.ACTIVO || dateApparatus != null;
        }

        @AssertTrue(message = "La fecha de devolución es obligatoria cuando el estado es DEVUELTO")
        public boolean isDateReturnValid() {
            return state != StatusCredit.DEVUELTO || dateReturn != null;

        }
    }

    @Data
    public static class Response {
        private UUID id;
        private Date dateApparatus;
        private Date dateReturn;
        private StatusCredit state;
        private ApparatusDto.Response apparatus;
        private UserDto.Response user;
        private Boolean isActive;
    }


}

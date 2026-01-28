package com.example.greenTrack.expose.dto;

import com.example.greenTrack.utils.StatusCredit;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.assertj.core.api.Assertions.assertThat;
public class CreditDtoTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Debe fallar si el estado es ACTIVO y falta la fecha de préstamo")
    void validateActiveStateWithoutDate() {
        CreditDto.Request request = new CreditDto.Request();
        request.setState(StatusCredit.ACTIVO);
        request.setApparatusId(UUID.randomUUID());
        request.setUserId(UUID.randomUUID());
        request.setDateApparatus(null);

        var violations = validator.validate(request);

        assertThat(violations).anyMatch(v ->
            v.getMessage().equals("La fecha de préstamo es obligatoria cuando el estado es ACTIVO"));
    }

    @Test
    @DisplayName("Debe fallar si el estado es DEVUELTO y falta la fecha de devolución")
    void validateReturnedStateWithoutDate() {
        CreditDto.Request request = new CreditDto.Request();
        request.setState(StatusCredit.DEVUELTO);
        request.setApparatusId(UUID.randomUUID());
        request.setUserId(UUID.randomUUID());
        request.setDateReturn(null);

        var violations = validator.validate(request);

        assertThat(violations).anyMatch(v ->
            v.getMessage().equals("La fecha de devolución es obligatoria cuando el estado es DEVUELTO"));
    }
}

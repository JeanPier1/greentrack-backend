package com.example.greenTrack.expose.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
public class UserDtoTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void whenRequestIsInvalid_thenReturnsSpecificErrors() {
        UserDto.Request request = new UserDto.Request();
        request.setName("");
        request.setEmail("correo-invalido");
        request.setPassword("123");
        request.setRoles(null);

        var violations = validator.validate(request);

        assertThat(violations).extracting("message")
                .contains(
                    "El nombre es obligatorio",
                    "Debe ser un formato de email válido",
                    "La contraseña debe tener al menos 8 caracteres",
                    "Los roles no pueden ser nulos"
                );
    }
}

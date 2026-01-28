package com.example.greenTrack.expose.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.assertj.core.api.Assertions.assertThat;
public class LoginDtoTest {

    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    @DisplayName("Debe fallar si username o password están vacíos o son solo espacios")
    void whenFieldsAreBlank_thenValidationFails() {
        LoginDto.Request request = new LoginDto.Request();
        request.setUsername("   ");
        request.setPassword("");

        var violations = validator.validate(request);

        assertThat(violations).hasSize(2);
        assertThat(violations).extracting("message")
                .containsExactlyInAnyOrder(
                    "El nombre de usuario es obligatorio",
                    "La contraseña no puede estar vacía"
                );
    }
}

package com.example.greenTrack.expose.dto;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class ApparatusDtoTest {
    private Validator validator;

    @BeforeEach
    void setUp() {
        ValidatorFactory factory = Validation.buildDefaultValidatorFactory();
        validator = factory.getValidator();
    }

    @Test
    void whenRequestHasEmptyFields_thenValidationFails() {
        ApparatusDto.Request request = new ApparatusDto.Request();
        request.setName("");
        request.setType("");
        request.setMark("");

        var violations = validator.validate(request);

        assertThat(violations).hasSize(3);

        assertThat(violations).extracting("message")
                .containsExactlyInAnyOrder(
                    "El nombre del aparato es obligatorio",
                    "El tipo del aparato es obligatorio",
                    "La marca del aparato es obligatoria"
                );
    }
}

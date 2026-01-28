package com.example.greenTrack.expose.dao.entity;

import com.example.greenTrack.dao.entity.ApparatusEntity;
import com.example.greenTrack.utils.StatusApparatus;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class ApparatusEntityTest {

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void whenSaveApparatus_thenAllFieldsArePersisted() {
        ApparatusEntity apparatus = new ApparatusEntity();
        apparatus.setName("Osciloscopio X1");
        apparatus.setType("Medición");
        apparatus.setMark("Tektronix");
        apparatus.setState(StatusApparatus.DISPONIBLE);
        apparatus.setIsActive(true);

        ApparatusEntity saved = entityManager.persistAndFlush(apparatus);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getState()).isEqualTo(StatusApparatus.DISPONIBLE);
        assertThat(saved.getName()).isEqualTo("Osciloscopio X1");
    }
}

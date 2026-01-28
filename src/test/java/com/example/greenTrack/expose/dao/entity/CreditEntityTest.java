package com.example.greenTrack.expose.dao.entity;

import com.example.greenTrack.dao.entity.ApparatusEntity;
import com.example.greenTrack.dao.entity.CreditEntity;
import com.example.greenTrack.dao.entity.UserEntity;
import com.example.greenTrack.utils.StatusCredit;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

import java.util.Date;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class CreditEntityTest {
    @Autowired
    private TestEntityManager entityManager;

    @Test
    void shouldSaveCreditWithRelationships() {
        ApparatusEntity apparatus = new ApparatusEntity();
        apparatus.setName("Multímetro Digital");
        entityManager.persist(apparatus);

        UserEntity user = new UserEntity();
        user.setUsername("lab_user");
        user.setEmail("user@test.com");
        entityManager.persist(user);

        CreditEntity credit = new CreditEntity();
        credit.setDateApparatus(new Date());
        credit.setState(StatusCredit.ACTIVO);
        credit.setIsActive(true);
        credit.setApparatus(apparatus);
        credit.setUser(user);

        CreditEntity savedCredit = entityManager.persistAndFlush(credit);
        assertThat(savedCredit.getId()).isNotNull();
        assertThat(savedCredit.getApparatus().getName()).isEqualTo("Multímetro Digital");
        assertThat(savedCredit.getUser().getUsername()).isEqualTo("lab_user");
    }
}

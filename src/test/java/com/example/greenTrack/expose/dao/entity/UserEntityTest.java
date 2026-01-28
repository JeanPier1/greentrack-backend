package com.example.greenTrack.expose.dao.entity;

import com.example.greenTrack.dao.entity.UserEntity;
import com.example.greenTrack.utils.Role;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import static org.assertj.core.api.Assertions.assertThat;
import java.util.Set;


@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
public class UserEntityTest {

    @Autowired
    private TestEntityManager entityManager;

    @Test
    void shouldPersistUserWithRoles() {
        UserEntity user = new UserEntity();
        user.setUsername("tester");
        user.setEmail("test@green.com");
        user.setPassword("secret");
        user.setIsActive(true);
        user.setRoles(Set.of(Role.ADMIN));

        UserEntity saved = entityManager.persistAndFlush(user);

        assertThat(saved.getId()).isNotNull();
        assertThat(saved.getRoles()).hasSize(1).contains(Role.ADMIN);
    }
}

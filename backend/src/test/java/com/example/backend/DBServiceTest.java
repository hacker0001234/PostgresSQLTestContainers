package com.example.backend;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;

import org.testcontainers.containers.GenericContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@Testcontainers
class DBServiceTest {

    @Container
    static GenericContainer<?> postgres =
            new GenericContainer<>("postgres:16-alpine")
                    .withExposedPorts(5432)
                    .withEnv("POSTGRES_DB", "testdb")
                    .withEnv("POSTGRES_USER", "test")
                    .withEnv("POSTGRES_PASSWORD", "test");

    @DynamicPropertySource
    static void configureR2dbc(DynamicPropertyRegistry registry) {
        registry.add("spring.r2dbc.host", postgres::getHost);
        registry.add("spring.r2dbc.port", () -> postgres.getMappedPort(5432));
        registry.add("spring.r2dbc.username", () -> "test");
        registry.add("spring.r2dbc.password", () -> "test");
        registry.add("spring.r2dbc.database", () -> "testdb");
    }

    @Autowired
    DBService dbService;

    @Test
    void addNameAndGetNameById() {
        Boolean saved = dbService.addName("Vasyl").block();
        assertThat(saved).isTrue();

        String name = dbService.getNameById(1).block();
        assertThat(name).isEqualTo("Vasyl");
    }
}

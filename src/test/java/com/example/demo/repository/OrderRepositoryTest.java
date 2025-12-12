package com.example.demo.repository;

import com.example.demo.entity.Orders;
import com.example.demo.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@Testcontainers
class OrderRepositoryTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16")
            .withDatabaseName("demo_db")
            .withUsername("postgres")
            .withPassword("password");

    @DynamicPropertySource
    static void dataSourceConfig(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.jpa.hibernate.ddl-auto", () -> "create-drop");
    }

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    private User john;

    @BeforeEach
    void setup() {
        orderRepository.deleteAll();
        userRepository.deleteAll();

        john = new User();
        john.setName("Shahul");
        john.setEmail("shahul@gmail.com");
        john = userRepository.save(john);

        Orders order = new Orders();
        order.setItem("Book");
        order.setUser(john);
        orderRepository.save(order);
    }

    @Test
    void shouldFindOrdersByUserName() {
        List<Orders> results = orderRepository.findOrdersByUserName("John");
        assertThat(results).hasSize(1);
        assertThat(results.get(0).getUser().getId()).isEqualTo(john.getId());
    }
}


package com.example.demo.repository;

import com.example.demo.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class UserRepositoryTest {

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        userRepository.deleteAll();
    }

    @Test
    void findByNameContainingIgnoreCase_ShouldReturnPagedResults() {
        User user1 = new User();
        user1.setName("Alice Smith");
        user1.setEmail("alice@test.com");
        userRepository.save(user1);

        User user2 = new User();
        user2.setName("Bob Smith");
        user2.setEmail("bob@test.com");
        userRepository.save(user2);

        User user3 = new User();
        user3.setName("Charlie Brown");
        user3.setEmail("charlie@test.com");
        userRepository.save(user3);

        Page<User> page = userRepository.findByNameContainingIgnoreCase("Smith", PageRequest.of(0, 5));

        assertThat(page.getTotalElements()).isEqualTo(2);
        assertThat(page.getContent()).extracting(User::getName).containsExactlyInAnyOrder("Alice Smith", "Bob Smith");
    }
}

package com.example.demo.repository;

import com.example.demo.entity.Orders;
import com.example.demo.entity.User;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class OrderRepositoryTest {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        orderRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void findOrdersByUserName_ShouldReturnOrdersForMatchingUser() {
        User user = new User();
        user.setName("Shahul");
        user.setEmail("shahul@gmail.com");
        userRepository.save(user);

        Orders order1 = new Orders();
        order1.setItem("Laptop");
        order1.setUser(user);
        orderRepository.save(order1);

        Orders order2 = new Orders();
        order2.setItem("Mouse");
        order2.setUser(user);
        orderRepository.save(order2);

        User otherUser = new User();
        otherUser.setName("Jane Doe");
        otherUser.setEmail("jane@test.com");
        userRepository.save(otherUser);
        
        Orders order3 = new Orders();
        order3.setItem("Keyboard");
        order3.setUser(otherUser);
        orderRepository.save(order3);

        List<Orders> results = orderRepository.findOrdersByUserName("Shahul");

        assertThat(results).hasSize(2);
        assertThat(results).extracting(Orders::getItem).containsExactlyInAnyOrder("Laptop", "Mouse");
    }
}

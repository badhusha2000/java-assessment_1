package com.example.demo.service;

import com.example.demo.dto.CreateOrderRequest;
import com.example.demo.dto.OrderDto;
import com.example.demo.entity.Orders;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private OrderRepository orderRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    void createOrder_ShouldReturnOrderDto_WhenUserExists() {
        CreateOrderRequest request = new CreateOrderRequest("Item 1", 1L);
        User user = new User();
        user.setId(1L);
        user.setName("Test User");

        Orders order = new Orders();
        order.setId(1L);
        order.setItem("Item 1");
        order.setUser(user);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(orderRepository.save(any(Orders.class))).thenReturn(order);

        OrderDto result = orderService.createOrder(request);

        assertNotNull(result);
        assertEquals("Item 1", result.item());
        assertEquals(1L, result.userId());
        verify(orderRepository).save(any(Orders.class));
    }

    @Test
    void createOrder_ShouldThrowException_WhenUserNotFound() {
        CreateOrderRequest request = new CreateOrderRequest("Item 1", 1L);

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> orderService.createOrder(request));
        verify(orderRepository, never()).save(any(Orders.class));
    }

    @Test
    void findOrdersByUserName_ShouldReturnListOfOrderDtos() {
        User user = new User();
        user.setId(1L);
        user.setName("Test User");

        Orders order = new Orders();
        order.setId(1L);
        order.setItem("Item 1");
        order.setUser(user);

        when(orderRepository.findOrdersByUserName("Shahul")).thenReturn(Collections.singletonList(order));

        List<OrderDto> result = orderService.findOrdersByUserName("Shahul");

        assertEquals(1, result.size());
        assertEquals("Item 1", result.get(0).item());
    }
}

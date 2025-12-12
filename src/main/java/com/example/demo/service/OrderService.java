package com.example.demo.service;

import com.example.demo.dto.CreateOrderRequest;
import com.example.demo.dto.OrderDto;
import com.example.demo.entity.Orders;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;

    public OrderService(OrderRepository orderRepository, UserRepository userRepository) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public OrderDto createOrder(CreateOrderRequest request) {
        User user = userRepository.findById(request.userId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id " + request.userId()));

        Orders order = new Orders();
        order.setItem(request.item());
        order.setUser(user);
        Orders saved = orderRepository.save(order);
        return toDto(saved);
    }

    @Transactional(readOnly = true)
    public List<OrderDto> findOrdersByUserName(String name) {
        return orderRepository.findOrdersByUserName(name).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private OrderDto toDto(Orders orders) {
        return new OrderDto(orders.getId(), orders.getItem(),
                orders.getUser() != null ? orders.getUser().getId() : null,
                orders.getUser() != null ? orders.getUser().getName() : null);
    }
}


package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateOrderRequest(
        @NotBlank(message = "Item is required")
        String item,
        @NotNull(message = "User id is required")
        Long userId
) {
}


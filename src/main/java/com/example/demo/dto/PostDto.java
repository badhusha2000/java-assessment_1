package com.example.demo.dto;

public record PostDto(
    Long id,
    Long userId,
    String title,
    String body
) {}

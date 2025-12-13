package com.example.demo.dto;

public record ExternalUserDto(
    Long id,
    String name,
    String username,
    String email,
    String phone,
    String website
) {}

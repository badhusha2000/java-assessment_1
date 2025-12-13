package com.example.demo.dto;

public record CommentDto(
    Long id,
    Long postId,
    String name,
    String email,
    String body
) {}

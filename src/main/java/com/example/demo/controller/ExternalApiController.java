package com.example.demo.controller;

import com.example.demo.dto.CommentDto;
import com.example.demo.dto.ExternalUserDto;
import com.example.demo.dto.PostDto;
import com.example.demo.service.JsonPlaceholderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/external/jsonplaceholder")
public class ExternalApiController {

    private final JsonPlaceholderService jsonPlaceholderService;

    public ExternalApiController(JsonPlaceholderService jsonPlaceholderService) {
        this.jsonPlaceholderService = jsonPlaceholderService;
    }

    @GetMapping("/posts")
    public ResponseEntity<List<PostDto>> getPosts() {
        return ResponseEntity.ok(jsonPlaceholderService.getPosts());
    }

    @GetMapping("/posts/{id}")
    public ResponseEntity<PostDto> getPostById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(jsonPlaceholderService.getPostById(id));
    }

    @GetMapping("/posts/{id}/comments")
    public ResponseEntity<List<CommentDto>> getCommentsByPostId(@PathVariable("id") Long id) {
        return ResponseEntity.ok(jsonPlaceholderService.getCommentsByPostId(id));
    }

    @GetMapping("/users/{id}")
    public ResponseEntity<ExternalUserDto> getUserById(@PathVariable("id") Long id) {
        return ResponseEntity.ok(jsonPlaceholderService.getUserById(id));
    }
}

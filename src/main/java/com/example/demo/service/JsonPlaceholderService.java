package com.example.demo.service;

import com.example.demo.client.JsonPlaceholderClient;
import com.example.demo.dto.CommentDto;
import com.example.demo.dto.ExternalUserDto;
import com.example.demo.dto.PostDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JsonPlaceholderService {

    private final JsonPlaceholderClient client;

    public JsonPlaceholderService(JsonPlaceholderClient client) {
        this.client = client;
    }

    public List<PostDto> getPosts() {
        return client.getPosts();
    }

    public PostDto getPostById(Long id) {
        return client.getPostById(id);
    }

    public List<CommentDto> getCommentsByPostId(Long postId) {
        return client.getCommentsByPostId(postId);
    }

    public ExternalUserDto getUserById(Long id) {
        return client.getUserById(id);
    }
}

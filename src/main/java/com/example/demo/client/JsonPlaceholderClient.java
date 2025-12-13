package com.example.demo.client;

import com.example.demo.config.JsonPlaceholderFeignConfig;
import com.example.demo.dto.CommentDto;
import com.example.demo.dto.ExternalUserDto;
import com.example.demo.dto.PostDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(
    name = "jsonPlaceholderClient",
    url = "https://jsonplaceholder.typicode.com",
    configuration = JsonPlaceholderFeignConfig.class
)
public interface JsonPlaceholderClient {

    @GetMapping("/posts")
    List<PostDto> getPosts();

    @GetMapping("/posts/{id}")
    PostDto getPostById(@PathVariable("id") Long id);

    @GetMapping("/posts/{id}/comments")
    List<CommentDto> getCommentsByPostId(@PathVariable("id") Long id);

    @GetMapping("/users/{id}")
    ExternalUserDto getUserById(@PathVariable("id") Long id);
}

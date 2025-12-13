package com.example.demo.service;

import com.example.demo.client.JsonPlaceholderClient;
import com.example.demo.dto.PostDto;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class JsonPlaceholderServiceTest {

    @Mock
    private JsonPlaceholderClient client;

    @InjectMocks
    private JsonPlaceholderService service;

    @Test
    void getPosts_ShouldReturnListOfPosts() {
        PostDto post = new PostDto(1L, 1L, "Title", "Body");
        when(client.getPosts()).thenReturn(Collections.singletonList(post));

        List<PostDto> result = service.getPosts();

        assertEquals(1, result.size());
        assertEquals("Title", result.get(0).title());
        verify(client).getPosts();
    }

    @Test
    void getPostById_ShouldReturnPost() {
        PostDto post = new PostDto(1L, 1L, "Title", "Body");
        when(client.getPostById(1L)).thenReturn(post);

        PostDto result = service.getPostById(1L);

        assertEquals("Title", result.title());
        verify(client).getPostById(1L);
    }
}

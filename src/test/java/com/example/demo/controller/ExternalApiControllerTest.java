package com.example.demo.controller;

import com.example.demo.dto.PostDto;
import com.example.demo.service.JsonPlaceholderService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class ExternalApiControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private JsonPlaceholderService jsonPlaceholderService;

    @Test
    void getPosts_ShouldReturn200() throws Exception {
        PostDto post = new PostDto(1L, 1L, "Title", "Body");
        when(jsonPlaceholderService.getPosts()).thenReturn(Collections.singletonList(post));

        mockMvc.perform(get("/external/jsonplaceholder/posts"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].title").value("Title"));
    }

    @Test
    void getPostById_ShouldReturn200() throws Exception {
        PostDto post = new PostDto(1L, 1L, "Title", "Body");
        when(jsonPlaceholderService.getPostById(1L)).thenReturn(post);

        mockMvc.perform(get("/external/jsonplaceholder/posts/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.title").value("Title"));
    }
}

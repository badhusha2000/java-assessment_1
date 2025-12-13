package com.example.demo.controller;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.dto.OrderDto;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.dto.UserDto;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Collections;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
class UserControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private UserService userService;

    @Test
    void createUser_ShouldReturn201() throws Exception {
        CreateUserRequest request = new CreateUserRequest("Shahul", "shahul@gmail.com");
        UserDto response = new UserDto(1L, "Shahul", "shahul@gmail.com", Collections.emptyList());

        when(userService.createUser(any(CreateUserRequest.class))).thenReturn(response);

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.name").value("Shahul"));
    }

    @Test
    void createUser_ShouldReturn400_WhenInvalidRequest() throws Exception {
        CreateUserRequest request = new CreateUserRequest("", "invalid-email"); // Invalid

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getUser_ShouldReturn200() throws Exception {
        UserDto response = new UserDto(1L, "Shahul", "shahul@gmail.com", Collections.emptyList());

        when(userService.getUser(1L)).thenReturn(response);

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Shahul"));
    }

    @Test
    void getUser_ShouldReturn404_WhenNotFound() throws Exception {
        when(userService.getUser(1L)).thenThrow(new ResourceNotFoundException("User not found"));

        mockMvc.perform(get("/users/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void updateUser_ShouldReturn200() throws Exception {
        UpdateUserRequest request = new UpdateUserRequest("Updated Name", "updated@example.com");
        UserDto response = new UserDto(1L, "Updated Name", "updated@example.com", Collections.emptyList());

        when(userService.updateUser(eq(1L), any(UpdateUserRequest.class))).thenReturn(response);

        mockMvc.perform(put("/users/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated Name"));
    }

    @Test
    void deleteUser_ShouldReturn204() throws Exception {
        mockMvc.perform(delete("/users/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    void searchUsers_ShouldReturn200() throws Exception {
        UserDto dto = new UserDto(1L, "Shahul", "shahul@gmail.com", Collections.emptyList());
        Page<UserDto> page = new PageImpl<>(Collections.singletonList(dto));

        when(userService.searchUsers(anyString(), any(Pageable.class))).thenReturn(page);

        mockMvc.perform(get("/users/search").param("name", "Shahul"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[0].name").value("Shahul"));
    }
}

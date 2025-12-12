package com.example.demo.service;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.User;
import com.example.demo.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.Collections;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setup() {
        user = new User();
        user.setId(1L);
        user.setName("Shahul");
        user.setEmail("shahul@gmail.com");
    }

    @Test
    void shouldSaveUser() {
        CreateUserRequest request = new CreateUserRequest("Shahul", "shahul@gmail.com");
        Mockito.when(userRepository.save(any(User.class))).thenReturn(user);

        UserDto result = userService.createUser(request);

        assertThat(result.id()).isEqualTo(1L);
        assertThat(result.name()).isEqualTo("Shahul");
        assertThat(result.email()).isEqualTo("shahul@gmail.com");
    }

    @Test
    void shouldSearchUsersWithPagination() {
        Page<User> page = new PageImpl<>(Collections.singletonList(user));
        Mockito.when(userRepository.findByNameContainingIgnoreCase(eq("john"), any(PageRequest.class)))
                .thenReturn(page);

        Page<UserDto> result = userService.searchUsers("john", PageRequest.of(0, 10));

        assertThat(result.getTotalElements()).isEqualTo(1);
        assertThat(result.getContent().get(0).name()).isEqualTo("Shahul");
    }

    @Test
    void shouldThrowWhenUserNotFound() {
        Mockito.when(userRepository.findById(2L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> userService.getUser(2L));
    }

    @Test
    void shouldUpdateUser() {
        UpdateUserRequest request = new UpdateUserRequest("Jane", "jane@example.com");
        Mockito.when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        Mockito.when(userRepository.save(any(User.class))).thenReturn(user);

        UserDto result = userService.updateUser(1L, request);

        assertThat(result.name()).isEqualTo("Jane");
    }
}


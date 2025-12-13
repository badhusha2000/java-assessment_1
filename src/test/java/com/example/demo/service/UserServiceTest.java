package com.example.demo.service;

import com.example.demo.dto.CreateUserRequest;
import com.example.demo.dto.OrderDto;
import com.example.demo.dto.UpdateUserRequest;
import com.example.demo.dto.UserDto;
import com.example.demo.entity.Orders;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void createUser_ShouldReturnUserDto() {
        CreateUserRequest request = new CreateUserRequest("Shahul", "shahul@gmail.com");
        User user = new User();
        user.setId(1L);
        user.setName("Shahul");
        user.setEmail("shahul@gmail.com");

        when(userRepository.save(any(User.class))).thenReturn(user);

        UserDto result = userService.createUser(request);

        assertNotNull(result);
        assertEquals("Shahul", result.name());
        assertEquals("shahul@gmail.com", result.email());
        verify(userRepository).save(any(User.class));
    }

    @Test
    void getUser_ShouldReturnUserDto_WhenUserExists() {
        User user = new User();
        user.setId(1L);
        user.setName("Shahul");
        user.setEmail("shahul@gmail.com");

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        UserDto result = userService.getUser(1L);

        assertNotNull(result);
        assertEquals(1L, result.id());
    }

    @Test
    void getUser_ShouldThrowException_WhenUserNotFound() {
        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> userService.getUser(1L));
    }

    @Test
    void updateUser_ShouldReturnUpdatedUserDto() {
        User existingUser = new User();
        existingUser.setId(1L);
        existingUser.setName("Old Name");
        existingUser.setEmail("old@example.com");

        UpdateUserRequest request = new UpdateUserRequest("New Name", "new@example.com");
        
        User updatedUser = new User();
        updatedUser.setId(1L);
        updatedUser.setName("New Name");
        updatedUser.setEmail("new@example.com");

        when(userRepository.findById(1L)).thenReturn(Optional.of(existingUser));
        when(userRepository.save(any(User.class))).thenReturn(updatedUser);

        UserDto result = userService.updateUser(1L, request);

        assertEquals("New Name", result.name());
        assertEquals("new@example.com", result.email());
    }

    @Test
    void deleteUser_ShouldDelete_WhenUserExists() {
        when(userRepository.existsById(1L)).thenReturn(true);

        userService.deleteUser(1L);

        verify(userRepository).deleteById(1L);
    }

    @Test
    void deleteUser_ShouldThrowException_WhenUserNotFound() {
        when(userRepository.existsById(1L)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> userService.deleteUser(1L));
        verify(userRepository, never()).deleteById(1L);
    }

    @Test
    void searchUsers_ShouldReturnPageOfUserDtos() {
        User user = new User();
        user.setId(1L);
        user.setName("Shahul");
        user.setEmail("shahul@gmail.com");
        
        Page<User> page = new PageImpl<>(Collections.singletonList(user));
        Pageable pageable = PageRequest.of(0, 10);

        when(userRepository.findByNameContainingIgnoreCase("Shahul", pageable)).thenReturn(page);

        Page<UserDto> result = userService.searchUsers("Shahul", pageable);

        assertEquals(1, result.getTotalElements());
        assertEquals("Shahul", result.getContent().get(0).name());
    }
}

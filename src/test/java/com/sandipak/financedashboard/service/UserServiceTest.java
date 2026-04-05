package com.sandipak.financedashboard.service;

import com.sandipak.financedashboard.dto.*;
import com.sandipak.financedashboard.exception.ResourceNotFoundException;
import com.sandipak.financedashboard.model.*;
import com.sandipak.financedashboard.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    //Test 1: Get All Users
    @Test
    void testGetAllUsers() {

        User user = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@gmail.com")
                .role(Role.ROLE_VIEWER)
                .status(UserStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();

        when(userRepository.findAll()).thenReturn(List.of(user));

        List<UserResponse> result = userService.getAllUsers();

        assertEquals(1, result.size());
        assertEquals("testuser", result.get(0).getUsername());
    }

    // Test 2: Get User By ID
    @Test
    void testGetUserByIdSuccess() {

        User user = User.builder()
                .id(1L)
                .username("testuser")
                .email("test@gmail.com")
                .role(Role.ROLE_VIEWER)
                .status(UserStatus.ACTIVE)
                .createdAt(LocalDateTime.now())
                .build();

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        UserResponse response = userService.getUserById(1L);

        assertNotNull(response);
        assertEquals("testuser", response.getUsername());
    }

    // Test 3: User Not Found
    @Test
    void testGetUserByIdNotFound() {

        when(userRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> userService.getUserById(1L));
    }

    // Test 4: Update User Role
    @Test
    void testUpdateUserRole() {

        User user = User.builder()
                .id(1L)
                .role(Role.ROLE_VIEWER)
                .build();

        UpdateRoleRequest request = new UpdateRoleRequest(Role.ROLE_ADMIN);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        userService.updateUserRole(1L, request);

        assertEquals(Role.ROLE_ADMIN, user.getRole());
        verify(userRepository, times(1)).save(user);
    }

    // Test 5: Delete User
    @Test
    void testDeleteUser() {

        when(userRepository.existsById(1L)).thenReturn(true);

        userService.deleteUser(1L);

        verify(userRepository, times(1)).deleteById(1L);
    }
}
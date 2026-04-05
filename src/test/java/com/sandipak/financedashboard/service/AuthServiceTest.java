package com.sandipak.financedashboard.service;

import com.sandipak.financedashboard.dto.*;
import com.sandipak.financedashboard.exception.BadRequestException;
import com.sandipak.financedashboard.model.*;
import com.sandipak.financedashboard.repository.UserRepository;
import com.sandipak.financedashboard.security.JwtUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.springframework.security.authentication.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class AuthServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private JwtUtil jwtUtil;

    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthService authService;

    //Test 1: Successful Registration
    @Test
    void testRegisterSuccess() {

        RegisterRequest request = new RegisterRequest(
                "testuser",
                "test@gmail.com",
                "password123"
        );

        when(userRepository.existsByEmail(request.getEmail())).thenReturn(false);
        when(userRepository.existsByUsername(request.getUsername())).thenReturn(false);
        when(passwordEncoder.encode(any())).thenReturn("encodedPassword");

        authService.register(request);

        verify(userRepository, times(1)).save(any(User.class));
    }

    // Test 2: Duplicate Email
    @Test
    void testRegisterDuplicateEmail() {

        RegisterRequest request = new RegisterRequest(
                "testuser",
                "test@gmail.com",
                "password123"
        );

        when(userRepository.existsByEmail(request.getEmail())).thenReturn(true);

        assertThrows(BadRequestException.class, () -> authService.register(request));
    }

    // Test 3: Login Success
    @Test
    void testLoginSuccess() {

        AuthRequest request = new AuthRequest(
                "test@gmail.com",
                "password123"
        );

        when(jwtUtil.generateToken(request.getEmail())).thenReturn("dummyToken");

        AuthResponse response = authService.login(request);

        assertNotNull(response);
        assertEquals("dummyToken", response.getToken());

        verify(authenticationManager, times(1))
                .authenticate(any(UsernamePasswordAuthenticationToken.class));
    }
}
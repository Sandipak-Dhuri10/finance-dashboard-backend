package com.sandipak.financedashboard.dto;

import com.sandipak.financedashboard.model.Role;
import com.sandipak.financedashboard.model.UserStatus;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class UserResponse {

    private Long id;
    private String username;
    private String email;
    private Role role;
    private UserStatus status;
    private LocalDateTime createdAt;
}
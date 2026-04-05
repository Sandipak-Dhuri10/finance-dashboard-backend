package com.sandipak.financedashboard.dto;

import com.sandipak.financedashboard.model.Role;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateRoleRequest {

    @NotNull
    private Role role;
}
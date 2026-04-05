package com.sandipak.financedashboard.dto;

import com.sandipak.financedashboard.model.UserStatus;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateStatusRequest {

    @NotNull
    private UserStatus status;
}
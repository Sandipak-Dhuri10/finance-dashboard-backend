package com.sandipak.financedashboard.dto;

import com.sandipak.financedashboard.model.RecordType;
import jakarta.validation.constraints.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FinancialRecordRequest {

    @NotNull
    @Positive
    private BigDecimal amount;

    @NotNull
    private RecordType type;

    @NotBlank
    @Size(max = 100)
    private String category;

    @NotNull
    private LocalDate date;

    private String notes;
}
package com.sandipak.financedashboard.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class CategorySummaryResponse {

    private String category;
    private BigDecimal totalAmount;
}
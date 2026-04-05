package com.sandipak.financedashboard.dto;

import lombok.*;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
public class MonthlyTrendResponse {

    private String month;
    private BigDecimal totalIncome;
    private BigDecimal totalExpenses;
}
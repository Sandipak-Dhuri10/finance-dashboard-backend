package com.sandipak.financedashboard.service;

import com.sandipak.financedashboard.dto.*;
import com.sandipak.financedashboard.model.*;
import com.sandipak.financedashboard.repository.FinancialRecordRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    @Autowired
    private FinancialRecordRepository recordRepository;

    public DashboardSummaryResponse getSummary() {

        List<FinancialRecord> records = recordRepository.findByIsDeletedFalse();

        BigDecimal totalIncome = records.stream()
                .filter(r -> r.getType() == RecordType.INCOME)
                .map(FinancialRecord::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpenses = records.stream()
                .filter(r -> r.getType() == RecordType.EXPENSE)
                .map(FinancialRecord::getAmount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal netBalance = totalIncome.subtract(totalExpenses);

        return new DashboardSummaryResponse(
                totalIncome,
                totalExpenses,
                netBalance,
                "INR"
        );
    }

    public List<CategorySummaryResponse> getCategorySummary() {

        List<FinancialRecord> records = recordRepository.findByIsDeletedFalse();

        Map<String, BigDecimal> categoryMap = records.stream()
                .collect(Collectors.groupingBy(
                        FinancialRecord::getCategory,
                        Collectors.mapping(
                                FinancialRecord::getAmount,
                                Collectors.reducing(BigDecimal.ZERO, BigDecimal::add)
                        )
                ));

        return categoryMap.entrySet()
                .stream()
                .map(entry -> new CategorySummaryResponse(
                        entry.getKey(),
                        entry.getValue()
                ))
                .collect(Collectors.toList());
    }

    public List<MonthlyTrendResponse> getTrends() {

        List<FinancialRecord> records = recordRepository.findByIsDeletedFalse();

        Map<String, List<FinancialRecord>> grouped = records.stream()
                .collect(Collectors.groupingBy(
                        r -> r.getDate().format(DateTimeFormatter.ofPattern("yyyy-MM"))
                ));

        List<MonthlyTrendResponse> trends = new ArrayList<>();

        for (Map.Entry<String, List<FinancialRecord>> entry : grouped.entrySet()) {

            BigDecimal income = entry.getValue().stream()
                    .filter(r -> r.getType() == RecordType.INCOME)
                    .map(FinancialRecord::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            BigDecimal expense = entry.getValue().stream()
                    .filter(r -> r.getType() == RecordType.EXPENSE)
                    .map(FinancialRecord::getAmount)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);

            trends.add(new MonthlyTrendResponse(
                    entry.getKey(),
                    income,
                    expense
            ));
        }

        return trends;
    }

    public List<FinancialRecordResponse> getRecentRecords() {

        return recordRepository.findByIsDeletedFalse()
                .stream()
                .sorted((a, b) -> b.getCreatedAt().compareTo(a.getCreatedAt()))
                .limit(5)
                .map(record -> FinancialRecordResponse.builder()
                        .id(record.getId())
                        .amount(record.getAmount())
                        .type(record.getType())
                        .category(record.getCategory())
                        .date(record.getDate())
                        .notes(record.getNotes())
                        .createdBy(record.getCreatedBy().getId())
                        .createdAt(record.getCreatedAt())
                        .build()
                )
                .collect(Collectors.toList());
    }
}
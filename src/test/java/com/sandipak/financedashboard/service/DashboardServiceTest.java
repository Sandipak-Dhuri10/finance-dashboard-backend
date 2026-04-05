package com.sandipak.financedashboard.service;

import com.sandipak.financedashboard.dto.*;
import com.sandipak.financedashboard.model.*;
import com.sandipak.financedashboard.repository.FinancialRecordRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class DashboardServiceTest {

    @Mock
    private FinancialRecordRepository recordRepository;

    @InjectMocks
    private DashboardService dashboardService;

    private FinancialRecord createRecord(BigDecimal amount, RecordType type, String category, String date) {
        return FinancialRecord.builder()
                .amount(amount)
                .type(type)
                .category(category)
                .date(LocalDate.parse(date))
                .createdBy(User.builder().id(1L).build())
                .createdAt(LocalDateTime.now())
                .isDeleted(false)
                .build();
    }

    //Test 1: Summary
    @Test
    void testGetSummary() {

        List<FinancialRecord> records = List.of(
                createRecord(BigDecimal.valueOf(50000), RecordType.INCOME, "Salary", "2026-01-10"),
                createRecord(BigDecimal.valueOf(10000), RecordType.EXPENSE, "Rent", "2026-01-12")
        );

        when(recordRepository.findByIsDeletedFalse()).thenReturn(records);

        DashboardSummaryResponse response = dashboardService.getSummary();

        assertEquals(BigDecimal.valueOf(50000), response.getTotalIncome());
        assertEquals(BigDecimal.valueOf(10000), response.getTotalExpenses());
        assertEquals(BigDecimal.valueOf(40000), response.getNetBalance());
    }

    //Test 2: Category Summary
    @Test
    void testGetCategorySummary() {

        List<FinancialRecord> records = List.of(
                createRecord(BigDecimal.valueOf(50000), RecordType.INCOME, "Salary", "2026-01-10"),
                createRecord(BigDecimal.valueOf(20000), RecordType.INCOME, "Salary", "2026-02-10")
        );

        when(recordRepository.findByIsDeletedFalse()).thenReturn(records);

        List<CategorySummaryResponse> result = dashboardService.getCategorySummary();

        assertEquals(1, result.size());
        assertEquals("Salary", result.get(0).getCategory());
        assertEquals(BigDecimal.valueOf(70000), result.get(0).getTotalAmount());
    }

    //Test 3: Trends
    @Test
    void testGetTrends() {

        List<FinancialRecord> records = List.of(
                createRecord(BigDecimal.valueOf(50000), RecordType.INCOME, "Salary", "2026-01-10"),
                createRecord(BigDecimal.valueOf(10000), RecordType.EXPENSE, "Rent", "2026-01-12"),
                createRecord(BigDecimal.valueOf(20000), RecordType.INCOME, "Freelance", "2026-02-05")
        );

        when(recordRepository.findByIsDeletedFalse()).thenReturn(records);

        List<MonthlyTrendResponse> result = dashboardService.getTrends();

        assertFalse(result.isEmpty());
    }

    //Test 4: Recent Records
    @Test
    void testGetRecentRecords() {

        FinancialRecord r1 = createRecord(BigDecimal.valueOf(1000), RecordType.EXPENSE, "Food", "2026-01-01");
        FinancialRecord r2 = createRecord(BigDecimal.valueOf(2000), RecordType.INCOME, "Salary", "2026-01-02");

        when(recordRepository.findByIsDeletedFalse()).thenReturn(List.of(r1, r2));

        List<FinancialRecordResponse> result = dashboardService.getRecentRecords();

        assertEquals(2, result.size());
    }
}
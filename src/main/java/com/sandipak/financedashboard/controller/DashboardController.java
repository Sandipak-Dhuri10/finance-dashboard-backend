package com.sandipak.financedashboard.controller;

import com.sandipak.financedashboard.dto.*;
import com.sandipak.financedashboard.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    @Autowired
    private DashboardService dashboardService;

    // Summary (ALL roles)
    @GetMapping("/summary")
    public DashboardSummaryResponse getSummary() {
        return dashboardService.getSummary();
    }

    // Category summary (ANALYST, ADMIN)
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    @GetMapping("/by-category")
    public List<CategorySummaryResponse> getCategorySummary() {
        return dashboardService.getCategorySummary();
    }

    // Monthly trends (ANALYST, ADMIN)
    @PreAuthorize("hasAnyRole('ANALYST', 'ADMIN')")
    @GetMapping("/trends")
    public List<MonthlyTrendResponse> getTrends() {
        return dashboardService.getTrends();
    }

    // Recent records (ALL roles)
    @GetMapping("/recent")
    public List<FinancialRecordResponse> getRecentRecords() {
        return dashboardService.getRecentRecords();
    }
}
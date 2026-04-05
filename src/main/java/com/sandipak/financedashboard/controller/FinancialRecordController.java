package com.sandipak.financedashboard.controller;

import com.sandipak.financedashboard.dto.*;
import com.sandipak.financedashboard.service.FinancialRecordService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/records")
public class FinancialRecordController {

    @Autowired
    private FinancialRecordService recordService;

    // Create record (ADMIN only)
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    public FinancialRecordResponse createRecord(@Valid @RequestBody FinancialRecordRequest request) {
        return recordService.createRecord(request);
    }

    // Get all records (ALL roles)
    @GetMapping
    public List<FinancialRecordResponse> getAllRecords() {
        return recordService.getAllRecords();
    }

    // Get record by ID (ALL roles)
    @GetMapping("/{id}")
    public FinancialRecordResponse getRecordById(@PathVariable Long id) {
        return recordService.getRecordById(id);
    }

    // Update record (ADMIN only)
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public FinancialRecordResponse updateRecord(@PathVariable Long id,
                                                @Valid @RequestBody FinancialRecordRequest request) {
        return recordService.updateRecord(id, request);
    }

    // Delete record (soft delete) (ADMIN only)
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    public String deleteRecord(@PathVariable Long id) {
        recordService.deleteRecord(id);
        return "Record deleted successfully";
    }
}
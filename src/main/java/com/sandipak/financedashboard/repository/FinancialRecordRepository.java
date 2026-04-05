package com.sandipak.financedashboard.repository;

import com.sandipak.financedashboard.model.FinancialRecord;
import com.sandipak.financedashboard.model.RecordType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface FinancialRecordRepository extends JpaRepository<FinancialRecord, Long> {

    // Soft delete filter
    List<FinancialRecord> findByIsDeletedFalse();

    // Filter by type
    List<FinancialRecord> findByTypeAndIsDeletedFalse(RecordType type);

    // Filter by category
    List<FinancialRecord> findByCategoryAndIsDeletedFalse(String category);

    // Date range filter
    List<FinancialRecord> findByDateBetweenAndIsDeletedFalse(LocalDate startDate, LocalDate endDate);
}
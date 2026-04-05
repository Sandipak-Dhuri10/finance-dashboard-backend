package com.sandipak.financedashboard.service;

import com.sandipak.financedashboard.dto.*;
import com.sandipak.financedashboard.model.*;
import com.sandipak.financedashboard.repository.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(org.mockito.junit.jupiter.MockitoExtension.class)
class FinancialRecordServiceTest {

    @Mock
    private FinancialRecordRepository recordRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private FinancialRecordService recordService;

    private User user;

    @BeforeEach
    void setup() {
        user = User.builder()
                .id(1L)
                .email("test@gmail.com")
                .build();

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("test@gmail.com", null)
        );
    }

    //Test 1: Create Record
    @Test
    void testCreateRecord() {

        FinancialRecordRequest request = new FinancialRecordRequest(
                BigDecimal.valueOf(5000),
                RecordType.INCOME,
                "Salary",
                LocalDate.now(),
                "Test"
        );

        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(user));

        when(recordRepository.save(any())).thenAnswer(i -> i.getArgument(0));

        FinancialRecordResponse response = recordService.createRecord(request);

        assertNotNull(response);
        assertEquals("Salary", response.getCategory());
    }

    //Test 2: Get All Records
    @Test
    void testGetAllRecords() {

        FinancialRecord record = FinancialRecord.builder()
                .id(1L)
                .amount(BigDecimal.valueOf(1000))
                .type(RecordType.EXPENSE)
                .category("Food")
                .createdBy(user)
                .isDeleted(false)
                .createdAt(LocalDateTime.now())
                .build();

        when(recordRepository.findByIsDeletedFalse())
                .thenReturn(List.of(record));

        List<FinancialRecordResponse> result = recordService.getAllRecords();

        assertEquals(1, result.size());
    }

    // Test 3: Get Record By ID
    @Test
    void testGetRecordById() {

        FinancialRecord record = FinancialRecord.builder()
                .id(1L)
                .isDeleted(false)
                .createdBy(user)
                .createdAt(LocalDateTime.now())
                .build();

        when(recordRepository.findById(1L))
                .thenReturn(Optional.of(record));

        FinancialRecordResponse response = recordService.getRecordById(1L);

        assertNotNull(response);
    }

    //Test 4: Update Record
    @Test
    void testUpdateRecord() {

        FinancialRecord record = FinancialRecord.builder()
                .id(1L)
                .amount(BigDecimal.valueOf(1000))
                .type(RecordType.EXPENSE)
                .category("Old")
                .date(LocalDate.now())
                .notes("Old")
                .createdBy(user)
                .createdAt(LocalDateTime.now())
                .isDeleted(false)
                .build();

        FinancialRecordRequest request = new FinancialRecordRequest(
                BigDecimal.valueOf(2000),
                RecordType.INCOME,
                "Updated",
                LocalDate.now(),
                "Updated"
        );

        when(recordRepository.findById(1L))
                .thenReturn(Optional.of(record));

        when(recordRepository.save(any()))
                .thenAnswer(i -> i.getArgument(0));  // IMPORTANT FIX

        FinancialRecordResponse response = recordService.updateRecord(1L, request);

        assertNotNull(response);
        assertEquals("Updated", response.getCategory());
        assertEquals(BigDecimal.valueOf(2000), response.getAmount());
    }

    //Test 5: Soft Delete
    @Test
    void testDeleteRecord() {

        FinancialRecord record = FinancialRecord.builder()
                .id(1L)
                .isDeleted(false)
                .build();

        when(recordRepository.findById(1L))
                .thenReturn(Optional.of(record));

        recordService.deleteRecord(1L);

        assertTrue(record.isDeleted());
        verify(recordRepository, times(1)).save(record);
    }
}
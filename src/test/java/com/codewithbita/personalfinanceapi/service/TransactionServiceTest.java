package com.codewithbita.personalfinanceapi.service;

import com.codewithbita.personalfinanceapi.entity.BudgetEntity;
import com.codewithbita.personalfinanceapi.entity.TransactionEntity;
import com.codewithbita.personalfinanceapi.enums.TransactionType;
import com.codewithbita.personalfinanceapi.mapper.TransactionMapper;
import com.codewithbita.personalfinanceapi.model.BudgetCheckResult;
import com.codewithbita.personalfinanceapi.repository.BudgetRepository;
import com.codewithbita.personalfinanceapi.repository.MonthlySummaryRepository;
import com.codewithbita.personalfinanceapi.repository.TransactionRepository;
import com.codewithbita.personalfinanceapi.validator.TransactionValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class TransactionServiceTest {

    @Mock
    private TransactionRepository transactionRepository;

    @Mock
    private TransactionMapper transactionMapper;

    @Mock
    private TransactionValidator transactionValidator;

    @Mock
    private MonthlySummaryRepository monthlySummaryRepository;

    @Mock
    private BudgetRepository budgetRepository;

    @InjectMocks
    private TransactionService transactionService;

    @BeforeEach
    void setUp() {
    }

    @Test
    void checkRelatedBudgets_shouldReturnEmptyList_whenUserHasNoBudgets() {

        TransactionEntity transaction = new TransactionEntity();
        transaction.setUserId(2L);
        transaction.setCategoryId(8L);
        transaction.setTransactionDate(LocalDate.of(2026, 10, 6));
        transaction.setTransactionType(TransactionType.EXPENSE);
        transaction.setAmount(new BigDecimal("250000.00"));

        when(budgetRepository.findByUserIdAndYearAndMonth(
                2L, 2026, 10
        )).thenReturn(Collections.emptyList());

        List<BudgetCheckResult> result =
                transactionService.checkRelatedBudgets(transaction);

        assertNotNull(result);
        assertTrue(result.isEmpty());

        verify(budgetRepository).findByUserIdAndYearAndMonth(
                2L, 2026, 10
        );

        verifyNoInteractions(transactionRepository);
    }

    @Test
    void checkRelatedBudgets_shouldReturnCorrectResult_whenGlobalBudgetExists() {

        // Arrange: create transaction
        TransactionEntity transaction = new TransactionEntity();
        transaction.setUserId(2L);
        transaction.setCategoryId(8L);
        transaction.setTransactionDate(LocalDate.of(2026, 10, 6));
        transaction.setTransactionType(TransactionType.EXPENSE);
        transaction.setAmount(new BigDecimal("250000"));

        // Arrange: create global budget
        BudgetEntity budget = new BudgetEntity();
        budget.setId(10L);
        budget.setUserId(2L);
        budget.setCategoryId(null);
        budget.setYear(2026);
        budget.setMonth(10);
        budget.setAmount(new BigDecimal("1000000"));

        when(budgetRepository.findByUserIdAndYearAndMonth(2L, 2026, 10))
                .thenReturn(List.of(budget));

        when(transactionRepository.calculateAllAmountInDateRangeByUserIdForAllCategory(
                2L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        )).thenReturn(new BigDecimal("250000"));

        // Act
        List<BudgetCheckResult> results =
                transactionService.checkRelatedBudgets(transaction);

        // Assert
        assertNotNull(results);
        assertEquals(1, results.size());

        BudgetCheckResult result = results.get(0);

        assertEquals(10L, result.getBudgetId());
        assertEquals(0, result.getSpentAmount().compareTo(new BigDecimal("250000")));
        assertEquals(0, result.getPercent().compareTo(new BigDecimal("25.00")));
        assertFalse(result.isBudgetExceeded());
        assertFalse(result.isWarningThresholdReached());

        verify(transactionRepository).calculateAllAmountInDateRangeByUserIdForAllCategory(
                2L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        );

        verify(transactionRepository, never())
                .calculateAllAmountInDateRangeByUserIdAndCategoryId(
                        anyLong(), any(), any(), any(), any()
                );
    }

    @Test
    void checkRelatedBudgets_shouldReachWarningThreshold_whenSpentAmountIsAtLeast80Percent() {

        // Arrange: create transaction
        TransactionEntity transaction = new TransactionEntity();
        transaction.setUserId(2L);
        transaction.setCategoryId(8L);
        transaction.setTransactionDate(LocalDate.of(2026, 10, 6));
        transaction.setTransactionType(TransactionType.EXPENSE);
        transaction.setAmount(new BigDecimal("850000"));

        // Arrange: create global budget
        BudgetEntity budget = new BudgetEntity();
        budget.setId(10L);
        budget.setUserId(2L);
        budget.setCategoryId(null);
        budget.setYear(2026);
        budget.setMonth(10);
        budget.setAmount(new BigDecimal("1000000"));

        when(budgetRepository.findByUserIdAndYearAndMonth(2L, 2026, 10))
                .thenReturn(List.of(budget));

        when(transactionRepository.calculateAllAmountInDateRangeByUserIdForAllCategory(
                2L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        )).thenReturn(new BigDecimal("850000"));

        // Act
        List<BudgetCheckResult> results =
                transactionService.checkRelatedBudgets(transaction);

        // Assert
        assertNotNull(results);
        assertEquals(1, results.size());

        BudgetCheckResult result = results.get(0);

        assertEquals(10L, result.getBudgetId());
        assertEquals(0, result.getSpentAmount().compareTo(new BigDecimal("850000")));
        assertEquals(0, result.getPercent().compareTo(new BigDecimal("85.00")));
        assertFalse(result.isBudgetExceeded());
        assertTrue(result.isWarningThresholdReached());

        verify(transactionRepository).calculateAllAmountInDateRangeByUserIdForAllCategory(
                2L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        );

        verify(transactionRepository, never())
                .calculateAllAmountInDateRangeByUserIdAndCategoryId(
                        anyLong(), any(), any(), any(), any()
                );
    }

    @Test
    void checkRelatedBudgets_shouldMarkBudgetAsExceeded_whenSpentAmountEqualsBudgetAmount() {

        // Arrange: create transaction
        TransactionEntity transaction = new TransactionEntity();
        transaction.setUserId(2L);
        transaction.setCategoryId(8L);
        transaction.setTransactionDate(LocalDate.of(2026, 10, 6));
        transaction.setTransactionType(TransactionType.EXPENSE);
        transaction.setAmount(new BigDecimal("1000000"));

        // Arrange: create global budget
        BudgetEntity budget = new BudgetEntity();
        budget.setId(10L);
        budget.setUserId(2L);
        budget.setCategoryId(null);
        budget.setYear(2026);
        budget.setMonth(10);
        budget.setAmount(new BigDecimal("1000000"));

        when(budgetRepository.findByUserIdAndYearAndMonth(2L, 2026, 10))
                .thenReturn(List.of(budget));

        when(transactionRepository.calculateAllAmountInDateRangeByUserIdForAllCategory(
                2L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        )).thenReturn(new BigDecimal("1000000"));

        // Act
        List<BudgetCheckResult> results =
                transactionService.checkRelatedBudgets(transaction);

        // Assert
        assertNotNull(results);
        assertEquals(1, results.size());

        BudgetCheckResult result = results.get(0);

        assertEquals(10L, result.getBudgetId());
        assertEquals(0, result.getSpentAmount().compareTo(new BigDecimal("1000000")));
        assertEquals(0, result.getPercent().compareTo(new BigDecimal("100.00")));
        assertTrue(result.isBudgetExceeded());
        assertFalse(result.isWarningThresholdReached());

        verify(transactionRepository).calculateAllAmountInDateRangeByUserIdForAllCategory(
                2L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        );

        verify(transactionRepository, never())
                .calculateAllAmountInDateRangeByUserIdAndCategoryId(
                        anyLong(), any(), any(), any(), any()
                );
    }

    @Test
    void checkRelatedBudgets_shouldCalculateSpentAmountForSpecificCategory() {

        // Arrange: create transaction
        TransactionEntity transaction = new TransactionEntity();
        transaction.setUserId(2L);
        transaction.setCategoryId(8L);
        transaction.setTransactionDate(LocalDate.of(2026, 10, 6));
        transaction.setTransactionType(TransactionType.EXPENSE);
        transaction.setAmount(new BigDecimal("200000"));

        // Arrange: create category-specific budget
        BudgetEntity budget = new BudgetEntity();
        budget.setId(10L);
        budget.setUserId(2L);
        budget.setCategoryId(8L);
        budget.setYear(2026);
        budget.setMonth(10);
        budget.setAmount(new BigDecimal("500000"));

        when(budgetRepository.findByUserIdAndYearAndMonth(2L, 2026, 10))
                .thenReturn(List.of(budget));

        when(transactionRepository.calculateAllAmountInDateRangeByUserIdAndCategoryId(
                2L,
                8L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        )).thenReturn(new BigDecimal("200000"));

        // Act
        List<BudgetCheckResult> results =
                transactionService.checkRelatedBudgets(transaction);

        // Assert
        assertNotNull(results);
        assertEquals(1, results.size());

        BudgetCheckResult result = results.get(0);

        assertEquals(10L, result.getBudgetId());
        assertEquals(0, result.getSpentAmount().compareTo(new BigDecimal("200000")));
        assertEquals(0, result.getPercent().compareTo(new BigDecimal("40.00")));
        assertFalse(result.isBudgetExceeded());
        assertFalse(result.isWarningThresholdReached());

        verify(transactionRepository).calculateAllAmountInDateRangeByUserIdForAllCategory(
                2L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        );

        verify(transactionRepository).calculateAllAmountInDateRangeByUserIdAndCategoryId(
                2L,
                8L,
                LocalDate.of(2026, 10, 1),
                LocalDate.of(2026, 11, 1),
                TransactionType.EXPENSE
        );
    }
}

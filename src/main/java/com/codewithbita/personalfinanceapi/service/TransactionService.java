package com.codewithbita.personalfinanceapi.service;

import com.codewithbita.personalfinanceapi.entity.BudgetEntity;
import com.codewithbita.personalfinanceapi.entity.TransactionEntity;
import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.enums.TransactionType;
import com.codewithbita.personalfinanceapi.exception.UserNotFoundException;
import com.codewithbita.personalfinanceapi.mapper.TransactionMapper;
import com.codewithbita.personalfinanceapi.model.BudgetCheckResult;
import com.codewithbita.personalfinanceapi.model.TransactionModel;
import com.codewithbita.personalfinanceapi.model.viewModel.MonthlySummaryViewModel;
import com.codewithbita.personalfinanceapi.repository.BudgetRepository;
import com.codewithbita.personalfinanceapi.repository.MonthlySummaryRepository;
import com.codewithbita.personalfinanceapi.repository.TransactionRepository;
import com.codewithbita.personalfinanceapi.validator.TransactionValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final TransactionValidator transactionValidator;
    private final MonthlySummaryRepository monthlySummaryRepository;
    private final BudgetRepository budgetRepository;

    @Transactional(rollbackFor = Exception.class)
    public TransactionModel.ResponseTransaction createTransaction(TransactionModel.CreateTransaction transactionModel) {
        transactionValidator.validateCreateTransaction(transactionModel);
        TransactionEntity entity = transactionMapper.createTransactionToEntity(transactionModel);
        entity = transactionRepository.save(entity);

        List<BudgetCheckResult> budgetCheckResults = new ArrayList<>();
        if (entity.getTransactionType() == TransactionType.EXPENSE) {
            budgetCheckResults =  checkRelatedBudgets(entity);
        }
        TransactionModel.ResponseTransaction model = transactionMapper.entityToResponseTransaction(entity);
        model.setBudgetChecks(budgetCheckResults);
        return model;
    }

    @Transactional(readOnly = true)
    public TransactionModel.ResponseTransaction getTransaction(Long id) {
        TransactionEntity entity = transactionRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.TRANSACTION_NOT_FOUND)
        );
        return transactionMapper.entityToResponseTransaction(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteTransaction(Long id) {
        TransactionEntity entity = transactionRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.TRANSACTION_NOT_FOUND)
        );
        transactionRepository.delete(entity);
    }

    @Transactional(readOnly = true)
    public List<MonthlySummaryViewModel> getMonthlySummary(TransactionModel.MonthlySummaryModel summaryModel) {
        return monthlySummaryRepository.findMonthlySummary(summaryModel.getUserId(), summaryModel.getYear(), summaryModel.getMonth());
    }

    @Transactional(readOnly = true)
    public List<BudgetCheckResult> checkRelatedBudgets(TransactionEntity transaction) {

        LocalDate transactionDate = transaction.getTransactionDate();

        int year = transactionDate.getYear();
        int month = transactionDate.getMonthValue();

        List<BudgetEntity> budgets =
                budgetRepository.findByUserIdAndYearAndMonth(
                        transaction.getUserId(), year, month);

        if (budgets.isEmpty()) {
            return Collections.emptyList();
        }

        YearMonth yearMonth = YearMonth.of(year, month);
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.plusMonths(1).atDay(1);

        BigDecimal expenseForAllCategories =
                transactionRepository
                        .calculateAllAmountInDateRangeByUserIdForAllCategory(
                                transaction.getUserId(),
                                startDate,
                                endDate,
                                TransactionType.EXPENSE);


        ArrayList<BudgetCheckResult> results = new ArrayList<>();

        for (BudgetEntity budget : budgets) {

            // Skip budgets unrelated to this transaction
            if (budget.getCategoryId() != null
                    && !budget.getCategoryId().equals(transaction.getCategoryId())) {
                continue;
            }

            BigDecimal spentAmount;

            if (budget.getCategoryId() == null) {
                // Global budget: all expense categories
                spentAmount = expenseForAllCategories;
            } else {
                // Category-specific budget
                spentAmount =
                        transactionRepository
                                .calculateAllAmountInDateRangeByUserIdAndCategoryId(
                                        transaction.getUserId(),
                                        budget.getCategoryId(),
                                        startDate,
                                        endDate,
                                        TransactionType.EXPENSE);
            }

            boolean budgetExceeded =
                    spentAmount.compareTo(budget.getAmount()) >= 0;

            BigDecimal percent = spentAmount
                    .multiply(BigDecimal.valueOf(100))
                    .divide(budget.getAmount(), 2, RoundingMode.HALF_UP);

            log.debug(
                    "Budget id={}, spentAmount={}, percent={}, exceeded={}",
                    budget.getId(),
                    spentAmount,
                    percent,
                    budgetExceeded
            );

            boolean warningThresholdReached =
                    spentAmount.multiply(BigDecimal.valueOf(100))
                            .compareTo(budget.getAmount().multiply(BigDecimal.valueOf(80))) >= 0
                            && !budgetExceeded;


            BudgetCheckResult result = new BudgetCheckResult();
            result.setBudgetId(budget.getId());
            result.setSpentAmount(spentAmount);
            result.setPercent(percent);
            result.setWarningThresholdReached(warningThresholdReached);
            result.setBudgetExceeded(budgetExceeded);

            results.add(result);

        }
        return results;
    }
}
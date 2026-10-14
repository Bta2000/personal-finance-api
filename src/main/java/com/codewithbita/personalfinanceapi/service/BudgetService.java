package com.codewithbita.personalfinanceapi.service;

import com.codewithbita.personalfinanceapi.entity.BudgetEntity;
import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.enums.TransactionType;
import com.codewithbita.personalfinanceapi.exception.BindingException;
import com.codewithbita.personalfinanceapi.exception.UserNotFoundException;
import com.codewithbita.personalfinanceapi.mapper.BudgetMapper;
import com.codewithbita.personalfinanceapi.model.BudgetModel;
import com.codewithbita.personalfinanceapi.repository.BudgetRepository;
import com.codewithbita.personalfinanceapi.repository.TransactionRepository;
import com.codewithbita.personalfinanceapi.validator.BudgetValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final BudgetMapper budgetMapper;
    private final BudgetValidator budgetValidator;
    private final TransactionRepository transactionRepository;

    @Transactional(rollbackFor = Exception.class)
    public BudgetModel.ResponseBudget createBudget(BudgetModel.CreateBudget budget) {
        budgetValidator.validateCreateBudget(budget);
        BudgetEntity entity = budgetMapper.createBudgetToEntity(budget);
        entity = budgetRepository.save(entity);
        return budgetMapper.entityToResponseModel(entity);
    }

    @Transactional(readOnly = true)
    public BudgetModel.ResponseBudget getBudgetById(Long id) {
        BudgetEntity entity = budgetRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.BUDGET_NOT_FOUND)
        );
        return budgetMapper.entityToResponseModel(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteBudget(Long id) {
        BudgetEntity entity = budgetRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.BUDGET_NOT_FOUND)
        );
        budgetRepository.delete(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    public Map<String, Object> findRemindAndPercentAmount(Long budgetId) {

        BudgetEntity budget = budgetRepository.findById(budgetId).orElseThrow(
                () -> new UserNotFoundException(MessageCode.BUDGET_NOT_FOUND)
        );

        if (budget.getCategoryId() == null) {
            BindingException exception = new BindingException();
            exception.addMessageCode(
                    MessageCode.BUDGET_CATEGORY_REQUIRED_FOR_STATUS
            );
            throw exception;
        }

        YearMonth yearMonth = YearMonth.of(budget.getYear(), budget.getMonth());
        LocalDate startDate = yearMonth.atDay(1);
        LocalDate endDate = yearMonth.plusMonths(1).atDay(1);

        TransactionType expense = TransactionType.EXPENSE;

        BigDecimal spentAmount = transactionRepository.calculateAllAmountInDateRangeByUserIdAndCategoryId(budget.getUserId(), budget.getCategoryId(), startDate, endDate, expense);

        if (spentAmount == null) {
            spentAmount = BigDecimal.ZERO;
        }

        BigDecimal budgetAmount = budget.getAmount();

        BigDecimal remainingAmount =
                budgetAmount.subtract(spentAmount);

        BigDecimal percent = spentAmount
                .multiply(BigDecimal.valueOf(100))
                .divide(budgetAmount, 2, RoundingMode.HALF_UP);

        Map<String, Object> parameters = new HashMap<>();
        parameters.put("budgetAmount", budgetAmount);
        parameters.put("spentAmount", spentAmount);
        parameters.put("remainingAmount", remainingAmount);
        parameters.put("percent", percent);

        return parameters;
    }
}
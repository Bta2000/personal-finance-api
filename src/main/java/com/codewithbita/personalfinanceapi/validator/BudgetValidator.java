package com.codewithbita.personalfinanceapi.validator;

import com.codewithbita.personalfinanceapi.entity.CategoryEntity;
import com.codewithbita.personalfinanceapi.entity.UserEntity;
import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.exception.BindingException;
import com.codewithbita.personalfinanceapi.model.BudgetModel;
import com.codewithbita.personalfinanceapi.repository.BudgetRepository;
import com.codewithbita.personalfinanceapi.repository.CategoryRepository;
import com.codewithbita.personalfinanceapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class BudgetValidator {

    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final BudgetRepository budgetRepository;

    public void validateCreateBudget(BudgetModel.CreateBudget createBudget) throws BindingException {

        BindingException bindingException = new BindingException();

        validateNullValue(createBudget, bindingException);

        if (createBudget.getAmount() != null)
            validateBudgetAmount(createBudget.getAmount(), bindingException);

        if (createBudget.getMonth() != null)
            validateBudgetMonth(createBudget.getMonth(), bindingException);

        if (createBudget.getUserId() != null)
            validateValidUser(createBudget.getUserId(), bindingException);

        if (createBudget.getCategoryId() != null && createBudget.getUserId() != null)
            validateCategoryBudget(createBudget.getCategoryId(), createBudget.getUserId(), bindingException);

        if (createBudget.getYear() != null)
            validateBudgetYear(createBudget.getYear(), bindingException);

        if (createBudget.getYear() != null && createBudget.getMonth() != null && createBudget.getUserId() != null)
            validateRepeatedBudget(createBudget.getYear(), createBudget.getMonth(), createBudget.getCategoryId(), createBudget.getUserId() ,bindingException);

        if (!bindingException.getMessageCodes().isEmpty())
            throw bindingException;
    }

    private void validateNullValue(BudgetModel.CreateBudget createBudget, BindingException bindingException) {

        if (createBudget.getAmount() == null)
            bindingException.addMessageCode(MessageCode.BUDGET_AMOUNT_REQUIRED);
        if (createBudget.getYear() == null)
            bindingException.addMessageCode(MessageCode.BUDGET_YEAR_REQUIRED);
        if (createBudget.getMonth() == null)
            bindingException.addMessageCode(MessageCode.BUDGET_MONTH_REQUIRED);
        if (createBudget.getUserId() == null)
            bindingException.addMessageCode(MessageCode.BUDGET_USER_REQUIRED);

    }

    private void validateBudgetAmount(BigDecimal amount, BindingException bindingException) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0)
            bindingException.addMessageCode(MessageCode.BUDGET_AMOUNT_NOT_VALID);
    }
    
    private void validateBudgetMonth(Integer month, BindingException bindingException) {
        if (month <1 || month>12)
            bindingException.addMessageCode(MessageCode.BUDGET_MONTH_NOT_VALID);
    }

    private void validateValidUser(Long userId, BindingException bindingException) {
        Optional<UserEntity> user = userRepository.findById(userId);
        if (user.isEmpty())
            bindingException.addMessageCode(MessageCode.BUDGET_USER_MISMATCH);
    }

    private void validateCategoryBudget(Long categoryId, Long userId ,BindingException bindingException) {
        Optional<CategoryEntity> category = categoryRepository.findById(categoryId);
        if (category.isEmpty())
            bindingException.addMessageCode(MessageCode.BUDGET_CATEGORY_MISMATCH);

        if (category.isPresent() && !userId.equals(category.get().getUserId()))
            bindingException.addMessageCode(MessageCode.BUDGET_CATEGORY_USER_MISMATCH);
    }

    private void validateBudgetYear(Integer year, BindingException bindingException) {
        if (year <= 0)
            bindingException.addMessageCode(MessageCode.BUDGET_YEAR_NOT_VALID);
    }

    private void validateRepeatedBudget(Integer year, Integer month, Long categoryId, Long userId ,BindingException bindingException) {

        Boolean exist = budgetRepository.existsByYearAndMonthAndCategoryIdAndUserId(year, month, categoryId, userId);

        if (exist)
            bindingException.addMessageCode(MessageCode.REPEATED_BUDGET_CATEGORY);

    }
}
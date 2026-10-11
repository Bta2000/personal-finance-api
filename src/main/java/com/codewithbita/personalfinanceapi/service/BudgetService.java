package com.codewithbita.personalfinanceapi.service;

import com.codewithbita.personalfinanceapi.entity.BudgetEntity;
import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.exception.UserNotFoundException;
import com.codewithbita.personalfinanceapi.mapper.BudgetMapper;
import com.codewithbita.personalfinanceapi.model.BudgetModel;
import com.codewithbita.personalfinanceapi.repository.BudgetRepository;
import com.codewithbita.personalfinanceapi.validator.BudgetValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BudgetService {

    private final BudgetRepository budgetRepository;
    private final BudgetMapper budgetMapper;
    private final BudgetValidator budgetValidator;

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
}
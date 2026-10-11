package com.codewithbita.personalfinanceapi.mapper;

import com.codewithbita.personalfinanceapi.entity.BudgetEntity;
import com.codewithbita.personalfinanceapi.model.BudgetModel;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_NULL
)
public interface BudgetMapper {

    BudgetModel.ResponseBudget entityToResponseModel(BudgetEntity budgetEntity);

    BudgetEntity createBudgetToEntity(BudgetModel.CreateBudget createBudget);
}
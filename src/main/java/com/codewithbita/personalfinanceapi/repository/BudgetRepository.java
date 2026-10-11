package com.codewithbita.personalfinanceapi.repository;

import com.codewithbita.personalfinanceapi.entity.BudgetEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BudgetRepository extends JpaRepository<BudgetEntity, Long> {

    Boolean existsByYearAndMonthAndCategoryIdAndUserId(Integer year, Integer month, Long categoryId, Long userId);
}
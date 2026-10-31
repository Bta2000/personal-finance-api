package com.codewithbita.personalfinanceapi.model;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class BudgetCheckResult {

    private Long budgetId;
    private BigDecimal spentAmount;
    private BigDecimal percent;
    private boolean budgetExceeded;
    private boolean warningThresholdReached;

}
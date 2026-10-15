package com.codewithbita.personalfinanceapi.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@Schema(name = "BudgetModel")
public class BudgetModel {
    // بودجه

    @Getter
    @Setter
    @Schema(name = "BudgetModel.CreateBudget")
    public static class CreateBudget {

        private BigDecimal amount;
        // مبلغ بودجه

        private Integer year;
        // سال

        private Integer month;
        // ماه

        private Long categoryId;
        // دسته بندی مربوط به بودجه

        private Long userId;
        // صاحب بودجه

    }

    @Getter
    @Setter
    @Schema(name = "BudgetModel.ResponseBudget")
    public static class ResponseBudget {

        private Long id;
        // شناسه ی بودجه

        private BigDecimal amount;
        // مبلغ بودجه

        private Integer year;
        // سال

        private Integer month;
        // ماه

        private Long categoryId;
        // دسته بندی مربوط به بودجه

        private Long userId;
        // صاحب بودجه
    }

    @Getter
    @Setter
    @Schema(name = "ResponseRemindAndPercentAmount")
    public static class ResponseRemindAndPercentAmount {

        private BigDecimal budgetAmount;
        private BigDecimal spentAmount;
        private BigDecimal remainingAmount;
        private BigDecimal percent;

    }
}
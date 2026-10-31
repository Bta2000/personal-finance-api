package com.codewithbita.personalfinanceapi.model;

import com.codewithbita.personalfinanceapi.enums.TransactionType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Schema(name = "TransactionModel")
@Getter
@Setter
public class TransactionModel {

    @Schema(name = "TransactionModel.CreateTransaction")
    @Getter
    @Setter
    public static class CreateTransaction {

        private BigDecimal amount;
        // مبلغ تراکنش

        private String description;
        // توضیح

        private LocalDate transactionDate;
        // تاریخ تراکنش

        private TransactionType transactionType;
        // نوع تراکنش

        private Long categoryId;
        // شناسه دسته بندی

        private Long userId;
        // شناسه کاربر
    }

    @Schema(name = "TransactionModel.ResponseTransaction")
    @Getter
    @Setter
    public static class ResponseTransaction {

        private Long id;
        // شناسه تراکنش

        private BigDecimal amount;
        // مبلغ تراکنش

        private String description;
        // توضیح

        private LocalDate transactionDate;
        // تاریخ تراکنش

        private TransactionType transactionType;
        // نوع تراکنش

        private Long categoryId;
        // شناسه دسته بندی

        private Long userId;
        // شناسه کاربر

        // check budget necessity
        private List<BudgetCheckResult> budgetChecks;
    }

    @Getter
    @Setter
    @Schema(name = "TransactionModel.MonthlySummaryModel")
    public static class MonthlySummaryModel {

        private Long userId = 0L;
        // شناسه کاربر

        private Integer year = 0;
        // سال

        private Integer month = 0;
        // ماه

    }
}
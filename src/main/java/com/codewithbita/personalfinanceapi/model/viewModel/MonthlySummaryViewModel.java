package com.codewithbita.personalfinanceapi.model.viewModel;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;

@Getter
@Setter
@Entity
@Immutable
public class MonthlySummaryViewModel {

    @Id
    @Column(name = "id")
    private Long id;
    // شماره ردیف

    @Column(name = "user_id")
    private Long userId;
    // شناسه کاربر

    @Column(name = "year")
    private Integer year;
    // سال

    @Column(name = "month")
    private Integer month;
    // ماه

    @Column(name = "total_income")
    private BigDecimal totalIncome;
    // مجموع درامد ها

    @Column(name = "total_expense")
    private BigDecimal totalExpense;
    // مجموع هزینه ها

    @Column(name = "balance")
    private BigDecimal balance;
    // تعادل
}
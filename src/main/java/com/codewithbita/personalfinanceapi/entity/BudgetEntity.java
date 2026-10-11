package com.codewithbita.personalfinanceapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Entity
@Table(name = "budget", schema = "personal_finance")
@Getter
@Setter
public class BudgetEntity {
    // بودجه

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // شناسه ی بودجه

    @NotNull
    @Column(name = "amount", nullable = false)
    private BigDecimal amount;
    // مبلغ بودجه

    @NotNull
    @Column(name = "year", nullable = false)
    private Integer year;
    // سال

    @NotNull
    @Column(name = "month", nullable = false)
    private Integer month;
    // ماه

    @Column(name = "category_id")
    private Long categoryId;
    // دسته بندی مربوط به بودجه

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;
    // صاحب بودجه
}
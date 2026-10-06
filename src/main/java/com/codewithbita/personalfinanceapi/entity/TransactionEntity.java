package com.codewithbita.personalfinanceapi.entity;

import com.codewithbita.personalfinanceapi.enums.TransactionType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "transactions", schema = "personal_finance")
@Getter
@Setter
public class TransactionEntity {
    // تراکنش

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // شناسه تراکنش

    @NotNull
    @Column(name = "amount", nullable = false)
    private BigDecimal amount;
    // مبلغ تراکنش

    @Column(name = "description")
    private String description;
    // توضیح

    @NotNull
    @Column(name = "transaction_date", nullable = false)
    private LocalDate transactionDate;
    // تاریخ تراکنش

    @NotNull
    @Column(name = "transaction_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;
    // نوع تراکنش

    @NotNull
    @Column(name = "category_id", nullable = false)
    private Long categoryId;
    // شناسه دسته بندی

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;
    // شناسه کاربر
}
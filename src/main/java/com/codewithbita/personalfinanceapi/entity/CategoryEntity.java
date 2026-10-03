package com.codewithbita.personalfinanceapi.entity;

import com.codewithbita.personalfinanceapi.enums.CategoryType;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "category", schema = "personal_finance")
@Getter
@Setter
public class CategoryEntity {
    // دسته‌بندی تراکنش‌ها

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    // شناسه دسته بندی

    @NotBlank
    @Column(name = "name", nullable = false)
    private  String name;
    // عنوان دسته بندی

    @NotNull
    @Column(name = "category_type", nullable = false)
    @Enumerated(EnumType.STRING)
    private CategoryType categoryType;
    // نوع دسته بندی

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;
    // شناسه کاربر
}
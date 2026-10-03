package com.codewithbita.personalfinanceapi.model;

import com.codewithbita.personalfinanceapi.enums.CategoryType;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.Setter;

@Schema(name = "CategoryModel")
@Getter
@Setter
public class CategoryModel {
    // دسته‌بندی تراکنش‌ها


    @Getter
    @Setter
    @Schema(name = "CategoryModel.CreateCategoryModel")
    public static class CreateCategoryModel {

        private  String name;
        // عنوان دسته بندی

        private CategoryType categoryType;
        // نوع دسته بندی

        private Long userId;
        // شناسه کاربر

    }

    @Getter
    @Setter
    @Schema(name = "CategoryModel.ResponseCategory")
    public static class ResponseCategory {

        private Long id;
        // شناسه دسته بندی

        private  String name;
        // عنوان دسته بندی

        private CategoryType categoryType;
        // نوع دسته بندی

        private Long userId;
        // شناسه کاربر

    }
}
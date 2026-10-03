package com.codewithbita.personalfinanceapi.controller;

import com.codewithbita.personalfinanceapi.enums.CategoryType;
import com.codewithbita.personalfinanceapi.model.CategoryModel;
import com.codewithbita.personalfinanceapi.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CategoryController {

    private final CategoryService categoryService;

    @PostMapping("/create-category")
    public ResponseEntity<?> createCategory(@Valid @RequestBody CategoryModel.CreateCategoryModel model) {
        CategoryModel.ResponseCategory categoryModel = categoryService.createCategory(model);
        return ResponseEntity.ok(categoryModel);
    }

    @GetMapping("/get-category/{id}")
    public ResponseEntity<?> getCategory(@PathVariable Long id) {
        CategoryModel.ResponseCategory categoryModel = categoryService.getCategory(id);
        return ResponseEntity.ok(categoryModel);
    }

    @PostMapping("/delete-category/{id}")
    public ResponseEntity<?> deleteCategory(@PathVariable Long id) {
        categoryService.deleteCategory(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/get-category-type")
    public List<CategoryType> categoryTypeList() {
        return categoryService.getListOfCategoryType();
    }
}
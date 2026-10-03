package com.codewithbita.personalfinanceapi.service;

import com.codewithbita.personalfinanceapi.entity.CategoryEntity;
import com.codewithbita.personalfinanceapi.enums.CategoryType;
import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.exception.UserNotFoundException;
import com.codewithbita.personalfinanceapi.mapper.CategoryMapper;
import com.codewithbita.personalfinanceapi.model.CategoryModel;
import com.codewithbita.personalfinanceapi.repository.CategoryRepository;
import com.codewithbita.personalfinanceapi.repository.UserRepository;
import com.codewithbita.personalfinanceapi.validator.CategoryValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;
    private final CategoryValidator categoryValidator;
    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public CategoryModel.ResponseCategory createCategory(CategoryModel.CreateCategoryModel categoryModel) {
        categoryValidator.createCategoryValidate(categoryModel);
        CategoryEntity categoryEntity = categoryMapper.createCategoryModelToEntity(categoryModel);
        checkValidUserId(categoryEntity);
        categoryEntity = categoryRepository.save(categoryEntity);
        return categoryMapper.entityToResponseCategory(categoryEntity);
    }

    @Transactional(readOnly = true)
    public CategoryModel.ResponseCategory getCategory(Long id) {
        CategoryEntity categoryEntity = categoryRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.CATEGORY_NOT_FOUND)
        );
        return categoryMapper.entityToResponseCategory(categoryEntity);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteCategory(Long id) {
        CategoryEntity categoryEntity = categoryRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.CATEGORY_NOT_FOUND)
        );
        categoryRepository.delete(categoryEntity);
    }

    public List<CategoryType> getListOfCategoryType() {
        return List.of(CategoryType.values());
    }

    public void checkValidUserId(CategoryEntity categoryEntity) {
        userRepository.findById(categoryEntity.getUserId()).orElseThrow(
                () -> new UserNotFoundException(MessageCode.USER_NOT_FOUND)
        );
    }
}
package com.codewithbita.personalfinanceapi.mapper;

import com.codewithbita.personalfinanceapi.entity.CategoryEntity;
import com.codewithbita.personalfinanceapi.model.CategoryModel;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_NULL
)
public interface CategoryMapper {

    CategoryModel.ResponseCategory entityToResponseCategory(CategoryEntity categoryEntity);

    CategoryEntity createCategoryModelToEntity(CategoryModel.CreateCategoryModel categoryModel);
}
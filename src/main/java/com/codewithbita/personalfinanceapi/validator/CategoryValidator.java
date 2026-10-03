package com.codewithbita.personalfinanceapi.validator;

import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.exception.BindingException;
import com.codewithbita.personalfinanceapi.model.CategoryModel;
import org.springframework.stereotype.Component;

@Component
public class CategoryValidator {

    public void createCategoryValidate(CategoryModel.CreateCategoryModel categoryModel) throws BindingException {

        BindingException bindingException = new BindingException();

        validateNullValue(categoryModel, bindingException);

        if (!bindingException.getMessageCodes().isEmpty()) {
            throw bindingException;
        }

    }

    private void validateNullValue (CategoryModel.CreateCategoryModel categoryModel, BindingException bindingException)  {

        if (categoryModel.getName() == null || categoryModel.getName().isBlank())
            bindingException.addMessageCode(MessageCode.CATEGORY_NAME_REQUIRED);

        if (categoryModel.getCategoryType() == null)
            bindingException.addMessageCode(MessageCode.CATEGORY_TYPE_REQUIRED);

        if (categoryModel.getUserId() == null)
            bindingException.addMessageCode(MessageCode.CATEGORY_USER_REQUIRED);

    }
}
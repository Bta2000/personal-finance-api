package com.codewithbita.personalfinanceapi.validator;

import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.exception.BindingException;
import com.codewithbita.personalfinanceapi.model.UserModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor
public class UserValidator {


    public void createUserValidate(UserModel.CreateUserModel createUserModel) throws BindingException {

        BindingException bindingException = new BindingException();

        validateNullValue(createUserModel, bindingException);
        emailValidate(createUserModel, bindingException);
        passwordValidate(createUserModel, bindingException);

        if (!bindingException.getMessageCodes().isEmpty()) {
            throw bindingException;
        }
    }

    public void validateNullValue(UserModel.CreateUserModel createUserModel, BindingException bindingException) {

        if (createUserModel.getFirstName() == null || createUserModel.getFirstName().isBlank()) {
            bindingException.addMessageCode(MessageCode.FIRST_NAME_REQUIRED);
        }

        if (createUserModel.getLastName() == null || createUserModel.getLastName().isBlank()) {
            bindingException.addMessageCode(MessageCode.LAST_NAME_REQUIRED);
        }

        if (createUserModel.getEmail() == null || createUserModel.getEmail().isBlank()) {
            bindingException.addMessageCode(MessageCode.EMAIL_REQUIRED);
        }

        if (createUserModel.getPassword() == null || createUserModel.getPassword().isBlank()) {
            bindingException.addMessageCode(MessageCode.PASSWORD_REQUIRED);
        }
    }

    public void emailValidate(UserModel.CreateUserModel createUserModel, BindingException bindingException) throws BindingException {

        if (createUserModel.getEmail() != null && !createUserModel.getEmail().isBlank()
                && !createUserModel.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            bindingException.addMessageCode(MessageCode.EMAIL_NOT_VALID);
        }

    }

    public void passwordValidate(UserModel.CreateUserModel createUserModel, BindingException bindingException) throws BindingException {

        if (createUserModel.getPassword() != null && !createUserModel.getPassword().isBlank()
                && createUserModel.getPassword().length() < 8) {
            bindingException.addMessageCode(MessageCode.PASSWORD_TOO_SHORT);
        }

    }
}
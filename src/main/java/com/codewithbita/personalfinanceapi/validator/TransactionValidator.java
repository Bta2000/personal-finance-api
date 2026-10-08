package com.codewithbita.personalfinanceapi.validator;

import com.codewithbita.personalfinanceapi.entity.CategoryEntity;
import com.codewithbita.personalfinanceapi.enums.CategoryType;
import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.enums.TransactionType;
import com.codewithbita.personalfinanceapi.exception.BindingException;
import com.codewithbita.personalfinanceapi.exception.UserNotFoundException;
import com.codewithbita.personalfinanceapi.model.TransactionModel;
import com.codewithbita.personalfinanceapi.repository.CategoryRepository;
import com.codewithbita.personalfinanceapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class TransactionValidator {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    public void validateCreateTransaction(TransactionModel.CreateTransaction transaction) throws BindingException {

        BindingException bindingException = new BindingException();

        validateNullValue(transaction, bindingException);
        categoryUserMatching(transaction, bindingException);
        validateTypeMatching(transaction, bindingException);
        validateAmount(transaction, bindingException);

        if (!bindingException.getMessageCodes().isEmpty()) {
            throw bindingException;
        }
    }

    private void validateNullValue(TransactionModel.CreateTransaction transaction, BindingException bindingException) {

        if (transaction.getAmount() == null)
            bindingException.addMessageCode(MessageCode.AMOUNT_REQUIRED);

        if (transaction.getTransactionDate() == null)
            bindingException.addMessageCode(MessageCode.TRANSACTION_DATE_REQUIRED);

        if (transaction.getTransactionType() == null)
            bindingException.addMessageCode(MessageCode.TRANSACTION_TYPE_REQUIRED);

        if (transaction.getCategoryId() == null)
            bindingException.addMessageCode(MessageCode.TRANSACTION_CATEGORY_REQUIRED);

        if (transaction.getUserId() == null)
            bindingException.addMessageCode(MessageCode.TRANSACTION_USER_REQUIRED);

    }

    private void categoryUserMatching(TransactionModel.CreateTransaction transaction, BindingException bindingException) {

        if (transaction.getCategoryId() == null || transaction.getUserId() == null) {
            return;
        }

        Long categoryUserId = getCategoryById(transaction.getCategoryId()).getUserId();
        validateUserExist(transaction.getUserId());

        if (!transaction.getUserId().equals(categoryUserId)) {
            bindingException.addMessageCode(MessageCode.CATEGORY_USER_MISMATCH);
        }

    }

    private void validateTypeMatching(TransactionModel.CreateTransaction transaction, BindingException bindingException) {

        if (transaction.getCategoryId() == null
                || transaction.getTransactionType() == null) {
            return;
        }

        CategoryType categoryType = getCategoryById(transaction.getCategoryId()).getCategoryType();

        TransactionType transactionType = transaction.getTransactionType();


        boolean typeAllowed =
                categoryType == CategoryType.BOTH
                        || (categoryType == CategoryType.INCOME
                        && transactionType == TransactionType.INCOME)
                        || (categoryType == CategoryType.EXPENSE
                        && transactionType == TransactionType.EXPENSE);

        if (!typeAllowed) {
            bindingException.addMessageCode(
                    MessageCode.TRANSACTION_TYPE_NOT_ALLOWED
            );
        }

    }

    private CategoryEntity getCategoryById(Long id) {
        return categoryRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.CATEGORY_NOT_FOUND)
        );
    }

    private void validateUserExist(Long id) {
        userRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.USER_NOT_FOUND)
        );
    }

    private void validateAmount(TransactionModel.CreateTransaction transaction, BindingException bindingException) {
        if (transaction.getAmount() != null && transaction.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            bindingException.addMessageCode(MessageCode.AMOUNT_NOT_VALID);
        }
    }

}
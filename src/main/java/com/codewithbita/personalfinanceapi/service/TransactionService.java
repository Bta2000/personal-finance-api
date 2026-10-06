package com.codewithbita.personalfinanceapi.service;

import com.codewithbita.personalfinanceapi.entity.TransactionEntity;
import com.codewithbita.personalfinanceapi.enums.MessageCode;
import com.codewithbita.personalfinanceapi.exception.UserNotFoundException;
import com.codewithbita.personalfinanceapi.mapper.TransactionMapper;
import com.codewithbita.personalfinanceapi.model.TransactionModel;
import com.codewithbita.personalfinanceapi.repository.TransactionRepository;
import com.codewithbita.personalfinanceapi.validator.TransactionValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final TransactionValidator transactionValidator;

    @Transactional(rollbackFor = Exception.class)
    public TransactionModel.ResponseTransaction createTransaction(TransactionModel.CreateTransaction transactionModel) {
        transactionValidator.validateCreateTransaction(transactionModel);
        TransactionEntity entity = transactionMapper.createTransactionToEntity(transactionModel);
        entity = transactionRepository.save(entity);
        return transactionMapper.entityToResponseTransaction(entity);
    }

    @Transactional(readOnly = true)
    public TransactionModel.ResponseTransaction getTransaction(Long id) {
        TransactionEntity entity = transactionRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.TRANSACTION_NOT_FOUND)
        );
        return transactionMapper.entityToResponseTransaction(entity);
    }

    @Transactional(rollbackFor = Exception.class)
    public void deleteTransaction(Long id) {
        TransactionEntity entity = transactionRepository.findById(id).orElseThrow(
                () -> new UserNotFoundException(MessageCode.TRANSACTION_NOT_FOUND)
        );
        transactionRepository.delete(entity);
    }

}
package com.codewithbita.personalfinanceapi.mapper;

import com.codewithbita.personalfinanceapi.entity.TransactionEntity;
import com.codewithbita.personalfinanceapi.model.TransactionModel;
import org.mapstruct.Mapper;
import org.mapstruct.NullValueMappingStrategy;

@Mapper(
        componentModel = "spring",
        nullValueMappingStrategy = NullValueMappingStrategy.RETURN_NULL
)
public interface TransactionMapper {

    TransactionModel.ResponseTransaction entityToResponseTransaction(TransactionEntity transactionEntity);

    TransactionEntity createTransactionToEntity(TransactionModel.CreateTransaction transactionModel);

}

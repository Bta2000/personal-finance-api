package com.codewithbita.personalfinanceapi.repository;

import com.codewithbita.personalfinanceapi.entity.TransactionEntity;
import com.codewithbita.personalfinanceapi.enums.TransactionType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {

    @Query("""
            SELECT COALESCE(SUM(te.amount), 0)
            FROM TransactionEntity te
            WHERE te.userId = :userId\s
               AND (:categoryId IS NULL OR te.categoryId = :categoryId)
              AND te.transactionDate >= :startDate
              AND te.transactionDate < :endDate
              AND te.transactionType = :transactionType
           \s""")
    BigDecimal calculateAllAmountInDateRangeByUserIdAndCategoryId(
            @Param("userId") Long userId,
            @Param("categoryId") Long categoryId,
            @Param("startDate") LocalDate startDate,
            @Param("endDate") LocalDate endDate,
            @Param("transactionType") TransactionType transactionType
    );

    @Query(value =
            "select COALESCE(SUM(te.amount), 0)" +
                    " from TransactionEntity te" +
                    " where te.userId = :userId" +
                    " and  te.transactionDate >= :startDate " +
                    " and te.transactionDate < :endDate " +
                    " and te.transactionType = :transactionType")
    BigDecimal calculateAllAmountInDateRangeByUserIdForAllCategory(
                                                     @Param("userId") Long userId,
                                                     @Param("startDate") LocalDate startDate,
                                                     @Param("endDate") LocalDate endDate,
                                                     @Param("transactionType") TransactionType transactionType);
}
package com.codewithbita.personalfinanceapi.repository;

import com.codewithbita.personalfinanceapi.entity.TransactionEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<TransactionEntity, Long> {
}
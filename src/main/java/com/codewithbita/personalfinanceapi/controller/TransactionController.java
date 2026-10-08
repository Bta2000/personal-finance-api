package com.codewithbita.personalfinanceapi.controller;

import com.codewithbita.personalfinanceapi.model.TransactionModel;
import com.codewithbita.personalfinanceapi.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping("/create-transaction")
    public ResponseEntity<?> createTransaction(@Valid @RequestBody TransactionModel.CreateTransaction transaction) {
        TransactionModel.ResponseTransaction response = transactionService.createTransaction(transaction);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get-transaction/{id}")
    public ResponseEntity<?> getTransactionById(@PathVariable Long id) {
        TransactionModel.ResponseTransaction transaction = transactionService.getTransaction(id);
        return ResponseEntity.ok(transaction);
    }

    @PostMapping("/delete-transaction/{id}")
    public ResponseEntity<?> deleteTransaction(@PathVariable Long id) {
        transactionService.deleteTransaction(id);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/get-monthly-summary")
    public ResponseEntity<?> getMonthlySummary(@Valid @RequestBody TransactionModel.MonthlySummaryModel model) {
        return ResponseEntity.ok(transactionService.getMonthlySummary(model));
    }
}
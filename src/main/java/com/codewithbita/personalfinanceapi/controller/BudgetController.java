package com.codewithbita.personalfinanceapi.controller;

import com.codewithbita.personalfinanceapi.model.BudgetModel;
import com.codewithbita.personalfinanceapi.service.BudgetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequiredArgsConstructor
public class BudgetController {

    private final BudgetService budgetService;

    @PostMapping("/create-budget")
    public ResponseEntity<?> createBudget(@Valid @RequestBody BudgetModel.CreateBudget budget) {
        BudgetModel.ResponseBudget model = budgetService.createBudget(budget);
        return ResponseEntity.ok(model);
    }

    @GetMapping("/get-budget/{id}")
    public ResponseEntity<?> getBudgetById(@PathVariable Long id) {
        BudgetModel.ResponseBudget model = budgetService.getBudgetById(id);
        return ResponseEntity.ok(model);
    }

    @PostMapping("/delete-budget/{id}")
    public ResponseEntity<?> deleteBudget(@PathVariable Long id) {
        budgetService.deleteBudget(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/Represent-remain-percent-budget/{budgetId}")
    public ResponseEntity<?> findRemindAndPercentAmount(@PathVariable Long budgetId) {
        BudgetModel.ResponseRemindAndPercentAmount result = budgetService.findRemindAndPercentAmount(budgetId);
        return ResponseEntity.ok(result);
    }
}
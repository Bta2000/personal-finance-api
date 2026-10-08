package com.codewithbita.personalfinanceapi.repository;

import com.codewithbita.personalfinanceapi.model.viewModel.MonthlySummaryViewModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MonthlySummaryRepository extends JpaRepository<MonthlySummaryViewModel, Long> {

    List<MonthlySummaryViewModel> findMonthlySummary(Long userId, Integer year, Integer month);
}
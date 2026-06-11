package com.example.manufacturingbilling;

import com.example.manufacturingbilling.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;

@RestController
@RequestMapping("/api/summary")
@RequiredArgsConstructor
public class SummaryController {

    private final BillRepository billRepo;
    private final IncomeRepository incomeRepo;
    private final ExpenseRepository expenseRepo;

    @GetMapping("/today")
    public Map<String, BigDecimal> today() {
        return buildSummary(LocalDate.now());
    }

    @GetMapping
    public Map<String, BigDecimal> byDate(
        @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return buildSummary(date);
    }

    private Map<String, BigDecimal> buildSummary(LocalDate date) {
        BigDecimal totalSales = billRepo.findByDate(date).stream()
            .map(b -> b.getTotalAmount())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalIncome = incomeRepo.findByDate(date).stream()
            .map(i -> i.getAmount())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalExpenses = expenseRepo.findByDate(date).stream()
            .map(e -> e.getAmount())
            .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal netProfit = totalIncome.subtract(totalExpenses);

        return Map.of(
            "totalSales", totalSales,
            "totalIncome", totalIncome,
            "totalExpenses", totalExpenses,
            "netProfit", netProfit
        );
    }
}

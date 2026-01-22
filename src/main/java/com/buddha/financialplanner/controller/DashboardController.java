package com.buddha.financialplanner.controller;

import com.buddha.financialplanner.dto.MonthlyRecord;
import com.buddha.financialplanner.repository.ExpenseRepository;
import com.buddha.financialplanner.repository.IncomeRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "*")
public class DashboardController 
{
	
	private final IncomeRepository incomeRepo;
    private final ExpenseRepository expenseRepo;

    public DashboardController(IncomeRepository incomeRepo, ExpenseRepository expenseRepo) {
        this.incomeRepo = incomeRepo;
        this.expenseRepo = expenseRepo;
    }

    @GetMapping
    public Map<String, Double> getDashboard() {
        double totalIncome = incomeRepo.findAll()
                .stream().mapToDouble(i -> i.getAmount()).sum();

        double totalExpense = expenseRepo.findAll()
                .stream().mapToDouble(e -> e.getAmount()).sum();

        double balance = totalIncome - totalExpense;

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", totalIncome);
        result.put("totalExpense", totalExpense);
        result.put("balance", balance);

        return result;
    }
    
    @GetMapping("/monthly")
    public Map<String, Double> getMonthlyDashboard(
            @RequestParam int year,
            @RequestParam int month) {

        double totalIncome = incomeRepo.findAll().stream()
                .filter(i -> i.getIncomeDate() != null &&
                        i.getIncomeDate().getYear() == year &&
                        i.getIncomeDate().getMonthValue() == month)
                .mapToDouble(i -> i.getAmount())
                .sum();

        double totalExpense = expenseRepo.findAll().stream()
                .filter(e -> e.getExpenseDate() != null &&
                        e.getExpenseDate().getYear() == year &&
                        e.getExpenseDate().getMonthValue() == month)
                .mapToDouble(e -> e.getAmount())
                .sum();

        double balance = totalIncome - totalExpense;

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", totalIncome);
        result.put("totalExpense", totalExpense);
        result.put("balance", balance);

        return result;
    }


    @GetMapping("/chart")
    public Map<String, Double> getYearlyChart(@RequestParam int year) {

        double totalIncome = incomeRepo.findAll().stream()
                .filter(i -> i.getIncomeDate() != null &&
                             i.getIncomeDate().getYear() == year)
                .mapToDouble(i -> i.getAmount())
                .sum();

        double totalExpense = expenseRepo.findAll().stream()
                .filter(e -> e.getExpenseDate() != null &&
                             e.getExpenseDate().getYear() == year)
                .mapToDouble(e -> e.getAmount())
                .sum();

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", totalIncome);
        result.put("totalExpense", totalExpense);

        return result;
    }


    @GetMapping("/monthly-records")
    public List<MonthlyRecord> getMonthlyRecords(
            @RequestParam int year,
            @RequestParam int month,
            @RequestParam Long userId) {

        LocalDate start = LocalDate.of(year, month, 1);
        LocalDate end = start.withDayOfMonth(start.lengthOfMonth());

        List<MonthlyRecord> records = new ArrayList<>();

        // incomes
        incomeRepo.findByUserIdAndIncomeDateBetween(userId, start, end)
                .forEach(i -> records.add(
                    new MonthlyRecord(
                            i.getIncomeDate(),
                            "INCOME",
                            i.getSource(),
                            i.getAmount()
                    )
                ));

        // expenses
        expenseRepo.findByUserIdAndExpenseDateBetween(userId, start, end)
                .forEach(e -> records.add(
                    new MonthlyRecord(
                            e.getExpenseDate(),
                            "EXPENSE",
                            e.getCategory(),
                            -e.getAmount()   // negative
                    )
                ));

        // sort by date
        records.sort(Comparator.comparing(MonthlyRecord::getDate));

        return records;
    }


}



package com.buddha.financialplanner.controller;

import com.buddha.financialplanner.model.Expense;
import com.buddha.financialplanner.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/expenses")
@CrossOrigin(origins = "*")
public class ExpenseController 
{
	
	 @Autowired
	    private ExpenseRepository expenseRepository;

	    // Add new expense
	    @PostMapping
	    public Expense addExpense(@RequestBody Expense expense) {
	        return expenseRepository.save(expense);
	    }

	    // Get all expenses
	    @GetMapping
	    public List<Expense> getAllExpenses() {
	        return expenseRepository.findAll();
	    }

	    // Get expenses by user
	    @GetMapping("/user/{userId}")
	    public List<Expense> getByUser(@PathVariable Long userId) {
	        return expenseRepository.findByUserId(userId);
	    }

}

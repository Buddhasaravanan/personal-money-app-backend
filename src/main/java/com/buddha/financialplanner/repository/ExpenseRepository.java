package com.buddha.financialplanner.repository;

import com.buddha.financialplanner.model.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUserId(Long userId);
    
    List<Expense> findByUserIdAndExpenseDateBetween(
    	    Long userId, LocalDate start, LocalDate end
    	);

    
    @Query("SELECT COALESCE(SUM(e.amount), 0) FROM Expense e")
    Double getTotalExpense();

    
}
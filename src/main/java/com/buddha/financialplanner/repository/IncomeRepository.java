package com.buddha.financialplanner.repository;

import com.buddha.financialplanner.model.Income;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface IncomeRepository extends JpaRepository<Income, Long> 
{
	
	List<Income> findByUserIdAndIncomeDateBetween(
		    Long userId, LocalDate start, LocalDate end
		);

	
	@Query("SELECT COALESCE(SUM(i.amount), 0) FROM Income i")
	Double getTotalIncome();

}

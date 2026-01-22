package com.buddha.financialplanner.controller;

import com.buddha.financialplanner.model.Income;
import com.buddha.financialplanner.repository.IncomeRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/income")
@CrossOrigin(origins = "*")
public class IncomeController 
{
	
	private final IncomeRepository repo;

    public IncomeController(IncomeRepository repo) {
        this.repo = repo;
    }

    @PostMapping
    public Income addIncome(@RequestBody Income income) {
        return repo.save(income);
    }

    @GetMapping
    public List<Income> getAllIncome() {
        return repo.findAll();
    }

}

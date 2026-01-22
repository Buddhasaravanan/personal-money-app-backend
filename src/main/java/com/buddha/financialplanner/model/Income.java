package com.buddha.financialplanner.model;

import java.time.LocalDate;
import java.time.LocalDate;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Income {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String source;
    private Double amount;

    private LocalDate incomeDate;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
}




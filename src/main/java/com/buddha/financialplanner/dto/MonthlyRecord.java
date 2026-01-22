package com.buddha.financialplanner.dto;

import java.time.LocalDate;

public class MonthlyRecord {

    private LocalDate date;
    private String type;   // INCOME or EXPENSE
    private String source;
    private Double amount;

    public MonthlyRecord(LocalDate date, String type, String source, Double amount) {
        this.date = date;
        this.type = type;
        this.source = source;
        this.amount = amount;
    }

    public LocalDate getDate() { return date; }
    public String getType() { return type; }
    public String getSource() { return source; }
    public Double getAmount() { return amount; }
}

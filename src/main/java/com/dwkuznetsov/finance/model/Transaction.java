package com.dwkuznetsov.finance.model;



import java.time.LocalDateTime;

public class Transaction {
    private Long id;
    private Double amount;
    private Category category;
    private LocalDateTime date;
    private TransactionType type; // ENUM: INCOME или EXPENSE

    // Конструкторы, геттеры, сеттеры
    // equals(), hashCode(), toString()
}

package com.dwkuznetsov.finance.model;


import java.time.LocalDateTime;
import java.util.Objects;


public class Transaction {
    private Long id;
    private Double amount;
    private String description;
    private Category category;
    private TransactionType type; // ENUM: INCOME или EXPENSE
    private LocalDateTime date;

    public LocalDateTime getDate() {
        return date;
    }

    public void setDate(LocalDateTime date) {
        this.date = date;
    }

    public Transaction(Double amount, String description, Category category, TransactionType type) {
        this.amount = amount;
        this.description = description;
        this.category = category;
        this.type = type;
        this.date = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Transaction that = (Transaction) o;
        return Objects.equals(id, that.id) && Objects.equals(amount, that.amount) && Objects.equals(description, that.description) && Objects.equals(category, that.category) && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, amount, description, category, type);
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", amount=" + amount +
                ", description='" + description + '\'' +
                ", category=" + category +
                ", type=" + type +
                '}';
    }
}
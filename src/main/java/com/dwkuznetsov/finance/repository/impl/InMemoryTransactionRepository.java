package com.dwkuznetsov.finance.repository.impl;

import com.dwkuznetsov.finance.model.Category;
import com.dwkuznetsov.finance.model.Transaction;
import com.dwkuznetsov.finance.model.TransactionType;
import com.dwkuznetsov.finance.repository.TransactionRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public class InMemoryTransactionRepository implements TransactionRepository {


    @Override
    public Transaction save(Transaction transaction) {
        return null;
    }

    @Override
    public Optional<Transaction> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public List<Transaction> findAll() {
        return List.of();
    }

    @Override
    public boolean deleteById(Long id) {
        return false;
    }

    @Override
    public Transaction update(Transaction transaction) {
        return null;
    }

    @Override
    public List<Transaction> findByType(TransactionType type) {
        return List.of();
    }

    @Override
    public List<Transaction> findByCategory(Category category) {
        return List.of();
    }

    @Override
    public List<Transaction> findByCategoryId(Long categotyId) {
        return List.of();
    }

    @Override
    public List<Transaction> findByDateBeetween(LocalDateTime startDate, LocalDateTime endDate) {
        return List.of();
    }

    @Override
    public List<Transaction> findByDate(LocalDate date) {
        return List.of();
    }

    @Override
    public List<Transaction> findByDescriptionContaining(String keyword) {
        return List.of();
    }

    @Override
    public List<Transaction> findByAmountGreaterThan(BigDecimal amount) {
        return List.of();
    }

    @Override
    public List<Transaction> findByAmountLessThan(BigDecimal amount) {
        return List.of();
    }

    @Override
    public List<Transaction> findByAmountBetween(BigDecimal minAmount, BigDecimal maxAmount) {
        return List.of();
    }
}

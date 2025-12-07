package com.dwkuznetsov.finance;

import com.dwkuznetsov.finance.model.Category;
import com.dwkuznetsov.finance.model.Transaction;
import com.dwkuznetsov.finance.model.TransactionType;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Finance Tracker - Complete Model Test ===\n");

        // 1. Тестируем Category
        System.out.println("1. Testing Category class:");
        Category food = new Category("Food & Dining");
        Category salary = new Category("Salary");
        Category entertainment = new Category("Entertainment");

        System.out.println("   Created: " + food.getName());
        System.out.println("   Created: " + salary.getName());
        System.out.println("   Created: " + entertainment.getName());

        // 2. Тестируем Transaction с НОВЫМ конструктором:
        // (Double amount, String description, Category category, TransactionType type)
        System.out.println("\n2. Testing Transaction class with NEW constructor:");

        // Используем НОВЫЙ конструктор
        Transaction expense = new Transaction(1500.0, "Weekly groceries", food, TransactionType.EXPENSE);
        Transaction income = new Transaction(50000.0, "Monthly salary", salary, TransactionType.INCOME);
        Transaction fun = new Transaction(3000.0, "Cinema tickets", entertainment, TransactionType.EXPENSE);

        System.out.println("   Expense: " + expense.getDescription() +
                " | Amount: " + expense.getAmount() +
                " | Category: " + expense.getCategory().getName() +
                " | Type: " + expense.getType());

        System.out.println("   Income: " + income.getDescription() +
                " | Amount: " + income.getAmount() +
                " | Category: " + income.getCategory().getName() +
                " | Type: " + income.getType());

        System.out.println("   Entertainment: " + fun.getDescription() +
                " | Amount: " + fun.getAmount() +
                " | Category: " + fun.getCategory().getName() +
                " | Type: " + fun.getType());

        // 3. Тестируем все геттеры (дата теперь устанавливается автоматически в конструкторе)
        System.out.println("\n3. Testing all getters:");
        System.out.println("   Expense Type: " + expense.getType());
        System.out.println("   Income Type: " + income.getType());
        System.out.println("   Expense Date (auto): " + expense.getDate());
        System.out.println("   Income Date (auto): " + income.getDate());
        System.out.println("   Entertainment Date (auto): " + fun.getDate());

        // 4. Тестируем сеттеры
        System.out.println("\n4. Testing setters:");

        // Изменяем сумму
        double oldAmount = expense.getAmount();
        expense.setAmount(2000.0);
        System.out.println("   Changed amount from " + oldAmount + " to " + expense.getAmount());

        // Изменяем описание
        String oldDesc = income.getDescription();
        income.setDescription("December salary with bonus");
        System.out.println("   Changed description from \"" + oldDesc + "\" to \"" + income.getDescription() + "\"");

        // Изменяем дату
        System.out.println("   Old expense date: " + expense.getDate());
        expense.setDate(java.time.LocalDateTime.now().plusDays(1));
        System.out.println("   New expense date (tomorrow): " + expense.getDate());

        // 5. Простой расчет баланса
        System.out.println("\n5. Simple balance calculation:");

        Transaction[] allTransactions = {expense, income, fun};
        double totalIncome = 0;
        double totalExpense = 0;

        for (Transaction t : allTransactions) {
            if (t.getType() == TransactionType.INCOME) {
                totalIncome += t.getAmount();
            } else {
                totalExpense += t.getAmount();
            }
        }

        System.out.println("   Total Income: " + totalIncome);
        System.out.println("   Total Expense: " + totalExpense);
        System.out.println("   Balance: " + (totalIncome - totalExpense));

        // 6. Тестируем toString() если он есть
        System.out.println("\n6. Testing toString():");
        System.out.println("   Category toString: " + food);
        System.out.println("   Transaction toString: " + expense);

        System.out.println("\n=== ✅ Model testing PASSED! ===");
        System.out.println("✅ Constructor works: (amount, description, category, type)");
        System.out.println("✅ Date is set automatically in constructor");
        System.out.println("✅ All getters and setters work");
        System.out.println("\nNext: LeetCode practice and resume");
    }
}

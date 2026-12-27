package com.expensetracker.repository;

import com.expensetracker.entity.Expense;

import java.time.LocalDate;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByCategoryIgnoreCase(String category);
    List<Expense> findByExpenseDateBetween(LocalDate from, LocalDate to);
}

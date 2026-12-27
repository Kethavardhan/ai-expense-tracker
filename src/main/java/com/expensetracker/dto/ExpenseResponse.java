package com.expensetracker.dto;

import com.expensetracker.entity.Expense;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseResponse(Long id, String title, String description,
                              BigDecimal amount, String category, String paymentMode,
                              LocalDate expenseDate, String merchantName, String location,
                              LocalDate createdAt) {

    public static ExpenseResponse from(Expense e) {
        return new ExpenseResponse(e.getId(), e.getTitle(), e.getDescription(),
                e.getAmount(), e.getCategory(), e.getPaymentMode(),
                e.getExpenseDate(), e.getMerchantName(), e.getLocation(),
                e.getCreatedAt());
    }
}
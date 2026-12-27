package com.expensetracker.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseRequest(
        @NotBlank String title,
        String description,
        @NotNull @Positive BigDecimal amount,
        @NotBlank String category,
        String paymentMode,
        @NotNull LocalDate expenseDate,
        String merchantName,
        String location) {
}
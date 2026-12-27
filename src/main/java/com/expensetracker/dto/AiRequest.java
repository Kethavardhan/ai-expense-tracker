package com.expensetracker.dto;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;

public record AiRequest(
        @NotBlank @Size(max = 500) String chatData,
        LocalDate from,
        LocalDate to) {

    @AssertTrue(message = "'from' must not be after 'to'")
    public boolean isValidRange() {
        return from == null || to == null || !from.isAfter(to);
    }
}
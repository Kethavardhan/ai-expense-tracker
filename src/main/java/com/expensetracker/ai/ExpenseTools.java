package com.expensetracker.ai;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.dto.ExpenseResponse;
import com.expensetracker.service.ExpenseService;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

@Component
public class ExpenseTools {

    private final ExpenseService service;

    public ExpenseTools(ExpenseService service) {
        this.service = service;
    }

    @Tool(description = "Add a new expense")
    public ExpenseResponse addExpense(String title, BigDecimal amount,
            @ToolParam(description = "Food, Travel, Shopping, Entertainment, Healthcare or Other") String category,
            @ToolParam(description = "yyyy-MM-dd") String expenseDate) {
        if (title == null || title.isBlank() || category == null || category.isBlank()
                || amount == null || amount.signum() <= 0) {
            throw new IllegalArgumentException("Title, category and a positive amount are required");
        }
        return service.createExpense(new ExpenseRequest(title, null, amount, category,
                null, LocalDate.parse(expenseDate), null, null));
    }

    @Tool(description = "Get total and category-wise spending between two dates, inclusive")
    public ExpenseSummary getSpendingSummary(
            @ToolParam(description = "yyyy-MM-dd") String from,
            @ToolParam(description = "yyyy-MM-dd") String to) {
        return ExpenseSummary.of(service.getBetween(LocalDate.parse(from), LocalDate.parse(to)));
    }
}
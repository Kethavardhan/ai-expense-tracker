package com.expensetracker.ai;

import com.expensetracker.entity.Expense;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public record ExpenseSummary(BigDecimal total, Map<String, BigDecimal> byCategory, int count) {

    public static ExpenseSummary of(List<Expense> expenses) {
        BigDecimal total = BigDecimal.ZERO;
        Map<String, BigDecimal> byCategory = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
        for (Expense e : expenses) {
            total = total.add(e.getAmount());
            byCategory.merge(e.getCategory(), e.getAmount(), BigDecimal::add);
        }
        return new ExpenseSummary(total, byCategory, expenses.size());
    }
}
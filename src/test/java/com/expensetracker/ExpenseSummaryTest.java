package com.expensetracker;

import static org.assertj.core.api.Assertions.assertThat;

import com.expensetracker.ai.ExpenseSummary;
import com.expensetracker.entity.Expense;
import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;

class ExpenseSummaryTest {

    @Test
    void addsTotalsAndIgnoresCategoryCase() {
        ExpenseSummary s = ExpenseSummary.of(List.of(
                expense("Food", "500"), expense("food", "300")));

        assertThat(s.total()).isEqualByComparingTo("800");
        assertThat(s.byCategory()).hasSize(1);
        assertThat(s.count()).isEqualTo(2);
    }

    private Expense expense(String category, String amount) {
        Expense e = new Expense();
        e.setCategory(category);
        e.setAmount(new BigDecimal(amount));
        return e;
    }
}
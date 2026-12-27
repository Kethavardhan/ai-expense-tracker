package com.expensetracker.service;

import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.dto.ExpenseResponse;
import com.expensetracker.entity.Expense;
import com.expensetracker.exception.ResourceNotFoundException;
import com.expensetracker.repository.ExpenseRepository;
import java.time.LocalDate;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ExpenseService {

    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public ExpenseResponse createExpense(ExpenseRequest request) {
        return save(new Expense(), request);
    }

    public List<ExpenseResponse> getAllExpenses() {
        return repository.findAll().stream().map(ExpenseResponse::from).toList();
    }

    public ExpenseResponse getExpenseById(Long id) {
        return ExpenseResponse.from(find(id));
    }

    public List<ExpenseResponse> getByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category).stream()
                .map(ExpenseResponse::from).toList();
    }

    public List<Expense> getBetween(LocalDate from, LocalDate to) {
        return repository.findByExpenseDateBetween(
                from != null ? from : LocalDate.of(1900, 1, 1),
                to != null ? to : LocalDate.of(9999, 12, 31));
    }

    public ExpenseResponse updateExpense(Long id, ExpenseRequest request) {
        return save(find(id), request);
    }

    public void deleteExpense(Long id) {
        repository.delete(find(id));
    }

    private Expense find(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException("Expense not found: " + id));
    }

    private ExpenseResponse save(Expense e, ExpenseRequest r) {
        e.setTitle(r.title());
        e.setDescription(r.description());
        e.setAmount(r.amount());
        e.setCategory(r.category());
        e.setPaymentMode(r.paymentMode());
        e.setExpenseDate(r.expenseDate());
        e.setMerchantName(r.merchantName());
        e.setLocation(r.location());
        return ExpenseResponse.from(repository.save(e));
    }
}
package com.expensetracker.controller;

import com.expensetracker.ai.AiService;
import com.expensetracker.dto.AiRequest;
import com.expensetracker.dto.ExpenseRequest;
import com.expensetracker.dto.ExpenseResponse;
import com.expensetracker.service.ExpenseService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    private final ExpenseService service;
    private final AiService aiService;

    public ExpenseController(ExpenseService service, AiService aiService) {
        this.service = service;
        this.aiService = aiService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Welcome to Expense Tracker";
    }

    @PostMapping("/create")
    public ExpenseResponse create(@Valid @RequestBody ExpenseRequest request) {
        return service.createExpense(request);
    }

    @GetMapping("/getExpenses")
    public List<ExpenseResponse> getAll() {
        return service.getAllExpenses();
    }

    @GetMapping("/getExpense/{id}")
    public ExpenseResponse get(@PathVariable Long id) {
        return service.getExpenseById(id);
    }

    @GetMapping("/getExpense/cat/{category}")
    public List<ExpenseResponse> getByCategory(@PathVariable String category) {
        return service.getByCategory(category);
    }

    @PutMapping("/update/{id}")
    public ExpenseResponse update(@PathVariable Long id,
                                  @Valid @RequestBody ExpenseRequest request) {
        return service.updateExpense(id, request);
    }

    @DeleteMapping("/del/{id}")
    public String delete(@PathVariable Long id) {
        service.deleteExpense(id);
        return "Expense deleted successfully";
    }

    @GetMapping("/ai/analyze")
    public String analyze() {
        return aiService.analyzeExpenses("Where am I spending more money?", null, null);
    }

    @PostMapping("/ai/ask")
    public String ask(@Valid @RequestBody AiRequest request) {
        return aiService.analyzeExpenses(request.chatData(), request.from(), request.to());
    }

    @PostMapping("/ai/chat")
    public String chat(@Valid @RequestBody AiRequest request) {
        return aiService.chat(request.chatData());
    }
}
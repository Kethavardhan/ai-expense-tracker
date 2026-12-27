package com.expensetracker;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.expensetracker.ai.AiService;
import com.expensetracker.controller.ExpenseController;
import com.expensetracker.service.ExpenseService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ExpenseController.class)
class ExpenseControllerTest {

    @Autowired MockMvc mvc;
    @MockitoBean ExpenseService service;
    @MockitoBean
    AiService aiService;

    @Test
    void returnsAiAnalysis() throws Exception {
        when(aiService.analyzeExpenses("Where am I spending more money?", null, null))
                .thenReturn("Shopping");

        mvc.perform(get("/expense/ai/analyze"))
                .andExpect(status().isOk())
                .andExpect(content().string("Shopping"));
    }

    @Test
    void rejectsInvalidExpense() throws Exception {
        mvc.perform(post("/expense/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"amount\": -5}"))
                .andExpect(status().isBadRequest());
    }
}
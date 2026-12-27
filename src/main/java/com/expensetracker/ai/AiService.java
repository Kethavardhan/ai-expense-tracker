package com.expensetracker.ai;

import com.expensetracker.exception.AIUnavailableException;
import com.expensetracker.service.ExpenseService;
import java.time.LocalDate;
import java.util.function.Supplier;

import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AiService {

    private final ChatClient chatClient;
    private final ExpenseService expenseService;
    private final ExpenseTools tools;

    public AiService(ChatClient.Builder builder, ExpenseService expenseService,
                            ExpenseTools tools) {
        this.chatClient = builder.build();
        this.expenseService = expenseService;
        this.tools = tools;
    }

    public String analyzeExpenses(String question, LocalDate from, LocalDate to) {
        ExpenseSummary s = ExpenseSummary.of(expenseService.getBetween(from, to));
        if (s.count() == 0) {
            return "No expenses found for this period.";
        }
        String data = "Total: %s, Transactions: %d, By category: %s"
                .formatted(s.total(), s.count(), s.byCategory());

        String systemMessage = """
                        You are a personal finance assistant. Amounts are in INR.
                        Answer using only the expense summary, and don't invent figures.
                        Where relevant, name the highest spending category and give up to 3 saving tips.
                        Use simple language, under 150 words. Tips are not financial advice.
                        """;

        String userMessage = "Expense summary:\n%s\n\nQuestion: %s".formatted(data, question);

        return call(() -> chatClient.prompt()
                .system(systemMessage)
                .user(userMessage)
                .call()
                .content());
    }

    public String chat(String message) {
        String system = """
                You are an expense assistant. Amounts are in INR. Today is %s.
                Use the tools to add expenses or look up spending. Never invent data.
                Add an expense only when the user clearly asks or says they spent money.
                If the amount is missing, ask for it. Default the date to today.
                """.formatted(LocalDate.now());

        return call(() -> chatClient.prompt()
                .system(system)
                .user(message)
                .tools(tools)
                .call()
                .content());
    }

    private String call(Supplier<String> request) {
        try {
            return request.get();
        } catch (RuntimeException e) {
            throw new AIUnavailableException(e);
        }
    }
}
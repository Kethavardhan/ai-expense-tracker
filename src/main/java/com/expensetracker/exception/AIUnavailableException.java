package com.expensetracker.exception;

public class AIUnavailableException extends RuntimeException {
    public AIUnavailableException(Throwable cause) {
        super("AI service is unavailable. Check that Ollama is running and the model is downloaded.", cause);
    }
}
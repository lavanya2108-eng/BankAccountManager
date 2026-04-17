package com.bank.app;

/**
 * Custom exception thrown when a withdrawal exceeds the available balance.
 */
public class InsufficientFundsException extends Exception {
    /**
     * Constructs a new InsufficientFundsException with a detail message.
     * @param message the detail message
     */
    public InsufficientFundsException(String message) {
        super(message);
    }
}

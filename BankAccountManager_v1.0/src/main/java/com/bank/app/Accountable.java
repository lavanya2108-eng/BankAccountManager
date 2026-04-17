package com.bank.app;

/**
 * Interface defining core banking operations.
 * Provides a contract for all account types.
 */
public interface Accountable {
    /**
     * Deposits money into the account.
     * @param amount the amount to deposit
     * @throws IllegalArgumentException if amount is invalid
     */
    void deposit(double amount);

    /**
     * Withdraws money from the account.
     * @param amount the amount to withdraw
     * @throws IllegalArgumentException if amount is invalid
     * @throws InsufficientFundsException if balance is too low
     */
    void withdraw(double amount) throws InsufficientFundsException;

    /**
     * Returns the current balance.
     * @return the account balance
     */
    double getBalance();
}

package com.bank.app;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Abstract base class representing a bank account.
 * Implements the Accountable interface and provides core banking functionality.
 */
public abstract class Account implements Accountable {

    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<String> transactionHistory;

    /**
     * Constructs a new Account.
     * @param accountNumber the unique account number
     * @param holderName    the name of the account holder
     * @param initialBalance the opening balance
     */
    public Account(String accountNumber, String holderName, double initialBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (holderName == null || holderName.isBlank()) {
            throw new IllegalArgumentException("Holder name cannot be empty.");
        }
        if (initialBalance < 0) {
            throw new IllegalArgumentException("Initial balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialBalance;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add(String.format("Account opened with ₹%.2f", initialBalance));
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive.");
        }
        balance += amount;
        transactionHistory.add(String.format("Deposited ₹%.2f | Balance: ₹%.2f", amount, balance));
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be positive.");
        }
        if (amount > balance) {
            throw new InsufficientFundsException(
                    String.format("Insufficient funds. Available: ₹%.2f, Requested: ₹%.2f", balance, amount));
        }
        balance -= amount;
        transactionHistory.add(String.format("Withdrew ₹%.2f | Balance: ₹%.2f", amount, balance));
    }

    @Override
    public double getBalance() {
        return balance;
    }

    /** @return the account number */
    public String getAccountNumber() { return accountNumber; }

    /** @return the holder name */
    public String getHolderName() { return holderName; }

    /**
     * Returns an unmodifiable view of the transaction history.
     * @return list of transaction records
     */
    public List<String> getTransactionHistory() {
        return Collections.unmodifiableList(transactionHistory);
    }

    /**
     * Adds a raw entry to the transaction history (used by BankService for transfers).
     * @param entry the transaction description
     */
    protected void addTransaction(String entry) {
        transactionHistory.add(entry);
    }

    /**
     * Directly adjusts balance (package-private, used by BankService for transfers).
     * @param delta the amount to add (negative for debit)
     */
    void adjustBalance(double delta) {
        this.balance += delta;
    }

    /** @return account type label */
    public abstract String getAccountType();
}

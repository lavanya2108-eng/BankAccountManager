package com.bank.app;

import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Service class that manages all bank accounts.
 * Demonstrates composition — BankService HAS-A collection of Accounts.
 */
public class BankService {

    /** Aggregation: BankService contains multiple Account objects */
    private final Map<String, Account> accounts;
    private int accountCounter;

    /** Constructs a new BankService with an empty account registry. */
    public BankService() {
        accounts = new LinkedHashMap<>();
        accountCounter = 1000;
    }

    /**
     * Creates a new savings account.
     * @param holderName     the holder's name
     * @param initialBalance opening balance
     * @param interestRate   annual interest rate
     * @return the created Account
     */
    public Account createAccount(String holderName, double initialBalance, double interestRate) {
        String accNo = "ACC" + (++accountCounter);
        SavingsAccount account = new SavingsAccount(accNo, holderName, initialBalance, interestRate);
        accounts.put(accNo, account);
        return account;
    }

    /**
     * Retrieves an account by number.
     * @param accountNumber the account number
     * @return the Account
     * @throws IllegalArgumentException if not found
     */
    public Account getAccount(String accountNumber) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) {
            throw new IllegalArgumentException("Account not found: " + accountNumber);
        }
        return acc;
    }

    /**
     * Transfers money between two accounts.
     * @param fromAccNo source account number
     * @param toAccNo   destination account number
     * @param amount    amount to transfer
     * @throws InsufficientFundsException if source has insufficient funds
     */
    public void transfer(String fromAccNo, String toAccNo, double amount) throws InsufficientFundsException {
        if (amount <= 0) throw new IllegalArgumentException("Transfer amount must be positive.");
        if (fromAccNo.equals(toAccNo)) throw new IllegalArgumentException("Cannot transfer to the same account.");
        Account from = getAccount(fromAccNo);
        Account to = getAccount(toAccNo);
        from.withdraw(amount);
        to.deposit(amount);
        from.addTransaction(String.format("Transferred ₹%.2f to %s", amount, toAccNo));
        to.addTransaction(String.format("Received ₹%.2f from %s", amount, fromAccNo));
    }

    /**
     * Returns all registered accounts.
     * @return collection of accounts
     */
    public Collection<Account> getAllAccounts() {
        return accounts.values();
    }
}

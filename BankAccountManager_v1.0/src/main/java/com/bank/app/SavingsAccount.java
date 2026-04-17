package com.bank.app;

/**
 * Represents a savings bank account.
 * Inherits from Account and adds interest-rate metadata.
 */
public class SavingsAccount extends Account {

    private double interestRate;

    /**
     * Constructs a SavingsAccount.
     * @param accountNumber  unique account number
     * @param holderName     name of the holder
     * @param initialBalance opening balance
     * @param interestRate   annual interest rate (percentage)
     */
    public SavingsAccount(String accountNumber, String holderName, double initialBalance, double interestRate) {
        super(accountNumber, holderName, initialBalance);
        if (interestRate < 0) {
            throw new IllegalArgumentException("Interest rate cannot be negative.");
        }
        this.interestRate = interestRate;
    }

    /** @return the annual interest rate */
    public double getInterestRate() { return interestRate; }

    /** @param interestRate the new interest rate */
    public void setInterestRate(double interestRate) {
        if (interestRate < 0) throw new IllegalArgumentException("Interest rate cannot be negative.");
        this.interestRate = interestRate;
    }

    @Override
    public String getAccountType() { return "Savings"; }
}

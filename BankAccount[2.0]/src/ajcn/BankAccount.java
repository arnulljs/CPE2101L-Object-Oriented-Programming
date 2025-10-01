/*
============================================================================
FILE : BankAccount.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Class file; A CLI based bank account with savings and current account functionalities.
COPYRIGHT : November 23, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 23, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

public abstract class BankAccount {
    
    // Balance of the bank account
    protected double balance;

    /**
     * Constructor to initialize the bank account with an initial balance.
     * @param initialBalance the initial balance to set for the account
     */
    public BankAccount(double initialBalance) {
        balance = initialBalance;
    }

    /**
     * Abstract method to deposit money into the account.
     * The actual implementation will be provided in subclasses.
     * @param amount the amount to deposit into the account
     */
    public abstract void deposit(double amount);

    /**
     * Abstract method to withdraw money from the account.
     * The actual implementation will be provided in subclasses.
     * @param amount the amount to withdraw from the account
     */
    public abstract void withdraw(double amount);

    /**
     * Retrieves the current balance of the bank account.
     * @return double the current balance of the account
     */
    public double getBalance() {
        return balance;
    }
}
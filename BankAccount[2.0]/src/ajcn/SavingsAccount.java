/*
============================================================================
FILE : SavingsAccount.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Class file; A CLI based bank account with savings and current account functionalities.
COPYRIGHT : November 23, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 23, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

class SavingsAccount extends BankAccount {
	// Bonus rate applied to deposits in the savings account
    private static final double BONUS_RATE = 0.02;

    /**
     * Constructor to initialize the savings account with an initial balance.
     * @param initialBalance the initial balance to set for the account
     */
    public SavingsAccount(double initialBalance) {
        super(initialBalance);
    }

    /**
     * Deposits an amount into the savings account and applies a bonus interest rate.
     * The deposit amount is increased by a bonus based on the BONUS_RATE.
     * @param amount the amount to deposit into the savings account
     */
    @Override
    public void deposit(double amount) {
        balance += amount + (amount * BONUS_RATE);
        System.out.println("Savings Account\nYou added: PHP" + String.format("%.2f", amount) + " to your account. " +
                           "Interest bonus applied!\nNew balance: PHP" + String.format("%.2f", balance));
    }

    /**
     * Withdraws an amount from the savings account, checking for sufficient balance.
     * If the balance is enough, the withdrawal is processed; otherwise, an error message is displayed.
     * @param amount the amount to withdraw from the savings account
     */
    @Override
    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("\nSavings Account\nPHP" + String.format("%.2f", amount) + " has been withdrawn.\nRemaining balance: PHP" + String.format("%.2f", balance));
        } else {
            System.out.println("\nSavings Account\nInsufficient funds. You can't take out PHP" + String.format("%.2f", amount));
        }
    }
}
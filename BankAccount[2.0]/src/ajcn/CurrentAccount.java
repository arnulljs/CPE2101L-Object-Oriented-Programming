/*
============================================================================
FILE : CurrentAccount.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Class file; A CLI based bank account with savings and current account functionalities.
COPYRIGHT : November 23, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 23, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

class CurrentAccount extends BankAccount {
	// Maximum allowed overdraft limit for the current account
    private static final double ALLOWED_OVERDRAFT = 500;

    /**
     * Constructor to initialize the current account with an initial balance.
     * @param initialBalance the initial balance to set for the account
     */
    public CurrentAccount(double initialBalance) {
        super(initialBalance);
    }

    /**
     * Deposits an amount into the current account.
     * The deposit is directly added to the account's balance.
     * @param amount the amount to deposit into the current account
     */
    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("\nCurrent Account\nDeposit of: PHP" + String.format("%.2f", amount) + " was completed.\nUpdated balance: PHP" + String.format("%.2f", balance));
    }

    /**
     * Withdraws an amount from the current account, allowing the overdraft limit.
     * If the withdrawal exceeds the balance plus overdraft, it will be denied.
     * @param amount the amount to withdraw from the current account
     */
    @Override
    public void withdraw(double amount) {
        if (amount <= balance + ALLOWED_OVERDRAFT) {
            balance -= amount;
            System.out.println("\nCurrent Account\nPHP" + String.format("%.2f", amount) + " was withdrawn. " +
                               "\nYour current balance is PHP" + String.format("%.2f", balance));
        } else {
            System.out.println("\nCurrent Account\nTransaction denied. Your balance and overdraft limit are insufficient.");
        }
    }
}
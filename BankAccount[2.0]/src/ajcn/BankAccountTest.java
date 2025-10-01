/*
============================================================================
FILE : BankAccountTest.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION :  Demo Main file; A CLI based bank account with savings and current account functionalities.
COPYRIGHT : November 23, 2024
REVISION HISTORY
Date: 				By: 				Description:
November 23, 2024 	Arnold Najera 		Creation and Finalization
============================================================================
*/
package ajcn;

public class BankAccountTest {
	public static void main(String[] args) {       
        BankAccount savings = new SavingsAccount(500);
        System.out.println("\n--- Savings Account Test ---");
        savings.deposit(200); // Deposit with bonus interest
        savings.withdraw(100); // Withdrawal with sufficient funds
        savings.withdraw(700); // Withdrawal with insufficient funds

        // Current Account
        BankAccount current = new CurrentAccount(300);
        System.out.println("\n--- Current Account Test ---");
        current.deposit(150); // Regular deposit
        current.withdraw(400); // Withdrawal within overdraft limit
        current.withdraw(1000); // Withdrawal that exceeds overdraft limit
    }
}
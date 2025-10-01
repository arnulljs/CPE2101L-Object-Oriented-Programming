/*
============================================================================
FILE : ChangeDenominationTest.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Test file for method version; Calculates the exact change 
			  using quarters, dimes, nickels, and pennies for an amount 
			  between 1 and 99 cents.
COPYRIGHT : September 22, 2024
REVISION HISTORY
Date: 					By: 				Description:
September 22, 2024 		Arnold Najera 		Creation and finalization
============================================================================
*/
package ajcn;
public class ChangeDenominationTest{
		
		public static void main(String[] args) {
			
			//Variable declarations and for input
			ChangeDenomination money = new ChangeDenomination();		
			
			//Prompts and reads user input
			System.out.println("Enter amount (from 1-99 cents): ");
			int amount = money.readInput();
			money.setAmount(amount);
			money.calculateDenomination();
		}
}

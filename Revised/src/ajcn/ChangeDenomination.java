/*
============================================================================
FILE : ChangeDenomination.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Class file for method version; Calculates the exact change 
			  using quarters, dimes, nickels, and pennies for an amount 
			  between 1 and 99 cents.
COPYRIGHT : September 22, 2024
REVISION HISTORY
Date: 					By: 				Description:
September 22, 2024 		Arnold Najera 		Creation and finalization
============================================================================
*/
package ajcn;
import java.util.Scanner;
public class ChangeDenomination{
		private final int QUARTER = 25; //Static data type for quarter
		private final int DIME = 10;
		private final int NICKEL = 5;
		private final int PENNY = 1; 
		private int amount;
		Scanner keyboard = new Scanner(System.in);
		
		public int readInput() {
			int count = -1;
			while(count<0 || count>99) {
				while(!keyboard.hasNextInt()) {
					System.out.println("Invalid input! Must be a valid integer");
					keyboard.next();
				}
				count=keyboard.nextInt();
				if(count<0 || count>99) {
					System.out.println("Invalid input! Please stay within the range!");
				}	
			}
			return count;
		}
		
		public void setAmount(int amountInput) {
			amount=amountInput;
		}
		
		public int getAmount() {
			return amount;
		}
		
		public void calculateDenomination() {
			int quarters, dimes, nickels, pennies, rem;
			quarters = amount / QUARTER;
			rem = amount % QUARTER;
			dimes = rem / DIME;
			rem %= DIME;
			nickels = rem / NICKEL;
			rem %= NICKEL;
			pennies = rem / PENNY;
			
			displayResults(quarters, dimes, nickels, pennies);
		}
		
		private void displayResults(int quarters, int dimes, int nickels, int pennies) {
			System.out.println("Your change is:\n" + quarters + " quarters\n" + dimes + " dimes\n" + nickels + " nickels\n" + pennies + " pennies");
			keyboard.close();
		}
}


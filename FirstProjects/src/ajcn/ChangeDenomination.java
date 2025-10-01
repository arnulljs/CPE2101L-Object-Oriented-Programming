/*
============================================================================
FILE : ChangeDenomination.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Calculates the exact change using quarters, dimes, nickels, 
			  and pennies for an amount between 1 and 999 cents.
COPYRIGHT : August 28, 2024
REVISION HISTORY
Date: 					By: 				Description:
August 28, 2024 		Arnold Najera 		Creation and testing
September 1, 2024 		Arnold Najera		Finalization, addition of comments
============================================================================
*/
package ajcn;
import java.util.Scanner;
public class ChangeDenomination{
		public static final int QUARTER = 25; //Static data type for quarter

/*
============================================================================
FUNCTION : main
DESCRIPTION : main function containing bulk of the code
ARGUMENTS : String[] args
String args[] - arguments or parameters passed as an array
===========================================================================
*/
	public static void main(String[] args) {
		
		//Variable declarations for other denominations
		final int DIME = 10;
		final int NICKEL = 5;
		final int PENNY = 1; 
		
		//Variable declarations and for input
		Scanner keyboard = new Scanner(System.in);
		int number;
		
		//Prompts and reads user input
		System.out.println("Enter amount (from 1-999 cents): ");
		number=keyboard.nextInt();
		
		//Conditional for checking validity of input
		if (number <= 999){
		int quarters, dimes, nickels, pennies, rem; //Variable declarations
		
		//Calculations, performs division and modulo operations
		quarters = number / QUARTER;
		rem = number % QUARTER;
		dimes = rem / DIME;
		rem %= DIME;
		nickels = rem / NICKEL;
		rem %= NICKEL;
		pennies = rem / PENNY;
		
		//Print final result
		System.out.println("Your change is:\n" + quarters + " quarters\n" + dimes + " dimes\n" + nickels + " nickels\n" + pennies + " pennies");
		keyboard.close();
		}
		
		//Rejection of invalid input
		else if (number > 999) {
		System.out.println("Please enter a range between 1-999");
		}	
	}
}
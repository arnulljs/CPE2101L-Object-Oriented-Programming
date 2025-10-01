/*
============================================================================
FILE : MultiplyDigits.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Reads an integer between 0 and 1000, then multiplies and displays
 			  all its digits.
COPYRIGHT : August 28, 2024
REVISION HISTORY
Date: 					By: 				Description:
August 28, 2024 		Arnold Najera 		Creation and testing
September 1, 2024 		Arnold Najera		Finalization, addition of comments
============================================================================
*/
package ajcn;
public class MultiplyDigitsTest{

	/*
	============================================================================
	FUNCTION : main
	DESCRIPTION : main function containing bulk of the code
	ARGUMENTS : String[] args
	String args[] - arguments or parameters passed as an array
	===========================================================================
	*/
	public static void main(String[] args) {
		
		MultiplyDigits digits = new MultiplyDigits();
		int number, answer;
		
		
		//Prompts and reads user input
		System.out.println("Enter a number between 0 and 1000: ");
		number=digits.readInput();
		digits.setNumber(number);
		answer=digits.multiply();
		
		//Print final result
		System.out.println("The product of all digits in " + number + " is " + answer);

	}
}
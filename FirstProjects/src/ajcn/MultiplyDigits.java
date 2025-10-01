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
import java.util.Scanner;
public class MultiplyDigits{

/*
============================================================================
FUNCTION : main
DESCRIPTION : main function containing bulk of the code
ARGUMENTS : String[] args
String args[] - arguments or parameters passed as an array
===========================================================================
*/
	public static void main(String[] args) {
		
		//Variable declarations and for input
		Scanner keyboard = new Scanner(System.in);
		int number = 0;
		
		//Prompts and reads user input
		System.out.println("Enter a number between 0 and 1000: ");
		number=keyboard.nextInt();
		
		//Conditional for checking validity of input
		if(number<1000 && number>0) {	
		int numberTemp = number;
		int rem=numberTemp;
		int product=1;
		int div=10;
		
		//Loop and division and module calculations for separating and finding
		//products for each digit
		while(numberTemp!=0) {
			
			rem=numberTemp%div;
			numberTemp/=div;
			System.out.println(rem + "\n");
			product*=rem;
		}
		
		//Print final result
		System.out.println("The product of all digits in " + number + " is " + product);
		keyboard.close();
		}
			
		//Rejection of invalid input
		else{
		System.out.println("Please enter a range between 0 and 1000");
		}
	}
}
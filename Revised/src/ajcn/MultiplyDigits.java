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
		
	private int number;
	Scanner keyboard = new Scanner(System.in);

	public int readInput() {
		int count = -1;
		while(count<0 || count>1000) {
			while(!keyboard.hasNextInt()) {
				System.out.println("Invalid input! Must be a valid integer");
				keyboard.next();
			}
			count=keyboard.nextInt();
			if(count<0 || count>1000) {
				System.out.println("Invalid input! Please stay within the range!");
			}	
		}
		return count;
	}
	
	public void setNumber(int numberInput) {
		number=numberInput;
	}
	
	public int getNumber() {
		return number;
	}
	
	public int multiply() {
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
		return product;
	}
}
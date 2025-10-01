/*
============================================================================
FILE : ChocolateBars.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Calculates how many chocolate bars are needed to maintain weight 
			  using the Harris-Benedict equation for both women and men.
COPYRIGHT : August 28, 2024
REVISION HISTORY
Date: 					By: 				Description:
August 28, 2024 		Arnold Najera 		Creation and testing
September 1, 2024 		Arnold Najera		Finalization, addition of comments
============================================================================
*/
package ajcn;
import java.util.Scanner;
public class ChocolateBars{	
	public static final int CHOCOLATE = 230; //Static data type for chocolate calories
	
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
		int weight, height, age, women, men;
		
		//Prompts and reads user input
		System.out.println("Enter your weight in pounds (lbs): ");
		weight=keyboard.nextInt();
		System.out.println("Enter your height in inches (in): ");
		height=keyboard.nextInt();
		System.out.println("Enter your age in years: ");
		age=keyboard.nextInt();
		
		//Harris-Benedict equation calculations for men and women
		women = 655 + (4*weight) + (5*height) + (5*age);
		men = 66 + (6*weight) + (13*height) + (7*age);
		
		//Print final result
		System.out.println("\nFor MEN, the amount of chocolate bars they are to eat to maintain weight is " + men/CHOCOLATE + "\nFor WOMEN, the amount of chocolate bars they are to eat to maintain weight is " + women/CHOCOLATE);	
		keyboard.close();
	}
}
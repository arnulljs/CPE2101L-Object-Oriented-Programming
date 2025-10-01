/*
============================================================================
FILE : ChocolateBarsTest.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Test file for method version; Calculates how many chocolate 
			  bars are needed to maintain weight using the Harris-Benedict 
			  equation for both women and men.
COPYRIGHT : September 22, 2024
REVISION HISTORY
Date: 					By: 				Description:
September 22, 2024 		Arnold Najera 		Creation and finalization
============================================================================
*/
package ajcn;
import java.text.DecimalFormat;
public class ChocolateBarsTest{	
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
		ChocolateBars person = new ChocolateBars();
		int weight, height, age, womenChoc, menChoc;
		
		//Prompts and reads user input
		System.out.println("Enter your weight in pounds (lbs): ");
		weight=person.readInput();
		System.out.println("Enter your height in inches (in): ");
		height=person.readInput();
		System.out.println("Enter your age in years: ");
		age=person.readInput();
		person.setWeight(weight);
		person.setHeight(height);
		person.setAge(age);
		
		DecimalFormat decimal = new DecimalFormat("0");
		
		//Harris-Benedict equation calculations for men and women
		womenChoc = (int) person.harrisCalcWomen();
		menChoc = (int) person.harrisCalcMen();
		
		//Print final result
		System.out.println("\nFor MEN, the amount of chocolate bars they are to eat to maintain weight is " + menChoc + "\nFor WOMEN, the amount of chocolate bars they are to eat to maintain weight is " + womenChoc);	
	}
}
/*
============================================================================
FILE : DistancePoints.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Enter two points (x1, y1) and (x2, y2), then calculates and 
			  displays the distance between them using the distance formula.
COPYRIGHT : August 28, 2024
REVISION HISTORY
Date: 					By: 				Description:
August 28, 2024 		Arnold Najera 		Creation and testing
September 1, 2024 		Arnold Najera		Finalization, addition of comments
============================================================================
*/
package ajcn;
import java.util.Scanner;
public class DistancePoints{
	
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
		double x1,x2,y1,y2,a,b,powA,powB,powAdd,answer;
		
		//Prompts and reads user input
		System.out.println("Enter x1 and y1: ");
		x1=keyboard.nextDouble();
		y1=keyboard.nextDouble();
		System.out.println("Enter point x2 and y2: ");
		x2=keyboard.nextDouble();
		y2=keyboard.nextDouble();
		
		//Performs calculations for finding distance between two points
		a = x2-x1;
		powA = Math.pow(a,2); //Math.pow function to find a^2
		b = y2-y1;
		powB = Math.pow(b,2); //Math.pow function to find b^2
		powAdd = powA + powB;
		answer = Math.pow(powAdd, 0.5); //Math.pow function to find square root
		
		//Print final result
		System.out.println("The distance between the two points is " + answer);
		keyboard.close();
	}
}
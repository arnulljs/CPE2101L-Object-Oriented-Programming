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
public class DistancePointsTest{
	
	/*
	============================================================================
	FUNCTION : main
	DESCRIPTION : main function containing bulk of the code
	ARGUMENTS : String[] args
	String args[] - arguments or parameters passed as an array
	===========================================================================
	*/
	public static void main(String[] args) {
		
		DistancePoints distance = new DistancePoints();
		double x1, y1, x2, y2, answer;
		
		//Prompts and reads user input
		System.out.println("Enter x1 and y1: ");
		x1=distance.readInput(); 
		y1=distance.readInput(); 
		System.out.println("Enter point x2 and y2: ");
		x2=distance.readInput(); 
		y2=distance.readInput(); 
		distance.setX1(x1);
		distance.setX2(x2);
		distance.setY1(y1);
		distance.setY2(y2);
		answer = distance.calculateDistance();
	
		//Print final result
		System.out.println("The distance between the two points is " + answer);
	}
}
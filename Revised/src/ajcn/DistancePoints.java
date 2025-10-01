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
		private double x1;
		private double x2;
		private double y1;
		private double y2;
		Scanner keyboard = new Scanner(System.in);
		
		public double readInput() {
			double count = -1.0;
				while(!keyboard.hasNextDouble()) {
					System.out.println("Invalid input! Must be a valid integer");
					keyboard.next();
				}
				count=keyboard.nextDouble();
			return count;
		}
		
		public void setX1(double x1Input) {
			x1 = x1Input;
		}
		
		public void setX2(double x2Input) {
			x2 = x2Input;
		}
		
		public void setY1(double y1Input) {
			y1 = y1Input;
		}
		
		public void setY2(double y2Input) {
			y2 = y2Input;
		}
		
		public double getX1() {
			return x1;
		}
		
		public double getX2() {
			return x2;
		}
		
		public double getY1() {
			return y1;
		}
		
		public double getY2() {
			return y2;
		}
		
		public double calculateDistance() {
			double a = x2-x1;
			double b = y2-y1;
			double powA = Math.pow(a,2);
			double powB = Math.pow(b,2); 
			double powAdd = powA + powB;
			double answer = Math.pow(powAdd, 0.5);
			
			return answer;
		}
}
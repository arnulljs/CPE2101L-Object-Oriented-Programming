/*
============================================================================
FILE : ChocolateBars.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Class file for method version; Calculates how many chocolate 
			  bars are needed to maintain weight using the Harris-Benedict 
			  equation for both women and men.
COPYRIGHT : September 22, 2024
REVISION HISTORY
Date: 					By: 				Description:
September 22, 2024 		Arnold Najera 		Creation and finalization
============================================================================
*/
package ajcn;
import java.util.Scanner;
import java.text.DecimalFormat;
public class ChocolateBars{	
	private final int CHOCOLATE = 230; //Static data type for chocolate calories
	private int weight;
	private int height;
	private int age;
	private double women;
	private double men;
	Scanner keyboard = new Scanner(System.in);
	
	public int readInput() {
		int count = -1;
		while(count<0) {
			while(!keyboard.hasNextInt()) {
				System.out.println("Invalid input! Must be a valid integer");
				keyboard.next();
			}
			count=keyboard.nextInt();
			if(count<0) {
				System.out.println("Invalid input! Please stay in a realistic range!");
			}	
		}
		return count;
	}
	
	public void setHeight(int heightInput) {
		height=heightInput;
	}
	
	public void setWeight(int weightInput) {
		weight=weightInput;
	}
	
	public void setAge(int ageInput) {
		age=ageInput;
	}
	
	public void setMen(int menInput) {
		men=menInput;
	}
	
	public void setWomen(int womenInput) {
		women=womenInput;
	}
	
	public int getHeight() {
		return height;
	}
	
	public int getWeight() {
		return weight;
	}
	
	public int getAge() {
		return age;
	}
	
	public double getMen() {
		return men;
	}
	
	public double getWomen() {
		return women;
	}
	
	public double harrisCalcWomen() {
		women = 655 + (4.3*weight) + (4.7*height) - (4.7*age);
		double womenChoc=chocWomen(women);
		return womenChoc;

	}
	
	public double harrisCalcMen() {
		men = 66 + (6.3*weight) + (12.9*height) - (6.8*age);
		double menChoc = chocMen(men);
		return menChoc;
	}
	
	private double chocMen(double men) {
		return (men/CHOCOLATE);
	}
	private double chocWomen(double women) {
		return (women/CHOCOLATE);
	}
}

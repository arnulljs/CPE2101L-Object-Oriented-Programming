/*
============================================================================
FILE : DayOfTheWeekTest.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Test file for revision; Program that calculates day of the week 
			  based off of Zeller's congruence.
COPYRIGHT : September 22, 2024
REVISION HISTORY
Date: 						By: 					Description:
September 22, 2024			Arnold Najera			Creation and finalization
============================================================================
*/
package ajcn;

public class DayOfTheWeekTest{
	
	/*
	============================================================================
	FUNCTION : main
	DESCRIPTION : Contains bulk of the code
	ARGUMENTS : String[] args
	String[] args - parameter and arguments passed through main as string array
	===========================================================================
	*/
	public static void main(String[] args) {
		
		//Variable declaration
		DayOfTheWeek date = new DayOfTheWeek();
		int year=0;
		int day=0;
		int month=0;
		
		System.out.print("Enter year: (e.g., 2015): ");
		year=date.readYear();
		System.out.print("Enter month: 1-12: ");
		month=date.readMonth();
		System.out.print("Enter year: 1-31: ");
		day=date.readDay();
		date.setYear(year);
		date.setDay(day);
		date.setMonth(month);
		date.dayCalc();
		
	}
}
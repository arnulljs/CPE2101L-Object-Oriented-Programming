/*
============================================================================
FILE : DayOfTheWeek.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Class file for revision; Program that calculates day of the week 
			  based off of Zeller's congruence.
COPYRIGHT : September 22, 2024
REVISION HISTORY
Date: 						By: 					Description:
September 22, 2024			Arnold Najera			Creation and finalization
============================================================================
*/
package ajcn;
import java.util.Scanner;

public class DayOfTheWeek{
	
	private int day;
	private int month;
	private int year; 
	private int dayName;
	Scanner keyboard = new Scanner(System.in);
	
	public int readYear() {
		int count = -1;
		while(count<0) {
			while(!keyboard.hasNextInt()) {
				System.out.println("Invalid input! Must be a valid integer");
				keyboard.next();
			}
			count=keyboard.nextInt();
			if(count<0) {
				System.out.println("Invalid input! Please stay within the range!");
			}	
		}
		return count;
	}
	
	public int readMonth() {
		int count = -1;
		while(count<0 || count>12) {
			while(!keyboard.hasNextInt()) {
				System.out.println("Invalid input! Must be a valid integer");
				keyboard.next();
			}
			count=keyboard.nextInt();
			if(count<0 || count>12) {
				System.out.println("Invalid input! Please stay within the range!");
			}	
		}
		return count;
	}
	
	public int readDay() {
		int count = -1;
		while(count<0 || count>31) {
			while(!keyboard.hasNextInt()) {
				System.out.println("Invalid input! Must be a valid integer");
				keyboard.next();
			}
			count=keyboard.nextInt();
			if(count<0 || count>31) {
				System.out.println("Invalid input! Please stay within the range!");
			}	
		}
		return count;
	}
	
	public void setDay(int dayInput) {
		day=dayInput;	
	}
	
	public void setYear(int yearInput) {
		year=yearInput;
	}
	
	public void setMonth(int monthInput) {
		month=monthConditions(monthInput);;
	}
	
	private int monthConditions(int monthInput) {
		//Month conditions as per formula
		if(monthInput == 1) {
			year-=1; //Set year - 1 as per formula
			return 13;
		}else if(monthInput == 2) {
			year-=1; //Set year - 1 as per formula
			return 14;
		}
		else {
			return monthInput;
		}
	}
	
	public int getDay() {
		return day;
	}
	
	public int getMonth() {
		return month;
	}
	
	public int getYear() {
		return year;
	}
	
	public void dayCalc() {
		int variation, kDiv, jDiv, yearMod, yearDiv; 
		//Variable declaration for formula
		variation = (26*(month+1)/10);
		yearMod=year%100;
		yearDiv=year/100;
		kDiv = (yearMod/4);
		jDiv = (yearDiv/4);
		dayName=((day+variation+yearMod+kDiv+jDiv+(5*yearDiv))%7); //Calculation for Zeller's Congruence
		dayDisplay();
	}
	
	private void dayDisplay() {
		switch(dayName) {
		case 0:
			System.out.println("Day of the week is Saturday");
			break;
		case 1:
			System.out.println("Day of the week is Sunday");
			break;
		case 2:
			System.out.println("Day of the week is Monday");
			break;
		case 3:
			System.out.println("Day of the week is Tuesday");
			break;
		case 4:
			System.out.println("Day of the week is Wednesday");
			break;
		case 5:
			System.out.println("Day of the week is Thursday");
			break;
		case 6:
			System.out.println("Day of the week is Friday");
			break;
		default:
			System.out.println("Calculation failed");
			break;
	}
	}
}
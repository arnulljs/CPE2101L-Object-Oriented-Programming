/*
============================================================================
FILE : PersonDemo.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : Demo version, compares name and age of 2 people
COPYRIGHT : September 16, 2024 
REVISION HISTORY
Date: 					By: 				Description:
September 16, 2024 		Arnold Najera 		Creation and testing, finalization and addition of comments
============================================================================
*/
package ajcn;
import java.util.Scanner;
public class PersonDemo{
	
	private String name;
	private int age;
	static Scanner keyboard = new Scanner(System.in);
	
	/**
	main method with bulk of the code
	@param String[] args
	@return void
	*/ 
	public static void main(String[] args) {
		
		PersonDemo p1 = new PersonDemo();
		PersonDemo p2 = new PersonDemo();
		int choice = 1;
		
		do {
			System.out.println("Do you want to manually input the details?\nPress 1 for Yes and 2 for No");
			while(!keyboard.hasNextInt()) {
				System.out.println("Invalid input!");
				keyboard.next();
			}
			choice=keyboard.nextInt();
		}while(choice > 2 || choice < 1);
		
		if (choice == 1) {
			System.out.println("\n");
			p1.readInput();
			p2.readInput();
			p1.writeOutput(p1, p2);
		}else {
			System.out.println("\nTesting equal case: ");
			p1.setName("Arnold");
			p1.setAge(20);
			p2.setName("Arnold");
			p2.setAge(20);
			p1.writeOutput(p1, p2);
			System.out.println("\nTesting different name: \n");
			p2.setName("Joseph");
			p1.writeOutput(p1, p2);
			System.out.println("\nTesting different age: \n");
			p2.setAge(18);
			p1.writeOutput(p1, p2);

		}
		
		keyboard.close();
		
	}
	
	/**
	Reads input for name and age
	@return void
	*/ 
	public void readInput() {	
		System.out.println("Input name for new person:");
		keyboard.nextLine(); 
		name=keyboard.nextLine();
		
		System.out.println("Input age for new person:");
		age=keyboard.nextInt();
		
	}
	
	/**
	Function to set both name and age
	@param String newName, int newAge
	@return void
	*/ 
	public void setPerson(String newName, int newAge) {
		name = newName;
		if (newAge >= 0) {
			age = newAge;
			}else {
				System.out.println("Age cannot be negative!");
			}
	}
	
	/**
	Function to set name
	@param String newName
	@return void
	*/ 
	public void setName(String newName) {	
		name = newName;
	}
	
	/**
	Function to set age
	@param int newAge
	@return void
	*/ 
	public void setAge(int newAge) {
		if (newAge >= 0) {
		age = newAge;
		}else {
			System.out.println("Age cannot be negative!");
		}
	}
	
	/**
	Function to get name
	@return String name
	*/ 
	public String getName() {	
		return name;
	}
	
	/**
	Function to get age
	@return int name
	*/ 
	public int getAge() {	
		return age;
	}
	
	/**
	Function to display Person results
	@param Person p1, Person p2
	@return void
	*/ 
	public void writeOutput(PersonDemo p1, PersonDemo p2) {
		System.out.println("\nPerson 1 Name: " + p1.name);
		System.out.println("Person 1 Age: " + p1.age);
		System.out.println("Person 2 Name: " + p2.name);
		System.out.println("Person 2 Age: " + p2.age);
		if(p1.isEqual(p2)) {
			System.out.println("\nThe two people are equal.");
		}else {
			System.out.println("\nThe two people are not equal.");
		}
		if (p1.isNameEqual(p2)) {
			System.out.println("The two people have the same name");
		}else {
			System.out.println("The two people do not have the same name.");
		}
		if (p1.isAgeEqual(p2)) {
			System.out.println("The two people have the same age.");
		}else {
			System.out.println("The two people are not the same age.");
			if(p1.isOlder(p2)) {
				System.out.println("Person 1 is older than person 2");
			}else {
				System.out.println("Person 2 is older than person 1.");
			}if(p1.isYounger(p2)) {
				System.out.println("Person 1 is younger than person 2");
			}else {
				System.out.println("Person 2 is younger than person 1.");
			}
		}
	}
	
	/**
	Function to test Persons if equal
	@param Person testObj
	@return boolean
	*/ 
	public boolean isEqual(PersonDemo testObj) {
		if (name.equals(testObj.name) && age == testObj.age) {
			return true;
		}else {
			return false;
		}
		
	}
	
	/**
	Function to test names if equal
	@param Person testObj
	@return boolean
	*/ 
	public boolean isNameEqual(PersonDemo testObj) {		
		if (name.equals(testObj.name)) {
			return true;
		}else {
			return false;
		}
	}
	
	/**
	Function to test age if equal
	@param Person testObj
	@return boolean
	*/ 
	public boolean isAgeEqual(PersonDemo testObj) {	
		if (age == testObj.age) {
			return true;
		}else {
			return false;
		}
	}
	
	/**
	Function to test age if older
	@param Person testObj
	@return boolean
	*/ 
	public boolean isOlder(PersonDemo testObj) {		
		if (age > testObj.age) {
			return true;
		}else {
			return false;
		}
	}
	
	/**
	Function to test age if younger
	@param Person testObj
	@return boolean
	*/ 
	public boolean isYounger(PersonDemo testObj) {	
		if (age < testObj.age) {
			return true;
		}else {
			return false;
		}
	}
	
}

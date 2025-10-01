/*
============================================================================
FILE : PersonGUI.java
AUTHOR : Arnold Joseph Najera
DESCRIPTION : GUI JOptionPane version, compares name and age of 2 people
COPYRIGHT : September 16, 2024 
REVISION HISTORY
Date: 					By: 				Description:
September 16, 2024 		Arnold Najera 		Creation and testing, finalization and addition of comments
============================================================================
*/
package ajcn;
import javax.swing.JOptionPane;
public class PersonGUI{
	
	private String name;
	private int age;
	
	/**
	main method with bulk of the code
	@param String[] args
	@return void
	*/ 
	public static void main(String[] args) {
		
		PersonGUI p1 = new PersonGUI();
		PersonGUI p2 = new PersonGUI();
		
		int choice = JOptionPane.showConfirmDialog(null,"Do you want to manually input the details?", "Person", JOptionPane.YES_NO_CANCEL_OPTION);
		
		if (choice == JOptionPane.YES_OPTION) {
			p1.readInput();
			p2.readInput();
			p1.writeOutput(p1, p2);
		}else if (choice == JOptionPane.NO_OPTION) {
			JOptionPane.showMessageDialog(null, "Test for equal person"); 
			p1.setName("Arnold");
			p1.setAge(20);
			p2.setName("Arnold");
			p2.setAge(20);
			p1.writeOutput(p1, p2);
			JOptionPane.showMessageDialog(null, "Test for different name"); 
			p2.setName("Joseph");
			p1.writeOutput(p1, p2);
			JOptionPane.showMessageDialog(null, "Test for different age"); 
			p2.setAge(18);
			p1.writeOutput(p1, p2);

		}else {
			JOptionPane.showMessageDialog(null, "Thank you for using my program."); 
		}
		
		
	}
	
	/**
	Reads input for name and age
	@return void
	*/ 
	public void readInput() {	
		name = JOptionPane.showInputDialog("Input name for new person");	
		age = (int) Double.parseDouble(JOptionPane.showInputDialog("Input age for new person"));		
	}
	
	/**
	Method to set both name and age
	@param String newName, int newAge
	@return void
	*/ 
	public void setPerson(String newName, int newAge) {
		name = newName;
		if (newAge >= 0) {
			age = newAge;
			}else {
				JOptionPane.showMessageDialog(null, "Age cannot be negative!"); 
			}
	}
	
	/**
	Method to set name
	@param String newName
	@return void
	*/ 
	public void setName(String newName) {	
		name = newName;
	}
	
	/**
	Method to set age
	@param int newAge
	@return void
	*/ 
	public void setAge(int newAge) {
		if (newAge >= 0) {
		age = newAge;
		}else {
			JOptionPane.showMessageDialog(null, "Age cannot be negative!"); 
		}
	}
	
	/**
	Method to get name
	@return String name
	*/ 
	public String getName() {	
		return name;
	}
	
	/**
	Method to get age
	@return int name
	*/ 
	public int getAge() {	
		return age;
	}
	
	/**
	Method to display Person results
	@param Person p1, Person p2
	@return void
	*/ 
	public void writeOutput(PersonGUI p1, PersonGUI p2) {
		if(p1.isEqual(p2)) {
			JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nThe two people are equal.");
		}else {
			JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nThe two people are not equal.");		}
		if (p1.isNameEqual(p2)) {
			JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nThe two people have the same name.");		
		}else {
			JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nThe two people do not have the same name.");
		}
		if (p1.isAgeEqual(p2)) {
			JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nThe two people are the same age.");
		}else {
			JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nThe two people are not the same age.");
			if(p1.isOlder(p2)) {
				JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nPerson 1 is older than person 2");
			}else {
				JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nPerson 2 is older than person 1.");
			}if(p1.isYounger(p2)) {
				JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nPerson 1 is younger than person 2");
			}else {
				JOptionPane.showMessageDialog(null, "\nPerson 1 Name: " + p1.name + "\nPerson 1 Age: " + p1.age + "\nPerson 2 Name: " + p2.name + "\nPerson 2 Age: " + p2.age + "\n\nPerson 2 is younger than person 1.");
			}
		}
	}
	
	/**
	Method to test Persons if equal
	@param Person testObj
	@return boolean
	*/ 
	public boolean isEqual(PersonGUI testObj) {
		if (name.equals(testObj.name) && age == testObj.age) {
			return true;
		}else {
			return false;
		}
		
	}
	
	/**
	Method to test name if equal
	@param Person testObj
	@return boolean
	*/ 
	public boolean isNameEqual(PersonGUI testObj) {		
		if (name.equals(testObj.name)) {
			return true;
		}else {
			return false;
		}
	}
	
	/**
	Method to test age if equal
	@param Person testObj
	@return boolean
	*/ 
	public boolean isAgeEqual(PersonGUI testObj) {	
		if (age == testObj.age) {
			return true;
		}else {
			return false;
		}
	}
	
	/**
	Method to test age if older
	@param Person testObj
	@return boolean
	*/ 
	public boolean isOlder(PersonGUI testObj) {		
		if (age > testObj.age) {
			return true;
		}else {
			return false;
		}
	}
	
	/**
	Method to test age if younger
	@param Person testObj
	@return boolean
	*/ 
	public boolean isYounger(PersonGUI testObj) {	
		if (age < testObj.age) {
			return true;
		}else {
			return false;
		}
	}
	
}

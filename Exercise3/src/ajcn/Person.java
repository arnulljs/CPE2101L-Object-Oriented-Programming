package ajcn;
import java.util.Scanner;

public class Person{
	
	private String name;
	private int age;
	
	public static void main(String[] args) {
		
		Person p1 = new Person();
		Person p2 = new Person();
		
		p1.setName("Arnold");
		p1.setAge(20);
		
		p2.setName("Joseph");
		p2.setAge(21);
		
		if(p1.isEqual(p2)) {
			System.out.println("The two people are equal.");
		}
		else {
			System.out.println("The two people are not equal.");
		}
		if (p1.isNameEqual(p2)) {
			System.out.println("The two people have the same name");
		}
		else {
			System.out.println("The two people do not have the same name.");
		}
		if (p1.isAgeEqual(p2)) {
			System.out.println("The two people have the same age.");
		}
		else {
			System.out.println("The two people are not the same age.");
		}
		if(p1.isOlder(p2)) {
			System.out.println("Person 1 is older than person 2");
		}
		else {
			System.out.println("Person 2 is older than person 1.");
		}
		if(p1.isYounger(p2)) {
			System.out.println("Person 1 is younger than person 2");
		}
		else {
			System.out.println("Person 2 is younger than person 1.");
		}
		
	}
	
	public void readInput() {	
		
	}
	public void setName(String newName) {	
		name = newName;
	}
	
	public void setAge(int newAge) {
		age = newAge;
	}
	
	public String getName() {	
		return name;
	}
	
	public int getAge() {	
		return age;
	}
	
	public boolean isEqual(Person testObj) {
		if (name == testObj.name && age == testObj.age) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	public boolean isNameEqual(Person testObj) {		
		if (name == testObj.name) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean isAgeEqual(Person testObj) {	
		if (age == testObj.age) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean isOlder(Person testObj) {		
		if (age > testObj.age) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean isYounger(Person testObj) {	
		if (age < testObj.age) {
			return true;
		}
		else {
			return false;
		}
	}
	
}
